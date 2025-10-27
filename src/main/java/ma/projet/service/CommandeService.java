package ma.projet.service;

import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import ma.projet.classes.Commande;
import ma.projet.dao.IDao;
import org.hibernate.Transaction;

import java.util.List;

public class CommandeService implements IDao<Commande> {

    private Transaction transaction;

    private Session getSession() {
        return HibernateUtil.getSessionFactory().getCurrentSession(); // ✅
    }

    @Override
    public boolean create(Commande o) {
        try (Session session = getSession()) {
            transaction = session.beginTransaction();
            session.persist(o);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Commande o) {
        try (Session session = getSession()) {
            transaction = session.beginTransaction();
            session.merge(o);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(Commande o) {
        try (Session session = getSession()) {
            transaction = session.beginTransaction();
            session.remove(o);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Commande getById(int id) {
        try (Session session = getSession()) {
            return session.get(Commande.class, id);
        }
    }

    @Override
    public List<Commande> getAll() {
        try (Session session = getSession()) {
            return session.createQuery("from Commande", Commande.class).list();
        }
    }
}

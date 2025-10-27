package ma.projet.test;

import ma.projet.classes.*;

import ma.projet.service.*;

import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestApp {
    public static void main(String[] args) {

        // Services
        CategorieService categorieService = new CategorieService();
        ProduitService produitService = new ProduitService();
        CommandeService commandeService = new CommandeService();

        // 1️⃣ Création de catégories
        Categorie cat1 = new Categorie("INF", "Informatique");
        Categorie cat2 = new Categorie("ACC", "Accessoires");
        categorieService.create(cat1);
        categorieService.create(cat2);

        // 2️⃣ Création de produits
        Produit p1 = new Produit("ES12", 120, cat1);
        Produit p2 = new Produit("ZR85", 100, cat1);
        Produit p3 = new Produit("EE85", 200, cat2);
        produitService.create(p1);
        produitService.create(p2);
        produitService.create(p3);

        Commande cmd = new Commande();
        cmd.setDate(new Date());
        commandeService.create(cmd);

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        LigneCommandeProduit l1 = new LigneCommandeProduit(p1, cmd, 7);
        LigneCommandeProduit l2 = new LigneCommandeProduit(p2, cmd, 14);
        LigneCommandeProduit l3 = new LigneCommandeProduit(p3, cmd, 5);

        session.persist(l1);
        session.persist(l2);
        session.persist(l3);
        tx.commit();
        session.close();

        SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy");
        System.out.println("Commande : " + cmd.getId() + "     Date : " + sdf.format(cmd.getDate()));
        System.out.println("Liste des produits :");
        System.out.println("Référence   Prix    Quantité");

        List<LigneCommandeProduit> produits = produitService.getProduitsByCommande(cmd.getId());
        System.out.println("Référence\tPrix\tQuantité");
        for (LigneCommandeProduit ligne : produits) {
            System.out.println(
                    ligne.getProduit().getReference() + "\t" +
                            ligne.getProduit().getPrix() + " DH\t" +
                            ligne.getQuantite()
            );
        }


        System.out.println("\nProduits avec prix > 100 DH :");
        List<Produit> produitsPrixSup100 = produitService.getProduitsPrixSup100();
        for (Produit p : produitsPrixSup100) {
            System.out.println(p.getReference() + " - " + p.getPrix() + " DH");
        }

        HibernateUtil.getSessionFactory().close();
    }
}
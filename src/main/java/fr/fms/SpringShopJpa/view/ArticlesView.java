package fr.fms.SpringShopJpa.view;

import fr.fms.SpringShopJpa.controller.ArticlesController;
import fr.fms.SpringShopJpa.dao.ArticleRepository;
import fr.fms.SpringShopJpa.dao.CategoryRepository;
import fr.fms.SpringShopJpa.entities.Article;
import fr.fms.SpringShopJpa.helper.Helper;
import fr.fms.SpringShopJpa.helper.SafeInputReader;

import java.util.ArrayList;
import java.util.List;

public class ArticlesView {

    //controller
    ArticlesController articlesController;

    //constructor
    public ArticlesView(ArticleRepository articleRepo, CategoryRepository categoryRepo) {
        articlesController = new ArticlesController(articleRepo, categoryRepo);
    }

    public void printArticles(){
        printArticlesTable(articlesController.getArticles());

        //wait
        SafeInputReader.waitForEnter("Press Enter to continue...");
    }

    public void printOneArticle(){
        printArticlesTable(articlesController.getOneArticle());
        //wait
        SafeInputReader.waitForEnter("Press Enter to continue...");
    }



    //function to print article table
    public static void printArticlesTable(Article article){
        List<Article> list = new ArrayList<Article>();
        list.add(article);
        printArticlesTable(list);
    }


    /**
     * Affiche une liste d'Article sous forme de tableau dans la console.
     * Les textes trop longs sont tronqués avec "..." pour ne pas casser le tableau.
     */
    public static void printArticlesTable(List<Article> articles) {
        // Largeur maximale des colonnes
        final int ID_WIDTH = 5;
        final int BRAND_WIDTH = 20;
        final int DESC_WIDTH = 40;
        final int PRICE_WIDTH = 10;
        final int CATEGORY_WIDTH = 15;

        // En-tête du tableau
        System.out.printf("%-" + ID_WIDTH + "s %-" + BRAND_WIDTH + "s %-" + DESC_WIDTH + "s %"
                        + PRICE_WIDTH + "s %-" + CATEGORY_WIDTH + "s%n",
                "ID", "Marque", "Description", "Prix", "Catégorie");
        System.out.println(); // ligne vide après l'en-tête

        // Parcours des articles
        for (Article a : articles) {
            String brand = Helper.truncate(a.getBrand(), BRAND_WIDTH);           // tronque la marque
            String desc = Helper.truncate(a.getDescription(), DESC_WIDTH);       // tronque la description
            String category = a.getCategory() != null
                    ? Helper.truncate(a.getCategory().getName(), CATEGORY_WIDTH)
                    : "";                                       // catégorie si présente

            // Affiche les données formatées
            System.out.printf("%-" + ID_WIDTH + "d %-" + BRAND_WIDTH + "s %-" + DESC_WIDTH + "s %"
                            + PRICE_WIDTH + ".2f %-" + CATEGORY_WIDTH + "s%n",
                    a.getId(), brand, desc, a.getPrice(), category);
        }
    }


}






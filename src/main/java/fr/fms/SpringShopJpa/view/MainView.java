package fr.fms.SpringShopJpa.view;

import fr.fms.SpringShopJpa.controller.ArticlesController;
import fr.fms.SpringShopJpa.controller.CategoriesController;
import fr.fms.SpringShopJpa.dao.ArticleRepository;
import fr.fms.SpringShopJpa.dao.CategoryRepository;
import fr.fms.SpringShopJpa.helper.Helper;
import fr.fms.SpringShopJpa.helper.SafeInputReader;
import org.springframework.stereotype.Component;


@Component
public class MainView {
    private ArticleRepository articleRepository;
    private CategoryRepository categoryRepository;
    private ArticlesController articlesController;
    private CategoriesController categoriesView;

    private static final String bar = "---------------------------------------";
    private static final String separator = "****************";

    //construcor
    public MainView(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        //create repos
        this.categoryRepository = categoryRepository;
        this.articleRepository = articleRepository;

        //create views
        this.articlesController = new ArticlesController(articleRepository, categoryRepository);
        this.categoriesView = new CategoriesController(categoryRepository);

        //create views
        this.tabView = new TabView(articleRepository, categoryRepository);
        this.articlesView = new ArticlesView(articleRepository, categoryRepository);
    }


    public void showOptions(){
        //boolean to activate loop
        boolean running = true;

        //loop
        while(running){
            Helper.printLines(
                bar,
                    "1: Afficher tous les articles sans pagination",
                    "2: Afficher tous les articles avec pagination",
                    separator,
                    "3: Ajouter un article",
                    "4: Afficher un article",
                    "5: Supprimer un article",
                    "6: Modifier un article",
                    separator,
                    "7: Ajouter une categorie",
                    "8: Afficher une categorie",
                    "9: Supprimer une categorie",
                    "10: Mettre à jour une categorie",
                    "11: Afficher tous les articles d'une categorie",
                    separator,
                    "12: Sortir du programme",
                    bar
                    );



            //get input
            int choice = SafeInputReader.askInt("Enter your choice: ", 1 , 12);

            switch (choice){
                case 1 -> articlesController.showArticles();
                case 2 -> System.out.println("...in development...");

                case 3 -> articlesController.createArticle();
                case 4 -> articlesController.showOneArticle();
                case 5 -> articlesController.deleteArticle();
                case 6 -> articlesController.updateArticleData();

                case 7 -> categoriesView.createCategory();
                case 8 -> categoriesView.showOneCategory();
                case 9 -> categoriesView.deleteCategory();
                case 10 -> categoriesView.updateCategoryData();
                case 11 -> categoriesView.getAllArticlesFromCategory();
                case 12 -> running = false;
                default -> System.out.println("Not valid input");
            }
        }
        SafeInputReader.close();
    }
}

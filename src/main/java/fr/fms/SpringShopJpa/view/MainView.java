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
    private final ArticlesController articlesController;
    private final CategoriesController categoriesController;

    private final ArticlesView articlesView;
    private final TabView tabView;

    //construcor
    public MainView(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        //create views todo to be removed
        this.articlesController = new ArticlesController(articleRepository, categoryRepository);
        this.categoriesController = new CategoriesController(categoryRepository);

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
                Helper.bar,
                    "1: Afficher tous les articles sans pagination",
                    "2: Afficher tous les articles avec pagination",
                    Helper.separator,
                    "3: Ajouter un article",
                    "4: Afficher un article",
                    "5: Supprimer un article",
                    "6: Modifier un article",
                    Helper.separator,
                    "7: Ajouter une categorie",
                    "8: Afficher une categorie",
                    "9: Supprimer une categorie",
                    "10: Mettre à jour une categorie",
                    "11: Afficher tous les articles d'une categorie",
                    Helper.separator,
                    "12: Sortir du programme",
                    Helper.bar
                    );



            //get input
            int choice = SafeInputReader.askInt("Enter your choice: ", 1 , 12);
            SafeInputReader.cleanScreen();

            switch (choice){
                case 1 -> articlesView.printArticles();
                case 2 -> tabView.showPageableArticles();

                case 3 -> articlesController.createArticle();
                case 4 -> articlesView.printOneArticle();
                case 5 -> articlesController.deleteArticle();
                case 6 -> articlesController.updateArticleData();

                case 7 -> categoriesController.createCategory();
                case 8 -> categoriesController.showOneCategory();
                case 9 -> categoriesController.deleteCategory();
                case 10 -> categoriesController.updateCategoryData();
                case 11 -> categoriesController.getAllArticlesFromCategory();
                case 12 -> running = false;
                default -> System.out.println("Not valid input");
            }
        }
        SafeInputReader.close();
    }
}

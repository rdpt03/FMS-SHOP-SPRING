package fr.fms.SpringShopJpa.controller;

import fr.fms.SpringShopJpa.dao.ArticleRepository;
import fr.fms.SpringShopJpa.dao.CategoryRepository;
import fr.fms.SpringShopJpa.entities.Article;
import fr.fms.SpringShopJpa.entities.Category;
import fr.fms.SpringShopJpa.helper.Helper;
import fr.fms.SpringShopJpa.helper.SafeInputReader;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;


public class ArticlesController {
    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;
    //constructor
    public ArticlesController(ArticleRepository articleRepo, CategoryRepository categoryRepo) {
        this.articleRepository = articleRepo;
        this.categoryRepository = categoryRepo;
    }

    //function to show all articles
    public void showArticles(){

        //get article
        List<Article> articleList = articleRepository.findAll();

        //loop
        for(Article article : articleList){
            System.out.println(article);
        }

        //wait
        SafeInputReader.waitForEnter("Press Enter to continue...");
    }


    public Page<Article> getArticles(int page, int size) {
        Pageable pageable = PageRequest.of(page-1, size);
        return articleRepository.findAll(pageable);
    }


    // Function to show 1 article according to id
    public void showOneArticle() {
        // Ask the user for a long id safely
        long id = SafeInputReader.askLong("Please insert the id: ");

        // Get the article
        Article article = getArticle(id);

        if (article != null) {
            System.out.println(article);
        } else {
            System.out.println("Not found");
        }

        //wait
        SafeInputReader.waitForEnter("Press Enter to continue...");
    }


    //function to create article
    public void createArticle(){
        // Ask brand (cannot be empty)
        String ftrBrand = "";
        while(ftrBrand.isEmpty()) {
            ftrBrand = SafeInputReader.askString("Insert brand (cannot be empty): ");
            if(ftrBrand.isEmpty()) {
                System.out.println("Brand cannot be empty!");
            }
        }

        // Ask model (cannot be empty)
        String ftrModel = "";
        while(ftrModel.isEmpty()) {
            ftrModel = SafeInputReader.askString("Insert model (cannot be empty): ");
            if(ftrModel.isEmpty()) {
                System.out.println("Model cannot be empty!");
            }
        }

        //ask price
        double ftrPrice = SafeInputReader.askDouble("Insert price (must be greater than 0): ", 0.01, Double.MAX_VALUE);

        // Ask category (cannot be empty)
        Category ftrCategory = null;
        System.out.println(categoryRepository.findAll());
        while(ftrCategory == null) {
            long ftrCategoryId = SafeInputReader.askLong("Insert category (cannot be empty): ",1, Long.MAX_VALUE);


            //get category
            ftrCategory = categoryRepository.findById(ftrCategoryId)
                    .orElseGet(() -> {
                        System.out.println("Category not found!");
                        return null; // mantém o loop
                    });
        }

        //now lets create
        Article a = new Article(ftrBrand,ftrModel,ftrPrice);
        a.setCategory(ftrCategory);
        articleRepository.save(a);

        System.out.println("Created!" + a);

        //wait
        SafeInputReader.waitForEnter("Press Enter to continue...");
    }


    // Function to update an article
    public void updateArticleData() {
        // Ask for the article ID safely
        long id = SafeInputReader.askLong("Please insert the id: ");

        // Get the article
        Article article = getArticle(id);
        if (article == null) {
            System.out.println("Article not found.");
            return;
        }

        // Display current article info
        System.out.println("Current article: " + article);

        // Confirm if this is the correct article
        String confirm = SafeInputReader.askString("Is this the correct article? (y/n): ").toLowerCase();
        if (!Helper.checkYes(confirm)) {
            System.out.println("Update cancelled.");
            return;
        }

        // ---- Modify brand ----
        String ftrBrand = SafeInputReader.askString(
                "Modify brand [" + article.getBrand() + "] (leave empty to keep the same): "
        );
        if (ftrBrand.isEmpty()) ftrBrand = article.getBrand();

        // ---- Modify model ----
        String ftrModel = SafeInputReader.askString(
                "Modify model [" + article.getDescription() + "] (leave empty to keep the same): "
        );
        if (ftrModel.isEmpty()) ftrModel = article.getDescription();

        // ---- Modify price ----
        // Confirm before changing price
        System.out.println("Current price: " + article.getPrice());
        String modify = SafeInputReader.askString("Do you want to modify the price? (y/n): ").toLowerCase();

        double ftrPrice;
        if (Helper.checkYes(modify)) {
            // Only now ask for new price
            ftrPrice = SafeInputReader.askDouble(
                    "Enter new price (>0): ", 0.01, Double.MAX_VALUE
            );
        }
        else {
            // Keep current price
            ftrPrice = article.getPrice();
        }

        // ---- Apply modifications ----
        articleRepository.updateArticleById(article.getId(), ftrBrand, ftrModel, ftrPrice);
        System.out.println("Article updated successfully: " + getArticle(article.getId()));

        //wait
        SafeInputReader.waitForEnter("Press Enter to continue...");
    }


    // Fonction pour supprimer un article de manière sécurisée
    public void deleteArticle() {
        // Demander l'ID de l'article
        long id = SafeInputReader.askLong("Veuillez saisir l'ID de l'article à supprimer (ou 'q' pour annuler) : ");

        // Rechercher l'article
        Article article = getArticle(id);
        if (article == null) {
            System.out.println("Article non trouvé.");
            return;
        }

        // Afficher un résumé de l'article
        System.out.println("Article trouvé :");
        System.out.println("Marque : " + article.getBrand());
        System.out.println("Modèle : " + article.getDescription());
        System.out.println("Prix : " + article.getPrice());

        // Demander confirmation avant suppression
        String confirm = SafeInputReader.askString(
                "Voulez-vous vraiment supprimer cet article ? (y/n, q pour annuler) : "
        ).trim().toLowerCase();

        if (confirm.equals("q")) {
            System.out.println("Suppression annulée.");
            return;
        }

        // Vérifier si l'utilisateur a répondu "oui" via le Helper
        if (Helper.checkYes(confirm)) {
            // Supprimer l'article
            articleRepository.deleteArticleById(id);
            System.out.println("Article supprimé avec succès.");
        } else {
            System.out.println("Suppression annulée.");
        }

        //wait
        SafeInputReader.waitForEnter("Press Enter to continue...");
    }




    //----------------------------HELPER FUNCTIONS

    public Article getArticle(long id) {
        return articleRepository.findById(id)
                .orElse(null);
    }
}

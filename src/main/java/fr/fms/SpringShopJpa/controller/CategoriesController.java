package fr.fms.SpringShopJpa.controller;

import fr.fms.SpringShopJpa.dao.CategoryRepository;
import fr.fms.SpringShopJpa.entities.Article;
import fr.fms.SpringShopJpa.entities.Category;
import fr.fms.SpringShopJpa.entities.Category;
import fr.fms.SpringShopJpa.entities.Category;
import fr.fms.SpringShopJpa.helper.Helper;
import fr.fms.SpringShopJpa.helper.SafeInputReader;
import fr.fms.SpringShopJpa.view.ArticlesView;

import java.util.List;


public class CategoriesController {
    private final CategoryRepository categoryRepository;

    //constructor
    public CategoriesController(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // Function to show 1 category according to id
    public void showOneCategory() {
        // Ask for the category ID safely
        long id = SafeInputReader.askLong("Please insert the id: ");

        // Find the category
        categoryRepository.findById(id).ifPresentOrElse(
                categ -> System.out.println(categ),        // Exists
                () -> System.out.println("Not found")     // Not exists
        );

        //wait
        SafeInputReader.waitForEnter("Press Enter to continue...");
    }


    //function to create category
    public void createCategory(){
        // Ask brand (cannot be empty)
        String ftrName = "";
        while(ftrName.isEmpty()) {
            ftrName = SafeInputReader.askString("Insert name (cannot be empty): ");
            if(ftrName.isEmpty()) {
                System.out.println("Name cannot be empty!");
            }
        }

        //now lets create
        Category c = new Category();
        c.setName(ftrName);
        this.categoryRepository.save(c);

        System.out.println("Created!" + c);

        //wait
        SafeInputReader.waitForEnter("Press Enter to continue...");
    }


    // Fonction pour supprimer un category de manière sécurisée
    public void deleteCategory() {
        // Demander l'ID de l'category
        long id = SafeInputReader.askLong("Veuillez saisir l'ID de la category à supprimer (ou 'q' pour annuler) : ");

        // Rechercher l'category
        Category category = getCategory(id);
        if (category == null) {
            System.out.println("Category non trouvé.");
            return;
        }

        // Afficher un résumé de l'category
        System.out.println("Category trouvé :");
        System.out.println("Nom : " + category.getName());

        // Demander confirmation avant suppression
        String confirm = SafeInputReader.askString(
                "Voulez-vous vraiment supprimer cet category ? (y/n, q pour annuler) : "
        ).trim().toLowerCase();

        if (confirm.equals("q")) {
            System.out.println("Suppression annulée.");
            return;
        }

        // Vérifier si l'utilisateur a répondu "oui" via le Helper
        if (Helper.checkYes(confirm)) {
            // Supprimer l'category
            categoryRepository.deleteCategoryById(id);
            System.out.println("Category supprimé avec succès.");
        } else {
            System.out.println("Suppression annulée.");
        }

        //wait
        SafeInputReader.waitForEnter("Press Enter to continue...");
    }


    // Function to update an category
    public void updateCategoryData() {
        // Ask for the category ID safely
        long id = SafeInputReader.askLong("Please insert the id: ");

        // Get the category
        Category category = getCategory(id);
        if (category == null) {
            System.out.println("Category not found.");
            return;
        }

        // Display current category info
        System.out.println("Current category: " + category);

        // Confirm if this is the correct category
        String confirm = SafeInputReader.askString("Is this the correct category? (y/n): ").toLowerCase();
        if (!Helper.checkYes(confirm)) {
            System.out.println("Update cancelled.");
            return;
        }

        // ---- Modify name ----
        String ftrName = SafeInputReader.askString(
                "Modify brand [" + category.getName() + "] (leave empty to keep the same): "
        );
        if (ftrName.isEmpty()) ftrName = category.getName();

        // ---- Apply modifications ----
        categoryRepository.updateCategoryById(category.getId(), ftrName);
        System.out.println("Category updated successfully: " + getCategory(category.getId()));

        //wait
        SafeInputReader.waitForEnter("Press Enter to continue...");
    }

    public void getAllArticlesFromCategory(){
        //get categs
        System.out.println(categoryRepository.findAll());

        //input
        long categId = SafeInputReader.askLong("Choose the category via the id",Helper.MIN_ID, Long.MAX_VALUE);

        //get from DB
        List<Article> listArticles = categoryRepository.findById(categId).get().getArticles();

        //print it
        //clean screen
        Helper.cleanScreen();
        // Display current article info
        ArticlesView.printArticlesTable(listArticles);

        //wait
        SafeInputReader.waitForEnter("Press Enter to continue...");
    }

    //----------------------------HELPER FUNCTIONS

    public Category getCategory(long id) {
        return this.categoryRepository.findById(id)
                .orElse(null);
    }
}

package fr.fms.SpringShopJpa.view;

import fr.fms.SpringShopJpa.controller.ArticlesController;
import fr.fms.SpringShopJpa.dao.ArticleRepository;
import fr.fms.SpringShopJpa.dao.CategoryRepository;
import fr.fms.SpringShopJpa.entities.Article;
import fr.fms.SpringShopJpa.helper.Helper;
import fr.fms.SpringShopJpa.helper.SafeInputReader;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class TabView {
    //controller
    ArticlesController articlesController;

    //constructor
    public TabView(ArticleRepository articleRepo, CategoryRepository categoryRepo) {
        articlesController = new ArticlesController(articleRepo, categoryRepo);
    }


    public void showPageableArticles(){
        //initialize
        boolean paging = true;
        int pageNb = 1;
        String command;

        //quantity per page
        int quantityPerPage = 5;

        //articles quantity
        int totalArticles = articlesController.getArticles().size();

        //get quantity of pages
        int quantityOfPages = (int) Math.ceil((double) totalArticles / quantityPerPage);

        while (paging){
            //--fix pageNb overvalue--
            if(pageNb < 1){
                pageNb = 1;
            }
            else if(pageNb > quantityOfPages) {
                pageNb = quantityOfPages;
            }

            //--print area--
            System.out.println("EXIT  : exit this menu");
            System.out.println("PREV  : previous page");
            System.out.println("NEXT  : next page");
            System.out.println("PAGE  : select a page quantity [5 by default]");

            //--print article list--
            System.out.println();
            System.out.println(Helper.bar+Helper.bar);
            List<Article> articleList = articlesController.getArticles(pageNb,quantityPerPage).getContent();
            ArticlesView.printArticlesTable(articleList);
            System.out.println(Helper.bar+Helper.bar);

            //----print page counter----
            System.out.print("PREV [ ");

            for(int i=0; i<quantityOfPages; i++){
                if(i+1 == pageNb){
                    System.out.print(" {"+(i+1)+"} ");
                }else{
                    System.out.print(" "+(i+1)+" ");
                }
            }
            System.out.print(" ] NEXT");
            System.out.println();

            //handle commands
            command = SafeInputReader.askString("Insert the command : ");

            switch(command.toLowerCase()){
                case "exit" -> paging = false;
                case "prev" ->pageNb--;
                case "next" ->pageNb++;
                case "page" -> {
                    quantityPerPage = SafeInputReader.askInt("Please insert the page quantity [from 1 to "+totalArticles+"] : ", 1, Integer.MAX_VALUE);
                    //if the user sets a too big quantity, it will be limited to the number of articles
                    if(quantityPerPage > totalArticles){
                        quantityPerPage = totalArticles;
                    }
                }
                default -> System.out.println("Command not found");
            }
        }
        //exit the loop so clean the screen hehe
        Helper.cleanScreen();
    }
}

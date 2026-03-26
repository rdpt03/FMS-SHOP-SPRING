package fr.fms.SpringShopJpa.helper;

import java.util.Arrays;
import java.util.List;

public class Helper{
    //text bars
    public static final String bar = "---------------------------------------";
    public static final String separator = "****************";


    //min id possible
    public static final long MIN_ID = 1;


    //print multiple strings
    public static void printLines(String... args){
        for(String arg : args){
            System.out.println(arg);
        }
    }

    
    //get yes available options
    public static List<String> getYesOptions(){
        return Arrays.asList("y", "yes", "sim", "oui");
    }

    
    //check is the yes is yes
    public static boolean checkYes(String y){
        return getYesOptions().contains(y);
    }


    //truncate string
    public static String truncate(String text, int maxWidth) {
        if (text == null) return "";
        if (text.length() <= maxWidth) return text;
        return text.substring(0, maxWidth - 3) + "...";
    }

    public static void cleanScreen(){
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}

package fr.fms.SpringShopJpa.helper;

import java.util.Arrays;
import java.util.List;

public class Helper{

    public static final long MIN_ID = 1;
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
}

package com.generics;
import java.util.ArrayList;
import java.util.List;

public class UpperBoundWildcard {

    public static double sum(List<? extends Number> list){

        double sum=0;
        for(Number n : list){
            sum += n.doubleValue();
        }
        return sum;
    }


    public static class LowerBoundWildCard {

        public static void addElements(List<? super Integer> list){

            for (int i =0;i<10;i++){
                list.add(i);
            }

            for(Object i : list){
                System.out.println(i);
            }
        }
    }
    
}

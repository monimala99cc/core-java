package com.lists;

import java.util.ArrayList;
import java.util.List;

public class Views {

    List<Integer> list = new ArrayList<>();

    public void views_sub_lists(){

        //create the list:

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        //create a window/ view on original list

        List<Integer> sublist= list.subList(1, 3);
        sublist.add(2, 50); //will change the original list
        sublist.clear(); //will clear all the elements from original list that was port of the sublist


        list.add(90);
        System.out.println(sublist); //ConcurrentModificationException cant remove or add to origianl list else it breaks the window

        
    }
    
}

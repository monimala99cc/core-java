package com.lists;

import java.util.ArrayList;
import java.util.List;

public class Lists {

    List<String> list = new ArrayList<>();

    public void listOps(){
    list.add("Apple");
    list.add("Peach");
    list.add("Strawberry");
    list.add("Kiwi");

    System.out.println("List of fruits:"+list);
    System.out.println("List size: "+list.size());
    System.out.println("First Element: "+list.getFirst());
    System.out.println("Last Element: "+list.getLast());
    System.out.println(list.set(3, "Orange"));
    System.out.println(list.remove(1));
    System.out.println("List of fruits:"+list);
    System.out.println(list.get(-1)); //IndexOutOfBoundsException
    }

    
}

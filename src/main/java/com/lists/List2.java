package com.lists;

import java.util.ArrayList;
import java.util.List;

public class List2 {
    List<Integer> list=new ArrayList<>();

    public void listOps(){
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(20);
        list.add(40);
        list.add(20);
        int index=  list.lastIndexOf(20);
        System.out.println(list.indexOf(20));
        System.out.println(index);
        int in= list.get(99);  //java.lang.IndexOutOfBoundsException
        System.out.println(in);
    }

    public void allIndexes(List<Integer> list, int target){

        List<Integer> lt=new ArrayList<>();
        int count =0;
        for (Integer i:list){
            if(i.equals(target)){
                lt.add(count);
                
            }
            count++;
        }
        System.out.println(list);
        System.out.println("Indexes of "+target+" is: "+lt);
    }

}

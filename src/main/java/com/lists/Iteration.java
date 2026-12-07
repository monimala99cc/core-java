package com.lists;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Iteration {

    List<Integer> list = new ArrayList<>();

    public void iterate(){

        list.add(10);
        list.add(20);
        list.add(-30);
        list.add(-40);
        list.add(50);

    //     //classic for loop
    //     System.out.println("Classic for loop");
    //     for(int i=0;i<list.size();i++){
    //         System.out.println(list.get(i));
    //     }


    //     //for each loop
    //     System.out.println("for each loop");

    //     for(Integer i:list){
    //         System.out.println(i);
    //     }

    //     //forEach Loop with lambda expression
    //     System.out.println("forEach with lambda exp");
        

    //    list.forEach(integer -> System.out.println(integer));

    //    //using Iterator traversing forward
    //     System.out.println("Iterator");
        ListIterator<Integer> li= list.listIterator();

    //    Iterator<Integer> it = list.iterator();
    //     while(it.hasNext()){
    //         Integer integer=it.next();
    //         System.out.println(integer);
    //     }

    //add -1 after even numbers
        while(li.hasNext()){
            Integer it=li.next();
            if(it%2==0){
                li.add(-1);
            }
        }
    //remove all even numbers
    ListIterator<Integer> li1= list.listIterator();
    while(li1.hasNext()){
        Integer it=li1.next();
        if(it%2==0){
            li1.remove();
        }
    }
    System.out.println(list);

    //using Iterator traversing backward
        
        ListIterator<Integer> li_back=list.listIterator(list.size());

        // while( li_back.hasPrevious()){
        //     //System.out.println("Next Index: "+li_back.nextIndex());
        //     //System.out.println("Previous Index: "+li_back.previousIndex());
        //     //System.out.println(li_back.previous());

        //     if (li_back.previous()<0)
        //     {
        //         li_back.set(0);
        //     }
        // }

        
    }
    
}

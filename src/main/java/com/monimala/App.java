package com.monimala;

import com.lists.Arraylist;
import com.lists.Views;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );

    //     Integer [] arr = {1,6,7,9};
    //     BoundedTypes bt=new BoundedTypes();
    //     System.out.println(bt.compareEle(arr, 4));
    //     // System.out.println(bt.isGreater("lolo","moni")); //incompatible bounds


    //     UpperBoundWildcard wubw= new UpperBoundWildcard();
    //    System.out.println( wubw.sum(List.of(1,2,3,4)));
    //    System.out.println( wubw.sum(List.of(1.3,2.7,3.5,4.9)));

    //     LowerBoundWildCard lbwc = new LowerBoundWildCard();
    //     lbwc.addElements(new ArrayList<>());

        // Pair<Integer, String> p1 = new Pair<>(1,"apple");
        // Pair<Integer, String> p2 = new Pair<>(1,"bb");

        // System.out.println(p1.getKey());
        // System.out.println(p1.getValue());

        // Generics_Method gm= new Generics_Method();
        // System.out.println(gm.compareObject(p1, p2));


        // LISTS//
        // Lists lt= new Lists();
        // lt.listOps();
        // List2 ltst2 =new List2();
        // //ltst2.listOps();
        // //ltst2.allIndexes(List.of(10, 20, 30, 20, null, 20), 20);

        // Iteration it =new Iteration();
        // it.iterate();
        


        //views and sub lists

        Views subView= new Views();
        //subView.views_sub_lists();


        Arraylist al= new Arraylist();
        al.arrays();
    }
}

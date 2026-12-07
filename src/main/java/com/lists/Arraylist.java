package com.lists;
import java.util.Arrays;
import java.util.List;


public class Arraylist {

    List<Integer> array_aslist = Arrays.asList(1, 2, 3);
    List<Integer> list_of= List.of(1,2,3,4);

    public void arrays(){

        array_aslist.add(5); //will throw java.lang.UnsupportedOperationException
        array_aslist.add(6);

        array_aslist.remove(2);

        list_of.add(8);
        list_of.add(90);

        System.out.println(array_aslist);
        System.out.println(list_of);


    }

}

package com.generics;

//  interface Comparable<T> {
//     public int compareTo(T o);
// }

public class BoundedTypes{

    public <T extends Comparable<T>> int compareEle(T[] arrayEle, T element){


        int count =0;
        for (T e : arrayEle){
            if(e.compareTo(element)>0){
                ++count;
            }
        }
        return count;
    }


    public <T extends Number> boolean isGreater(T val1,T val2){

        return (val1.doubleValue()>val2.doubleValue());
    }
    
}

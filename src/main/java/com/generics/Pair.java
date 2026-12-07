
package com.generics;



public class Pair<K,V>{

    K key;
    V value;

    public Pair(K key, V value){
        this.key=key;
        this.value=value;
    }

    public K getKey(){
        return this.key;
    }
    public  V getValue(){
        return  this.value;
    }

 public static class Generics_Method {
    public static <K, V> boolean compareObject(Pair<K,V> p1, Pair<K,V>p2) {
        return (p1.getKey().equals(p2.getKey())&&(p1.getValue().equals(p2.getValue())));
    }
}
}



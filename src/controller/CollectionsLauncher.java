package controller;


import collections.MyArrayList;
import collections.MyList;

import java.util.ArrayList;

/**
 * @author Vincent Velthuizen
 * Purpose for the class
 */
public class CollectionsLauncher {

    public static void main(String[] args) {
        MyList list = new MyArrayList();

        list.add(0);
        list.add(1);
        list.add(2);
        list.add(3);

        System.out.println(list.get(3));

        ArrayList<Integer> test = new ArrayList<>();
    }

}

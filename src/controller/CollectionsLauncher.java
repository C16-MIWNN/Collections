package controller;


import collections.MyArrayList;
import collections.MyList;

import java.util.ArrayList;
import java.util.LinkedList;

/**
 * @author Vincent Velthuizen
 * Purpose for the class
 */
public class CollectionsLauncher {

    public static void main(String[] args) {
        MyList<Double> list = new MyArrayList<>();

        list.add(0.0);
        list.add(1.5);
        list.add(2d);
        list.add(3d);

        System.out.println(list.get(3));

        ArrayList<Integer> test = new ArrayList<>();
    }

}

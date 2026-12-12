package com.pp.sun.search_algorithm;

import java.util.Arrays;
import java.util.List;

public class BinarySearch {

    public static void main(String[] args) {

        List<Integer> in = Arrays.asList(10, 20, 30, 40, 50, 60, 70, 80, 90, 100);
        int key = 77;

        int end = in.size()-1;
        int mid  , start = 0;

        while (start <= end ) {
             mid = (start + end) / 2;
            if (key > in.get(mid)) {
                start = mid+1;
                end = end;
            } else if (key < in.get(mid)) {
                start = start;
                end = mid-1;
            } else {
                System.out.println(in.get(mid));
                break;
            }
        }

        System.out.println("given key is not in list of attribute ...!");
    }
}
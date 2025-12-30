/**
 * Java program to use Dequeue collection.
 */
package com.mycollections;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating new collection
        Deque<Integer> myDequeue = new ArrayDeque<>();

        // Checking size of myDequeue and printing to console
        System.out.println("Size of myDequeue is " + myDequeue.size());

        // Adding elements to myDequeue
        myDequeue.add(3);
        myDequeue.add(9);
        myDequeue.add(12);
        myDequeue.add(15);

        // Checking size of myDequeue and printing to console
        System.out.println("Size of myDequeue is " + myDequeue.size());

        // Printing elements of myDequeue
        System.out.println(myDequeue);

        // Printing the first element of myDequeue to console
        System.out.println("The first element is " + myDequeue.getFirst());

        // Printing the last element of myDequeue to console
        System.out.println("The last element is " + myDequeue.getLast());

        // Adding element in the beginning of myDequeue
        myDequeue.offerFirst(18);

        // Printing elements of myDequeue
        System.out.println(myDequeue);

        // Adding element in the end of myDequeue
        myDequeue.offerLast(21);

        // Printing elements of myDequeue
        System.out.println(myDequeue);

        // Showing the first element and deleting it
        System.out.println(myDequeue.pollFirst());

        // Printing elements of myDequeue
        System.out.println(myDequeue);

        // Showing the last element and deleting it
        System.out.println(myDequeue.pollLast());

        // Printing elements of myDequeue
        System.out.println(myDequeue);
    }
}
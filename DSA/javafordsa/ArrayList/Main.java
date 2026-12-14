import java.io.*;
import java.util.*;

public class Main {

    public static  void main(String[] args){
        ArrayList<Integer> arrlist = new ArrayList<>();

        arrlist.add(10);
        arrlist.add(20);
        arrlist.add(30);
        arrlist.add(40);
        arrlist.addFirst(5);
        arrlist.addLast(100);
        // arrlist.removeLast();
        arrlist.removeFirst(); // remove first
        arrlist.add(2, 500); //insert with indexing
        arrlist.set(2, 1000) ; //update value

        System.out.println(arrlist + " ");
        System.out.println(arrlist.get(0) + " ");
        System.out.println(arrlist.size() + " ");
        System.out.println(arrlist.reversed() + " ");
        // System.out.println(arrlist.stream() + " ");


        // second array
        ArrayList<Integer> arrlist2 = new ArrayList<>();  


        // get value using loop
        //  for(int i: arrlist){
        //     arrlist2.add(i);
        //  }

        // get vaule using second loop
        for(int i = 0; i < arrlist.size(); i++){
            int val = arrlist.get(i);
            arrlist2.add(val);
        }


        System.out.println("second arraylist" + " " + arrlist2 + " ");
        


        // expriments
        // int max = arrlist.get(0);
        // int sum = 0;

        // for(int i: arrlist){
        //     if(i > max){
        //         max = i;
        //     }

        //     sum += i;

        // }

        // System.out.println(max);
        // System.out.println(sum);





    }
    
}

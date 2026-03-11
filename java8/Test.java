package java8;

import java.util.ArrayList;
import java.util.Collections;

public class Test {
    public static void main(String args[]){
        ArrayList<Employee> al = new ArrayList<>();
        al.add(new Employee("Himani",30));
        al.add(new Employee("Harshita",26));
        al.add(new Employee("Rahul",20));

        System.out.println(al);
        //Collections.sort(al,(e1,e2) -> (e1.eno>e2.eno)?1:(e1.eno<e2.eno)?-1:0);
        Collections.sort(al,(e1,e2) -> e1.name.compareTo(e2.name));
        System.out.println(al);
    }
    //(e1,e2) -> (e1.eno>e2.eno)?-1:(1.eno<e2.eno)?1:0;
}

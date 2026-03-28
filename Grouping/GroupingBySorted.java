package Grouping;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.*;
import java.util.stream.Collectors;

public class GroupingBySorted {

    public static void main(String args[]){
        Employee emp1 = new Employee("Himani",30);
        Employee emp2 = new Employee("Harshita",26);
        Employee emp3 = new Employee("Urvara",30);
        Employee emp4 = new Employee("Prashant",33);
        Employee emp5 = new Employee("Isha",33);
        Employee emp6 = new Employee("Isha",33);

        List<Employee> empList = new ArrayList<>();
        empList.add(emp1);
        empList.add(emp2);
        empList.add(emp3);
        empList.add(emp4);
        empList.add(emp5);
        empList.add(emp6);

       Map<Integer,List<Employee>> mp = empList.stream().collect(Collectors.groupingBy(x->x.age,TreeMap::new,Collectors.toList()));

       for(Map.Entry<Integer,List<Employee>> result : mp.entrySet()){
           System.out.println(result.getKey());
           for(Employee emp : result.getValue()){
               System.out.print(emp.name + " ");
           }
           System.out.println();
       }
    }

}

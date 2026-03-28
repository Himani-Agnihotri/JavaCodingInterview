package Grouping;

import java.util.*;
import java.util.stream.Collectors;

public class GroupingBy {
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

        Map<Integer,List<Employee>> mp =  empList.stream().collect(Collectors.groupingBy(x->x.age));
        for(Map.Entry<Integer, List<Employee>> res : mp.entrySet() ){
            int key = res.getKey();
            System.out.println("Employee Age: "+ key);
            List<Employee> resValue = res.getValue();
            for(Employee emp : resValue){
                System.out.println("Employee Name: "+ emp.name);
            }
            System.out.println();
        }
    }
}

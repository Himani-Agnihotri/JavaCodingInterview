package Sorting;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SortingExample {
    public static void main(String args[]){
        Employee emp1 = new Employee("Himani", "1700000");
        Employee emp2 = new Employee("Prashant","4000000");
        Employee emp3 = new Employee("Ali","1300000");
        Employee emp4 = new Employee("Hartik","1800000");

        List<Employee> empList = new ArrayList<>();
        empList.add(emp1);
        empList.add(emp2);
        empList.add(emp3);
        empList.add(emp4);

        List<Employee> sortedEmp = empList.stream().sorted((a,b) -> Integer.parseInt(b.salary) - Integer.parseInt(a.salary)).collect(Collectors.toUnmodifiableList());
        sortedEmp.forEach(x -> {System.out.print(x.name+ " ");System.out.println(x.salary);});

        System.out.println();
        System.out.println("Top Two Employees Are: ");
        // Fetch Top 3 employees
        List<Employee> topThreeEmp = sortedEmp.stream().limit(2).collect(Collectors.toUnmodifiableList());
        topThreeEmp.forEach(x -> {System.out.print(x.name+ " ");System.out.println(x.salary);});

    }
}

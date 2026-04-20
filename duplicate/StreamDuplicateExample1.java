package duplicate;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamDuplicateExample1 {
    public static void main(String args[]){

        Employee emp1 = new Employee("30","Himani");
        Employee emp2 = new Employee("30","Himani");
        Employee emp3 = new Employee("25","Harshita");
        Employee emp4 = new Employee("19","Rahul");
        Employee emp5 = new Employee("19","Prashant");


        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(emp1);
        employeeList.add(emp2);
        employeeList.add(emp3);
        employeeList.add(emp4);
        employeeList.add(emp5);

        Set<String> duplicateNames = new HashSet<>();
        // Duplicate Elements
        Set<Employee> result = employeeList.stream().filter(x -> !duplicateNames.add(x.name)).collect(Collectors.toSet());
        result.forEach(x-> System.out.println(x.name));

        System.out.println();

        Set<String> uniqueElements = employeeList.stream().map(x->x.name).collect(Collectors.toSet());
        uniqueElements.forEach(y->System.out.println(y));

    }
}

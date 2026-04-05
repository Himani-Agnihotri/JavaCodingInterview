package Statistics;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StatisticsExample2 {
    public static void main(String args[]){

        Employee emp1 = new Employee("30","Himani");
        Employee emp2 = new Employee("26","Harshita");
        Employee emp3 = new Employee("19","Rahul");
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(emp1);
        employeeList.add(emp2);
        employeeList.add(emp3);

        List<Integer> empAgesList = employeeList.stream().map(x -> Integer.parseInt(x.age)).sorted().
                skip(1).limit(2).collect(Collectors.toList());
        empAgesList.forEach(x-> System.out.println(" "+x+ " "));

    }
}

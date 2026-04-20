package GroupingByCount;

import duplicate.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Counting {
    public static void main(String args[]){
        Employee emp1 = new Employee("Himani","30");
        Employee emp2 = new Employee("Harshita","26");
        Employee emp3 = new Employee("Rahul","19");
        Employee emp4 = new Employee("Himani","33");

        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(emp1);
        employeeList.add(emp2);
        employeeList.add(emp3);
        employeeList.add(emp4);

        List<String> employeeNames = employeeList.stream().map(x->x.age).collect(Collectors.toUnmodifiableList());

        Map<String,Long> employeeMap = employeeNames.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        for(Map.Entry<String,Long> mp : employeeMap.entrySet()){
            System.out.print(mp.getKey()+ " " + mp.getValue()+ " ");
            System.out.println();
        }

    }
}

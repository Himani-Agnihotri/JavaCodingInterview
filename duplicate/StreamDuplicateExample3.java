package duplicate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamDuplicateExample3 {
    public static void main(String args[]){
        Employee emp1 = new Employee("30","Himani");
        Employee emp2 = new Employee("30","Himani");
        Employee emp3 = new Employee("18","Rahul");
        Employee emp4 = new Employee("18","Rahul");
        Employee emp5 = new Employee("34","Prashant");

        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(emp1);
        employeeList.add(emp2);
        employeeList.add(emp3);
        employeeList.add(emp4);
        employeeList.add(emp5);

        List<String> names = employeeList.stream().map(x->x.name).collect(Collectors.toList());

        Set<String> duplicateEmpValues = names.stream()
                .filter(y-> Collections.frequency(names,y)>1).collect(Collectors.toSet());

        duplicateEmpValues.forEach(z -> System.out.println(z));

    }
}

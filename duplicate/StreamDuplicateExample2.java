package duplicate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamDuplicateExample2 {
    public static void main(String args[]){
        Employee emp1 = new Employee("30","Himani");
        Employee emp2 = new Employee("30","Himani");
        Employee emp3 = new Employee("34", "Scoopy");
        Employee emp4 = new Employee("34", "Scoopy");
        Employee emp5 = new Employee("19", "Rahul");

        List<Employee> empList = new ArrayList<>();
        empList.add(emp1);
        empList.add(emp2);
        empList.add(emp3);
        empList.add(emp4);
        empList.add(emp5);

        Map<String,Long> result = empList.stream().map(x->x.name).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        Set<String> duplicateNames = result.entrySet().stream().filter(x->x.getValue()>1).map(x->x.getKey()).collect(Collectors.toSet());
        duplicateNames.forEach(y -> System.out.println(y));

    }
}

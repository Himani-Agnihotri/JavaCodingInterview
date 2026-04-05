package Statistics;

import java.util.ArrayList;
import java.util.IntSummaryStatistics;
import java.util.List;

public class StatisticsExample1 {

    public static void main(String args[]){

        Employee emp1 = new Employee("30","Himani");
        Employee emp2 = new Employee("26","Harshita");
        Employee emp3 = new Employee("19","Rahul");
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(emp1);
        employeeList.add(emp2);
        employeeList.add(emp3);

        IntSummaryStatistics summaryStatistics = employeeList.stream().mapToInt(x->Integer.parseInt(x.age)).summaryStatistics();
        System.out.println("Minimum Age: "+ summaryStatistics.getMin());

    }
}

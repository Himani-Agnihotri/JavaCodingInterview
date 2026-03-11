package java8;

public class Employee1 {

    String salary;
    int empId;

    Employee1(String salary, int empId){
        this.salary = salary;
        this.empId = empId;
    }

    public String toString(){
        return "Employee "+ salary + ":" + empId;
    }

}

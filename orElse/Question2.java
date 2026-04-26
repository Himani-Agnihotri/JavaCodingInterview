package orElse;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class Question2 {
    public static void main(String args[]){
        Empl emp1 = new Empl(1,"himani");
        Empl emp2 = new Empl(2,"");
        Empl emp3 = new Empl(3,null);

        List<Empl> arrList = new ArrayList<>();
        arrList.add(emp1);
        arrList.add(emp2);
        arrList.add(emp3);

        String res = "Himani";
        String name = Optional.ofNullable(res).orElseGet(() -> "Default");
        System.out.println(name);
        
    }
}

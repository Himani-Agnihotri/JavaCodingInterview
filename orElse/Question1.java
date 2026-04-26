package orElse;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class Question1 {
    public static void main(String args[]){
        Empl emp1 = new Empl(1,"himani");
        Empl emp2 = new Empl(2,"");
        Empl emp3 = new Empl(3,null);

        List<Empl> arrList = new ArrayList<>();
        arrList.add(emp1);
        arrList.add(emp2);
        arrList.add(emp3);

        Set<String> names = arrList.stream().map(x->x.name).collect(Collectors.toSet());
        names.forEach(x -> System.out.println(x));

        String res = null;
        for(String name: names){
            //res = name;
            break;
        }
        String name = Optional.ofNullable(res).orElse("Default");
        System.out.println(name);
    }
}

package orElse;

import java.util.Optional;

public class Question3 {
    public static void main(String args[]){
        String res = null;
        String name = Optional.ofNullable(res).orElseThrow(() -> new IllegalArgumentException("Illegal Argument"));
        System.out.println(name);
    }
}

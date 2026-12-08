//program for built-in function interface using lambda
import java.util.function.*;
import java.util.*;
public class ex2 {
    String n;
    void main()

    {
        Supplier<String> set=()->this.n="HEllo";
        Predicate<String> check=(n)->n.length()<10;
        Function<String,String> lower=(n)->n.toLowerCase();
        Consumer<String> dis=(n)->System.out.println(n);
        set.get();
        if(check.test(n))
        {

            dis.accept( lower.apply(n));
        }
    }
}

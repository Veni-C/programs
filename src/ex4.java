//program to implement method refernce particular and arbitary object
import java.util.stream.*;
import java.util.*;
class printer
{
    void display(String s)
    {

        System.out.println(s);
    }
}
class employee
{
    String n;
    employee(String n)
    {

        this.n=n;
    }
    boolean check()
    {

        return this.n.length()<10;
    }
}
public class ex4 {
void main()
{
    List<String> n=List.of("aaa","bbb","ccc");
    List<employee> e = List.of(
            new employee("anu"),
            new employee("priya"),
            new employee("aruna")
    );
    printer p=new printer();
    n.forEach(p::display);
    e.stream().filter(employee::check).map(x -> x.n).forEach(System.out::println);
}
}

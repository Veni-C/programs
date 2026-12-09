//to implement function interface with default,static methods
import java.util.function.*;
@FunctionalInterface
interface sample
{
    abstract void display();
    default void check(int x,int y)
    {
        if(x>y)
        {
            System.out.println(x+" is greater");
        }
        else
        {
            System.out.println(y+" is greater");
        }
    }
    static void print()
{
    System.out.println("welcome");
}
}
public class ex5 {
    void main()
    {
        sample ob=()->System.out.println("hi");
        ob.display();
        sample.print();
        ob.check(10,20);
    }
}

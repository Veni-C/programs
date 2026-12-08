//program for basic function interface with lambda

@FunctionalInterface
interface calculate
{
    void operation(int x,int y);
}
public class ex1 {

    void main()
    {
        calculate add=(x,y)->System.out.println(x+y);
        add.operation(10,20);
        calculate sub=(x,y)->System.out.println(x-y);
        sub.operation(20,10);
        calculate mul=(x,y)->System.out.println(x*y);
        mul.operation(2,3);
        calculate div =(x,y)->System.out.println(x/y);
        div.operation(10,2);
    }
}

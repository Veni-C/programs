//combination of functional interface and stream
import java.util.function.*;
import java.util.*;
class stu
{
    String n;
    int m;
    stu(String n,int m)
    {
        this.n=n;
        this.m=m;
    }
}
public class ex6 {
    void main(){
    Predicate<stu> check=(obj->obj.m>60);
    Consumer<stu> dis=(obj)->System.out.println(obj.n+" "+obj.m);
    Function<stu,String> extract=(obj)->obj.n;
    Supplier<stu> create=()->new stu("ddd",69);
    stu s=create.get();
    if(check.test(s))
    {
        String name=extract.apply(s);
        System.out.println(name);

    }
    dis.accept(s);



        List<stu> ob = List.of(
                new stu("aaa", 34),
                new stu("bbb", 65),
                new stu("ccc", 87),
                new stu("ddd", 45)
        );
        ob.stream().filter(check).forEach(dis);
}}

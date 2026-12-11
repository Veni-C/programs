//program to implement stream, lambda
import java.util.*;
import java.util.stream.*;
public class ex3 {
    void main(){
        List<Integer> al = List.of(10, 20, 30, 40,10, 20, 30, 40);
al.stream().filter(n->n>20 && n%2==0).distinct().sorted(Comparator.reverseOrder()).limit(3).forEach(n->System.out.println(n));
List<Integer> res=al.stream().map(n->n*2).toList();
long s=res.stream().skip(1).count();
System.out.println(res);
System.out.println(s);
int maxVal = al.stream().max(Comparator.naturalOrder()).orElse(0);
int minVal = al.stream().min(Comparator.naturalOrder()).orElse(0);
        System.out.println( maxVal +  minVal);
        long totalCount = al.stream().collect(Collectors.counting());
        double doubleSum = al.stream().collect(Collectors.summingDouble(n -> n));
        System.out.println( totalCount +doubleSum);
}}

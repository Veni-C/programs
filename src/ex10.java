//1. Use parallelStream().
//2. Use map() to multiply every number by 2.
//3. Use reduce() to calculate the sum of all transformed numbers.
//4. Print the result.

import java.util.*;
import java.util.stream.*;
public class ex10 {
    void main(){
List<Integer> l=List.of(1,2,3,4,5,6,7,8,9,0);
System.out.println(l.parallelStream().map(n->n*2).reduce(0,(a,b)->a+b));
}}

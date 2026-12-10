//An online shopping application offers a 10% discount on every product.
//
//Create a List<Integer> containing product prices:
//
//1000, 2000, 3000, 4000
//
//Requirements:
//1. Create a functional interface called Discount.
//2. It should have one abstract method that accepts a price and returns the discounted price.
//3. Implement it using a lambda expression.
//4. Print the discounted price of every product.

import java.util.function.*;
import java.util.*;
import java.util.stream.*;
public class ex11 {
    void main()
    {
    List<Integer> l=List.of(10000,20000,30000);
    Function<Integer,Integer> dis=p->p - (p * 10 / 100);
    l.stream().map(e->dis.apply(e)).forEach(System.out::println);
}}

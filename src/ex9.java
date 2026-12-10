
//Write a Java program to:
//1. Create a date: 2025-01-15.
//2. Print the year, month and day.
//3. Add 30 days to that date.
//4. Subtract 2 months from that date.
//5. Check whether the original date is before 2025-05-10.

import java.time.*;
import java.util.*;
public class ex9 {
    void main() {
        LocalDate d = LocalDate.of(2025, 01, 15);
        System.out.println(d);
        System.out.println(d.getDayOfMonth());
        System.out.println(d.getYear());
        System.out.println(d.getMonth());
        System.out.println(d.plusDays(30));
        System.out.println(d.minusMonths(2));
        LocalDate d2=LocalDate.of(2025,05,10);
        if(d.isBefore(d2))
        {
            System.out.println("yes");
        }
        else {
            System.out.println("no");
        }
    }
}

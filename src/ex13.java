// program to implement StringJoiner
import java.util.*;

class ex13 {
    void main() {
        StringJoiner sj = new StringJoiner(", ", "[", "]");

        sj.add("Pen");
        sj.add("Book");
        sj.add("Bag");

        System.out.println(sj);

        StringJoiner sj2 = new StringJoiner(", ");
        sj2.add("Pencil");
        sj2.add("Scale");

        sj.merge(sj2);
        System.out.println(sj);

        System.out.println(sj.length());

        StringJoiner sj3 = new StringJoiner(", ");
        sj3.setEmptyValue("Empty cart");
        System.out.println(sj3);

        String s = sj.toString();
        System.out.println(s);
    }
}
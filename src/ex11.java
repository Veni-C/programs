//to implement comparable and comparator

import java.util.*;

class stud implements Comparable<stud> {
    int age;
    String name;
    stud(int age, String name) {
        this.age = age;
        this.name = name;
    }
    public int compareTo(stud s) {
        return this.age - s.age;
    }
    public String toString() {
        return name + " " + age;
    }
}
public class ex11 {
    void main()
    {
        List<stud> al = new ArrayList<>();

        al.add(new stud(22, "aaa"));
        al.add(new stud(19, "cccc"));
        al.add(new stud(21, "bbbb"));
        Collections.sort(al);
        al.forEach(System.out::println);
        Comparator<stud> c = (s1, s2) -> s1.name.compareTo(s2.name);
        Collections.sort(al, c);
        al.forEach(System.out::println);
    }
}


//to implement longadder, doubleadder
import java.util.concurrent.atomic.*;

class ex15 {
    void main() {

        LongAdder a = new LongAdder();

        a.add(100);
        a.increment();
        a.add(200);

        System.out.println("LongAdder: " + a.sum());
        System.out.println("Sum then reset: " + a.sumThenReset());

        a.add(50);
        a.reset();
        System.out.println("After reset: " + a.sum());


        LongAccumulator b = new LongAccumulator((x,y) -> x+y, 0);

        b.accumulate(100);
        b.accumulate(200);
        b.accumulate(300);

        System.out.println("LongAccumulator: " + b.get());
        System.out.println("Then reset: " + b.getThenReset());

        b.accumulate(500);
        b.reset();
        System.out.println("After reset: " + b.get());


        DoubleAdder c = new DoubleAdder();

        c.add(10.5);
        c.add(20.5);
        c.add(30.5);

        System.out.println("DoubleAdder: " + c.sum());
        System.out.println("Sum then reset: " + c.sumThenReset());

        c.add(5.5);
        c.reset();
        System.out.println("After reset: " + c.sum());


        DoubleAccumulator d = new DoubleAccumulator((x,y) -> x*y, 1);

        d.accumulate(2.0);
        d.accumulate(3.0);
        d.accumulate(4.0);

        System.out.println("DoubleAccumulator: " + d.get());
        System.out.println("Then reset: " + d.getThenReset());

        d.accumulate(5.0);
        d.reset();
        System.out.println("After reset: " + d.get());
    }
}

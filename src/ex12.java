//to implement repeatable annoatation
import java.lang.annotation.*;
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(discounts.class)
@interface discount {
    int value();
}

@Retention(RetentionPolicy.RUNTIME)
@interface discounts {
    discount[] value();
}

@discount(10)
@discount(5)
class product {
    double price = 1000;
}
public class ex12 {
    void main()
    {
                product p = new product();

                discount[] d = product.class.getAnnotationsByType(discount.class);

                double price = p.price;

                for (discount x : d) {
                    price = price - (price * x.value() / 100);
                }
                System.out.println("original Price: " + p.price);
                System.out.println("final Price: " + price);
            }
        }

//implenent unsigned
class ex16 {
    void main() {

        int a = Integer.parseUnsignedInt("4000000000");
        int b = Integer.parseUnsignedInt("100");

        if (Integer.compareUnsigned(a, b) > 0) {
            System.out.println("A is greater");
        }

        System.out.println("Quotient: " + Integer.divideUnsigned(a, b));

        System.out.println("Remainder: " + Integer.remainderUnsigned(a, b));

        long value = Integer.toUnsignedLong(a);
        System.out.println("Unsigned value: " + value);
    }
}

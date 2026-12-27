public class TestRecord {
    public static void main(String[] args) {
        Vector a = new Vector(new double[]{1.0, 2.0, 3.0});
        Vector b = new Vector(new double[]{4.0, 5.0, 6.0});

        System.out.println("a + b = " + a.add(b));
        System.out.println("a * b = " + a.multiply(b));
        System.out.println("||a|| = " + a.norm());
        System.out.println("sqrt(a) = " + a.sqrt());

        Record r = new Record(a, 10.0);
        System.out.println(r);
    }
}

package SimpliLearnCourseJava;

public class ImplicitDataTypeConversion {
    public static void main(String[] args) {

        //Implicit DataTypeConversion
        int a = 100;
        System.out.println("int type: " + a);
        long b = a;
        System.out.println("long type: " + b);
        float c = b;
        System.out.println("float type: " + c);


        //Explicit DataTypeConversion

        double d=50.50;
        System.out.println("Double representation: " + d);

        float f = (float) d;
        System.out.println("Float representation: " + f);

        long l = (long) f;
        System.out.println("Long representation: " + l);

        int e = (int) l;
        System.out.println("Integer representation: " + e);
    }
}

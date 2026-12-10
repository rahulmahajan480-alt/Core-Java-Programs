package typecasting;

public class Typecasting {
    static void main(String[] args) {

        // implicit typecasting
        byte a = 120;
        int x = a;
        System.out.println("implicit casting is (byte to int): " + x);

        // Explicit Type casting
        int  z = 150;
        byte y = (byte)z;
        System.out.println("explicit casting is (int to byte): " + y);

        byte b = (byte)(short)(int)(long)(float)z;
        System.out.println("explicit casting is (int to byte): " + b);

        float f = 123456.252525f;
        System.out.println("output is : "+f);

    }
}

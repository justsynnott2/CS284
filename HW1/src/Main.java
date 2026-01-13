import java.sql.SQLOutput;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // [0, 0, 0, 0, 0]
        BinaryNumber a = new BinaryNumber(5);
        System.out.println("Array a: " + a.toString());
        System.out.println("Length of a: " + a.getLength());
        System.out.println("Inner Array of a: " + a.getInnerArray());
        System.out.println("Index 15 of a: " + a.getDigit(15));
        System.out.println("a toDecimal: " + a.toDecimal());
        a.bitShift(-1, 2);
        System.out.println("Array a bitshifted: " + a.toString());
        System.out.println("Array a new length: " + a.getLength());

        System.out.println();

        // [1, 0, 1, 1]
        BinaryNumber b = new BinaryNumber("1011");
        System.out.println("Array b: " + b.toString());
        System.out.println("Length of b: " + b.getLength());
        System.out.println("Inner Array of b: " + b.getInnerArray());
        System.out.println("Index 2 of b: " + b.getDigit(2));
        System.out.println("b toDecimal: " + b.toDecimal());
        b.bitShift(1, 2);
        System.out.println("Array b bitshifted: " + b.toString());
        System.out.println("Array b new length: " + b.getLength());

        System.out.println();

        BinaryNumber c = new BinaryNumber("1100");
        BinaryNumber d = new BinaryNumber("1010");

        int[] cdor = BinaryNumber.bwor(c, d);
        System.out.println("bwor of c and d: " + Arrays.toString(cdor));

        int[] cand = BinaryNumber.bwand(c, d);
        System.out.println("bwand of c and d: " + Arrays.toString(cand));

        System.out.println();


        BinaryNumber add1 = new BinaryNumber("110");
        BinaryNumber add2 = new BinaryNumber("10110");
        System.out.println("  " + Arrays.toString(add1.getInnerArray()));
        System.out.println("+ " + Arrays.toString(add2.getInnerArray()));;
        add1.add(add2);
        System.out.println("  " + add1.toString());


    }
}
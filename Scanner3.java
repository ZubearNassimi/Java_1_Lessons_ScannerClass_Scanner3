package Lessons.ScannerClass;

import java.util.*;

public class Scanner3
{
    public static void main(String[]args)
    {
        Scanner keysIn=new Scanner(System.in);
        System.out.println("please enter two boolean values");
        boolean i1 = keysIn.nextBoolean();
        boolean i2 = keysIn.nextBoolean();
        System.out.println("i1= " + i1);
        System.out.println("i2= " + i2);
        System.out.println("i1 == i2 = "+(i1==i2));


    }
}

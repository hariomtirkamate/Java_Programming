/*

    cmd :-      -------------------java filename.java-------------------
    
-   Java data types are divided into Primitive and Non-Primitive. 

-   Primitive Data-Types Includes:
                                byte, short, int, long, float, double, char, and boolean.

    Non-Primitive Data-Types Include :
                                    String, Array, Class, and Object.
*/

class Datatype 
{
    public static void main(String[] args) {

        // Primitive Data Types
        byte b = 10;
        short sNo = 100;
        int iNo = 1000;
        long lNo = 10000L;
        float fNo = 3.14f;
        double dNo = 99.99;
        char ch = 'A';
        boolean flag = true;

        // Non-Primitive Data Types
        String str = "Hello Java";
        int[] arr = {10, 20, 30};

        // Display values
        System.out.println("byte: " + b);
        System.out.println("short: " + sNo);
        System.out.println("int: " + iNo);
        System.out.println("long: " + lNo);
        System.out.println("float: " + fNo);
        System.out.println("double: " + dNo);
        System.out.println("char: " + ch);
        System.out.println("boolean: " + flag);

        System.out.println("String: " + str);
        System.out.print("Array: ");
        for (int x : arr) 
        {
            System.out.print(x + " ");
        }
    }
}
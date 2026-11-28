/////////////////////////////////////////////////////////////////////////////////////////////////////
///     I/P : 1234
///     O/P : 1   2   3   4
/// 
///     By Using Recursion Approach
/////////////////////////////////////////////////////////////////////////////////////////////////////

import java.util.Scanner;

class Digit
{
    public void DisplayDigitRecursion(int iNo)
    {
        if(iNo == 0)
        {
            System.out.println("ERROR : Number should be greater than 0");
        }

        DisplayDigitRecursion(iNo / 10);
        System.out.println(iNo % 10);
    }
}
class Code19
{
    public static void main(String A[])
    {
        int iValue = 0;

        Scanner sobj = new Scanner(System.in);
        System.out.println("Enter number : ");
        iValue = sobj.nextInt();

        Digit dobj = new Digit();
        dobj.DisplayDigitRecursion(iValue);
        

        sobj = null;
        dobj = null;

        System.gc();
    }
}

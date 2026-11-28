/////////////////////////////////////////////////////////////////////////////////////////////////////
///     I/P : 1234
///     O/P : 1   2   3   4
/// 
///     Reverse the number to display desired output
/////////////////////////////////////////////////////////////////////////////////////////////////////

import java.util.Scanner;

class Digit
{
    public void DisplayDigit(int iNo)
    {
        int Rev = 0;
        while (iNo > 0) 
        {
            Rev = (Rev * 10) + (iNo % 10);
            iNo = iNo / 10;   
        }

        while (Rev != 0)
        {
            System.out.println(Rev % 10);
            Rev = Rev / 10;    
        }
    }
}
class Code18
{
    public static void main(String A[])
    {
        int iValue = 0;

        Scanner sobj = new Scanner(System.in);
        System.out.println("Enter number : ");
        iValue = sobj.nextInt();

        Digit dobj = new Digit();
        dobj.DisplayDigit(iValue);

        sobj = null;
        dobj = null;

        System.gc();
    }
}

/////////////////////////////////////////////////////////////////////////////////////////////////////
///     I/P : 1234
///     O/P : 1   2   3   4
/////////////////////////////////////////////////////////////////////////////////////////////////////
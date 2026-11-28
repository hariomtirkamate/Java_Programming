import java.util.Scanner;

class Digit
{
    public void DisplayDigit(int iNo)
    {
        int iDigit = 0;

        while(iNo != 0)
        {
            iDigit = iNo % 10;
            System.out.println(iDigit);
            iNo = iNo / 10;
        }
    }
}
class Code16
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
///  I/P : 1234
/// 
///  O/p : 4   3   2   1
/// 
/// /////////////////////////////////////////////////////////////////////////////////////////////////

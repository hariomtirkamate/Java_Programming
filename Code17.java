/////////////////////////////////////////////////////////////////////////////////////////////////////
///     I/P : 1234
///     O/P : 1   2   3   4
/// 
///     By Converting Integer Into String
/////////////////////////////////////////////////////////////////////////////////////////////////////

import java.util.Scanner;

class Digit
{
    public void DisplayDigit(int iNo)
    {
        // Integet -> String Conversion
        String str = Integer.toString(iNo);

        for(int i = 0; i < str.length(); i++)
        {
            System.out.println(str.charAt(i));
        }
    }
}
class Code17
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
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Checks whether a number is a perfect number.
 * A perfect number equals the sum of its proper divisors (excluding itself).
 * Example: 6 = 1 + 2 + 3, 28 = 1 + 2 + 4 + 7 + 14
**/

class Number
{
    public boolean checkPerfect(int iNo)
    {
        // Perfect numbers are positive, and 1 has no proper divisors that sum to 1
        if (iNo <= 1)
        {
            return false;
        }

        long iSum = 1;

        for(int i = 2; i <= (iNo / 2); i++)
        {
            if(iNo % i == 0)
            {
                iSum = iSum + i;
            }
        }

        if(iSum == iNo)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}
class Code13
{
    public static void main(String A[]) throws IOException
    {
        int iValue = 0;
        boolean bRet = false;

        BufferedReader Bobj = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter Number :");
        iValue = Integer.parseInt(Bobj.readLine());

        Number nobj = new Number();
        bRet = nobj.checkPerfect(iValue);

        if(bRet == true)
        {
            System.out.println(iValue+ " is perfect number");
        }
        else
        {
            System.out.println(iValue+ " is not perfect number");
        }

        nobj = null;
        Bobj = null;

        System.gc();
    }
}
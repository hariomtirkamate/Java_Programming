import java.util.*;

class Numbers
{
    public void DisplayFactors(int iNo)
    {
        int i = 0;

        for(i = 1; i <= (iNo / 2); i++)
        {
            if(iNo % i == 0)
            {
                System.out.println(i);
            }
        }
    }
}
class Code11
{
    public static void main(String A[])
    {
        int iValue = 0;

        Scanner sobj = new Scanner(System.in);
        System.out.println("Enter Number :");
        iValue = sobj.nextInt();

        System.out.println("--------------------------------------------------------------");

        Numbers nobj = new Numbers();
        nobj.DisplayFactors(iValue);

        System.out.println("--------------------------------------------------------------");

        sobj.close();
        nobj = null;

        System.gc();
    }
}
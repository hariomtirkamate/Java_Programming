import java.util.*;

class Numbers
{
    public boolean DisplayPerfect(int iNo)
    {
        int i = 0;
        int iSum = 0;

        for(i = 1; i <= (iNo / 2); i++)
        {
            if(iNo % i == 0)
            {
                iSum = iSum + i;
            }
        }

        if(iSum == iNo)
        {
            return  true;
        }
        else
        {
            return false;
        }
    }
}
class Code12
{
    public static void main(String A[])
    {
        int iValue = 0;
        boolean bRet = false;

        Scanner sobj = new Scanner(System.in);
        System.out.println("Enter Number :");
        iValue = sobj.nextInt();

        System.out.println("--------------------------------------------------------------");

        Numbers nobj = new Numbers();
        bRet = nobj.DisplayPerfect(iValue);

        if(bRet == true)
        {
            System.out.println(iValue+ " is a perfect number");
        }
        else
        {
            System.out.println(iValue+ " is not an perfect number");
        }
        
        System.out.println("--------------------------------------------------------------");

        sobj.close();
        nobj = null;

        System.gc();
    }
}
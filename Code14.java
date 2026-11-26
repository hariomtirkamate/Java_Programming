import java.util.Scanner;

class Number
{
    public long CalaculateFactorial(int iNo)
    {
        int i = 0;
        long iFact = 1;

        if(iNo < 0)
        {
            iNo = -iNo;
        }

        for(i = 1; i <= iNo; i++)
        {
            iFact = iFact * i;
        }

        return iFact;
    }
}   // End of Class Number

class Code14
{
    public static void main(String A[])
    {
        int iValue = 0; 
        long iRet = 0;

        Scanner Sobj = new Scanner(System.in);
        System.out.println("Enter Number :");
        iValue = Sobj.nextInt();

        Number Nobj = new Number();
        iRet = Nobj.CalaculateFactorial(iValue);

        System.out.println("Factorial is : " +iRet);

        Sobj = null;
        Nobj = null;

        System.gc();
    }
}
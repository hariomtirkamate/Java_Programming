import java.util.*;

class Code15
{
    public static void main(String A[])
    {
        int iValue = 0;
        int i = 0, iFact = 1;

        Scanner Sobj = new Scanner(System.in);
        System.out.println("Enter number : ");
        iValue = Sobj.nextInt();

        for(i = 1; i <= iValue; i++)
        {    
            iFact = iFact * i;
        }

        System.out.println("Factorial is : " +iFact);

        Sobj.close();
    }
}
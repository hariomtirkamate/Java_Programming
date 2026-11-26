import java.io.*;

class Code10
{
    public static void main(String A[])
    {
        int iNo = 0;
        int i = 0;

        BufferedReader bobj = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter Number : ");

        try
        {
            iNo = Integer.parseInt(bobj.readLine());
        }
        catch(IOException iobj)
        {

        }

        System.out.println("--------------------------------------------------------------");

        for(i = 1; i <= (iNo / 2); i++)
        {
            if(iNo % i == 0)
            {
                System.out.println(i);
            }
        }

        System.out.println("--------------------------------------------------------------");
        
    }
}

import java.io.*;

class Code9
{
    public static void main(String A[]) throws IOException
    {
        int iNo = 0;
        int i = 0;

        BufferedReader bobj = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter Number : ");
        iNo = Integer.parseInt(bobj.readLine());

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

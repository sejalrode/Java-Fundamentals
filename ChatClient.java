import java.io.*;
import java.net.*;

class ChatClient
{
    public static void main(String A[]) throws Exception
    {
        System.out.println("Client is ready to connect with server");
        
        Socket sobj = new Socket("localhost",5100);
        System.out.println("Marvellous Client is successfully connected with server");
    
    
        PrintStream pobj = new PrintStream(sobj.getOutputStream());

        BufferedReader bobj1 = new BufferedReader(new InputStreamReader(sobj.getInputStream()));

        BufferedReader bobj2 = new BufferedReader(new InputStreamReader(System.in));

        String str = bobj1.readLine();
        System.out.println("Message from Server : " +str);

        pobj.println("Hii message from Client");
    }
}
import java.util.Scanner;

class AgeInvalid extends Exception  //As exception is main class
{
    public AgeInvalid(String str)
    {
        super(str);  //super refers to immediate parent class (i.e. Exception class)
    }
}

class ExceptionDemo4
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter your age : ");
        int age = sobj.nextInt();
        try
        {
            if(age < 18)
            {
                AgeInvalid aobj = new AgeInvalid("MARVELLOUS CLASS");
                throw aobj;
            }
        }
        catch(AgeInvalid obj)
        {
            System.out.println("Inside catch " +obj);
        }
    }
}
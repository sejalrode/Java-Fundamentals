import java.io.*;

interface Circle  //We can't create object of abstract class
{
    float PI = 3.14f;

    float CalculateArea(float Radius);
    float CalculateCircumference(float Radius);
    
}
class Marvellous implements Circle
{
    public float CalculateArea(float Radius)
    {
        float Area = 0.0f;
        Area = PI * Radius * Radius;
        return Area;
    }
    /*public float CalculateCircumference(float Radius)
    {
        return 0.0f;
    }*/
    public float CalculateCircumference(float Radius)
    {
        float Circumference = 0.0f;
        Circumference = 2 * PI * Radius;
        return Circumference;
    }
}

class InterfaceDemo1
{
    public static void main(String A[]) throws Exception
    {
        System.out.println("Value of PI : "+Circle.PI); //public,static
        //Circle.PI = 7.10f;   //ERROR due to final

        BufferedReader bobj = new BufferedReader(new InputStreamReader(System.in));

        Marvellous mobj = new Marvellous();

        System.out.println("Enter Radius : ");
        float Rad = Float.parseFloat(bobj.readLine());  //read() for character

        System.out.println("Area is : "+mobj.CalculateArea(Rad));
        System.out.println("Circumference is : "+mobj.CalculateCircumference(Rad));
    }
}
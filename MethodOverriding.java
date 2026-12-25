class Base
{
    public void Fun()
    {       System.out.println("Base fun");         }
    public void Gun()
    {       System.out.println("Base gun");         }
    public void Sun()
    {       System.out.println("Base sun");         }
}

class Derived extends Base
{
    public void Fun()
    {       System.out.println("Derived fun");         }
    public void Run()
    {       System.out.println("Derived run");         }
}

class MethodOverriding
{
    public static void main(String A[])
    {
        //Base bobj1 = new Base();           //No Casting
        //Derived dobj1 = new Derived();     //No Casting
        //Derived dobj2 = new Base();         //Down Cating NOT ALLOWED Error
        
        Base bobj2 = new Derived();         //Up Cating  for Overriding(bobj2 is reference of base which refers to derived)
        
        bobj2.Fun();    //Derived Fun(Overriding)
        bobj2.Gun();    //Base Gun
        bobj2.Sun();    //Base Sun
        //bobj2.Run();    //Error
    }
}
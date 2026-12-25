class Base
{
    public int A,B;
    public Base()
    {
        System.out.println("Inside base constructor");
    }
    public void Fun()
    {
        System.out.println("Inside Fun of base");
    }
}

class Derived extends Base   //class Derived : public Base
{
    public int X,Y;
    public Derived()
    {
        System.out.println("Inside derived constructor");
    }
    public void Gun()
    {
        System.out.println("Inside Gun of derived");
    }
}

class SingleLevel
{
    public static void main(String A[])
    {
        System.out.println("Inside main");

        Derived dobj = new Derived();  //dobj is reference
        dobj.Fun();
        dobj.Gun();
    }
}

/*
Inside main
Inside base constructor
Inside derived constructor
Inside Fun of base
Inside Gun of derived
*/
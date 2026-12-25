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
class DerivedX extends Derived
{
    public int L,M;
    public DerivedX()
    {
        System.out.println("Inside derivedX constructor");
    }
    public void Sun()
    {
        System.out.println("Inside Sun of derivedX");
    }
}

class MultiLevel
{
    public static void main(String A[])
    {
        System.out.println("Inside main");

        DerivedX dobj = new DerivedX();  //dobj is reference
        dobj.Fun();
        dobj.Gun();
        dobj.Sun();
    }
}

/*
Inside main
Inside base constructor
Inside derived constructor
Inside derivedX constructor
Inside Fun of base
Inside Gun of derived
Inside Sun of derivedX
*/
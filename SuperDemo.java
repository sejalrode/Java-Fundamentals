class Base
{
    public int x,y;
    public Base(int a, int b)
    {
        this.x = a;
        this.y = b;
        System.out.println("Inside base constructor");
    }
    public void fun()
    {
        System.out.println("Inside Base fun");
    }
}
class Derived extends Base
{
    public int x,y;
    public Derived()
    {
        super(11,21);   //Use 1(should be define at first line)
        this.x = 51;
        this.y = 101;
        System.out.println("Inside derived constructor");
    }
    public void fun()
    {
        super.fun();    //Use 2
        System.out.println("Inside Derived fun");
        System.out.println("Value of x is : "+x);
        System.out.println("Value of x using super is : "+super.x); //Use 3
    }
}

class SuperDemo
{
    public static void main(String A[])
    {
        Derived dobj = new Derived();
        dobj.fun();

    }
}
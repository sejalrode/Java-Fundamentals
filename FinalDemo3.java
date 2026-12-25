class Demo 
{
    public void fun()
    {  System.out.println("Inside Demo fun");  }  

    public final void gun()
    {  System.out.println("Inside Demo gun");  }  
}

class Hello extends Demo
{
    public void fun()  //Overriding ALLOWED
    {  System.out.println("Inside Hello fun");  }
    
    /*public void gun()  //NOT ALLOWED
    {  System.out.println("Inside Hello gun");  }*/  
}

class FinalDemo3
{
    public static void main(String A[])
    {
        Hello hobj = new Hello();
        hobj.fun();  //Hello fun
        hobj.gun();  //Demo gun
    }
}

//final method cannot be override but it inherits in derived classes 
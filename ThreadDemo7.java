class Demo extends Thread
{
    public void run() 
    {
        int i = 0;
        try
        {
            for(i =1; i < 10; i++)
            {
                System.out.println("Inside thread : "+Thread.currentThread().getName()+" : "+i);
                Thread.sleep(1000);
            }
        }
        catch(Exception obj)
        {
        }
    }
}

class ThreadDemo7
{
    public static void main(String A[]) throws Exception
    {
        System.out.println("Inside main thread");
        Demo obj1 = new Demo();
        Demo obj2 = new Demo();

        obj1.setName("First");
        obj2.setName("Second");

        obj1.start();//parallel execution of both threads
        obj2.start();

        obj1.join(); 
        obj2.join();

        System.out.println("End of main thread");
    }
}

/*sleep() method throws Exception so we need to handle it inside try catch block
as we can't write throws keyword after run() it's prototype is fixed sos it will generate error*/ 

/*
Inside main thread
Inside thread : First : 1
Inside thread : Second : 1
Inside thread : First : 2
Inside thread : Second : 2
Inside thread : First : 3
Inside thread : Second : 3
Inside thread : First : 4
Inside thread : Second : 4
Inside thread : First : 5
Inside thread : Second : 5
Inside thread : First : 6
Inside thread : Second : 6
Inside thread : Second : 7
Inside thread : First : 7
Inside thread : First : 8
Inside thread : Second : 8
Inside thread : First : 9
Inside thread : Second : 9
End of main thread
*/
class Demo extends Thread
{
    public void run()
    {
        int i = 0;
        for(i =1; i < 10; i++)
        {
            System.out.println("Inside thread : "+Thread.currentThread().getName()+" : "+i);
        }
    }
}

class ThreadDemo6
{
    public static void main(String A[]) throws Exception
    {
        System.out.println("Inside main thread");
        Demo obj1 = new Demo();
        Demo obj2 = new Demo();

        obj1.setName("First");
        obj2.setName("Second");

        obj1.start();
        obj2.start();

        obj1.join(); /*main thread will wait(it is in waiting state)until obj1 and obj2 completes*/
        obj2.join();

        System.out.println("End of main thread");
    }
}

//join() method throws Exception

/*
Inside main thread
Inside thread : First : 1
Inside thread : First : 2
Inside thread : Second : 1
Inside thread : Second : 2
Inside thread : Second : 3
Inside thread : Second : 4
Inside thread : Second : 5
Inside thread : Second : 6
Inside thread : Second : 7
Inside thread : Second : 8
Inside thread : Second : 9
Inside thread : First : 3
Inside thread : First : 4
Inside thread : First : 5
Inside thread : First : 6
Inside thread : First : 7
Inside thread : First : 8
Inside thread : First : 9
End of main thread
*/

import Marvellous.PPA;
import Marvellous.LB;
import Marvellous.Infosystems.Python;

class PackageDemo
{
    public static void main(String A[])
    {
        System.out.println("Inside main of PackageDemo");

        PPA pobj = new PPA();
        LB lobj = new LB();
        Python yobj = new Python();

        pobj.DisplayPPA();
        lobj.DisplayLB();
        yobj.DisplayPython();
    }
}

/*
Inside main of PackageDemo
PPA batch is designed to clear all prograaming concepts
LB batch is designed to build the thinking process
*/

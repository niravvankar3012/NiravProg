package If_Else;

public class Prog16 {
    public static void main(String[]args) {

        int x=100,y=200,z=200 ;


        if(x>y && x>z)
        {
            System.out.println("x is big");
        }
        else if (y>z && y>x)
        {
            System.out.println("y is big");
        }
        else if (z>x && z>y)
        {
            System.out.println("z is big");
        }
        else if (y>x && y==z)
        {
            System.out.println("y and z is big");
        }
        else if (x>z && x==y)
        {
            System.out.println("x and y is big");
        }
        else if (z >y && x==z)
        {
            System.out.println("x and z is big");
        }
        else
        {
            System.out.println("x ,y,z is same");
        }

    }
}

package If_Else;

public class Prog15 {
    public static void main(String[]args) {

        int a=200,b=200,c=200 ;


    if(a>b && a>c)
        {
            System.out.println("a is big");
        }
    else if (b>c && b>a)
          {
            System.out.println("b is big");
          }
    else if (c>a && c>b)
        {
            System.out.println("c is big");
        }
    else if (b>a && b==c)
        {
            System.out.println("b and c is big");
        }
    else if (a>c && a==b)
         {
             System.out.println("a and b is big");
         }
    else if (c >b && a==c)
        {
            System.out.println("a and c is big");
        }
    else
    {
        System.out.println("a ,b,c is same");
    }

    }
    }

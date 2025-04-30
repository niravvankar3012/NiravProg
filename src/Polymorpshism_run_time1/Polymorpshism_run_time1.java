package Polymorpshism_run_time1;

import java.util.Scanner;

public class  Polymorpshism_run_time1 {
    public static void main(String[] args) {
        Bank bank;
        Object system;
        Scanner sc = new Scanner(System.in);
        int choice= sc.nextInt();
        if(choice==1){
            bank = new  Bank();
            BOB b = new BOB();
            b.fixedInterestRate();
            b.printInterestRate();

            bank.fixedInterestRate();
            bank.printInterestRate();
        }

    }
}
class Bank{
        public void printInterestRate(){
            System.out.println("5%");
        }
        public void fixedInterestRate(){
            System.out.println("6%");
        }

}
//class SBI extends Bank{
//
//}

class BOB extends Bank{
    public void fixedInterestRate(){
        System.out.println(40);
    }

    public void print(){
        System.out.println(5);
    }

}
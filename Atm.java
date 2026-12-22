import java.util.Scanner;



public class Atm{
         public static int balance=10000 ;
         public static int pin=1234;
         
          public static void main(String[] args)
          {
   
    
     
    Scanner sc=new Scanner(System.in);
    int ATMpin;
    System.out.println("enter pin");
    ATMpin=sc.nextInt();
    Atm d=new Atm ();
    int choice;
    if(pin==ATMpin){

    do{
    System.out.println("\n=====ATM MENU=====");
    System.out.println("1.Check balance");
    System.out.println("2.Deposit");
    System.out.println("3.withdraw");
    System.out.println("4.Exit");
    System.out.println("enter your choic");
    choice=sc.nextInt();
   
    
    
    
    
     
          switch(choice){
            case 1:
                d.checkbalance();
                break;
            case 2:
                d.deposit(sc);
                break;
            case 3:
                d.withdraw(sc);
                break;
            case 4:
                System.out.println("THANKYOU");
                break;
            default:
                System.out.println("invalid option");
          }
    }while(choice!=4);
    }
    else{
        System.out.println("invalid pin");
    }
   
    sc.close();
          
    

  

          }
        int  checkbalance()
        {
        System.out.println("your balance is"+balance);
        return balance;
        }
        int deposit(Scanner sc)
        {   
            
            System.out.println("enter deposit amount:");
            int depositamount=sc.nextInt();
            if(depositamount<=0){
                System.out.println("enter valid amount");
            }
            else{
            balance=balance+depositamount;
            System.out.println("amount deposited successfully");
            System.out.println("total amount after deposit is:" +balance);
            }
            return balance;
           
            
        }
        int withdraw(Scanner sc){
            System.out.println("enter withdrawl amount:");
            int withdraw=sc.nextInt();
            if( withdraw<=0){
                System.out.println("unsufficient amount");
            }
            else if(withdraw > balance){
                System.out.println("unsufficient amount");

            }
            else
                {
                    balance=balance-withdraw;
                    System.out.println("amount withdrawn successfully");
                    System.out.println("amount after withdraw is "+balance);
                    return balance;
                }
                return 0;
                
        }
}
          


 
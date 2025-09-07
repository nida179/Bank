import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        BankAccount acc1 = new BankAccount("Smith" , 1001 , 10000.02);
        int choice;
        do{
            System.out.println("\n.....Bank Menu....");
            System.out.println("1.DEPOSIT");
            System.out.println("2.WITHDRAW");
            System.out.println("3.CHECK BALANCE");
            System.out.println("4.ACCOUNT INFO");
            System.out.println("0.EXIT");
            System.out.println();
            System.out.print("ENTER YOUR CHOICE: ");
            choice = scanner.nextInt();

            switch(choice){
                case 1:
                    System.out.print("ENTER THE AMOUNT TO DEPOSIT");
                    double depositAmount = scanner.nextDouble();
                    break;
                case 2:
                    System.out.print("ENTER AMOUNT TO WITHDRAW");
                    double withdrawAmount = scanner.nextDouble();
                    boolean success = acc1.withdraw(withdrawAmount);
                    if(!success){
                        System.out.println("Insufficient balance");
                    }
                    break;
                case 3:
                    System.out.println("CURRENT BALANCE(RS): "+acc1.getBalance());
                    break;
                case 4:
                    acc1.displayInfo();
                    break;
                case 0:
                    System.out.println("EXITING!! THANK YOU");
                    break;
                default:
                    System.out.println("INVALID CHOICE");
            }
        } while(choice != 0);

        scanner.close();
    }
}
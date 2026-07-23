import java.util.Scanner;


public class ATM {
public static void main (String[]args){
Scanner input = new Scanner(System.in);

System.out.println(" Welcome to Omarian's ATM");
System.out.println(" Please enter your Pin");

int pin = Integer.parseInt(input.nextLine());

if ( pin == 1234){
System.out.println("Please Begin");
System.out.println("Please choose from the following");
System.out.println(" 0 - View Balance");
System.out.println(" 1 - Widthdraw");
System.out.println(" 2 - Deposit");

} else{
System.out.println(" Incorrect try again");
}


int choice = Integer.parseInt(input.nextLine());

switch (choice) {
case 0 :
System.out.println("100");
break;
case 1:
System.out.println("How much to widthdraw?");
int widthdraw = Integer.parseInt(input.nextLine());
System.out.println( 100 - widthdraw);
break;

case 2:
System.out.println("How much to deposit?");
int deposit = Integer.parseInt(input.nextLine());
System.out.println( 100 + deposit);
break;

default : 
System.out.println("Incorrect");
}

   }
   
}
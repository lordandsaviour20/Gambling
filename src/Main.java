import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int balance = 100;
        int bet;
        String[] row;
        int payout;
        String playAgain;

        System.out.println("Welcome to Java Slots");
        System.out.println("Symbols: 💎 🔔 🍋 🍉 🍒 ");

        while(balance > 0){

            System.out.println("Current Balance: $"+balance);
            System.out.print("Place your bet amount: $");
            bet = scanner.nextInt();
            scanner.nextLine();

            if (bet > balance) {
                System.out.println("Insufficient Funds!");
                continue;
                }
                else if(bet<=0){
                    System.out.println("Bet must be > 0!");
                    continue;
                }
                else {
                balance -= bet;
                }


                System.out.println("Spinning...");
                row = spinRow();
                printRow(row);
                payout = getPayout(row, bet);

                if(payout > 0){
                    System.out.println("You won $"+ payout);
                    balance += payout;
                }
                else{
                    System.out.println("Sorry you lost this round!");
                }


            System.out.print("Do you want to play again? (Y/N): ");
            playAgain = scanner.nextLine().toUpperCase();

            if(!playAgain.equals("Y")){
                break;

            }
        }
        System.out.println("You exited the Java Slots. Thank You For Playing! ");
        System.out.print("Your Final Balance is: "+balance +"$");
        scanner.close();
        }
    static String[] spinRow(){

        String[] symbols = {"💎", "🔔", "🍋", "🍉", "🍒"};
        String[] row = new String[3];
        Random random = new Random();

        for(int i=0; i <3; i++){
            row[i]=symbols[random.nextInt(symbols.length)];
    }
        return row;
}
    static void printRow(String[] row){
        System.out.println(" "+String.join(" | ",row));
}
    static int getPayout(String[] row, int bet) {

        if (row[0].equals(row[1]) && row[1].equals(row[2])) {
            return switch (row[0]) {
                case "💎" -> bet * 100;
                case "🔔" -> bet * 50;
                case "🍋" -> bet * 25;
                case "🍉" -> bet * 15;
                case "🍒" -> bet * 10;
                default -> 0;
            };
        } else if (row[0].equals(row[1])) {
            return switch (row[0]) {
                case "💎" -> bet * 50;
                case "🔔" -> bet * 25;
                case "🍋" -> bet * 12;
                case "🍉" -> bet * 7;
                case "🍒" -> bet * 5;
                default -> 0;
            };
        } else if (row[1].equals(row[2])) {
            return switch (row[1]) {
                case "💎" -> bet * 25;
                case "🔔" -> bet * 12;
                case "🍋" -> bet * 6;
                case "🍉" -> bet * 3;
                case "🍒" -> bet * 2;
                default -> 0;
            };
        }
        return 0;
        }
    }
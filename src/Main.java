import java .util.Scanner;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        Random rand =new Random();
        int num_of_dice ;
        int total=0;
        System.out.println(" Enter then number of dice to roll :");
        num_of_dice=scan.nextInt();
        if (num_of_dice>0){
            for(int i=0;i<num_of_dice;i++){
                int roll= rand.nextInt(1,7);

                System.out.println("you rollrd :"+" "+roll);
                printdie(roll);
                total=total+roll;
            }
            System.out.println("you rolled Total :"+total);


        }
        else{
            System.out.println("number of dice must ben greater than 0");

        }

scan.close();
    }
    public static void printdie(int roll){
        String dice1= """
                 -------
                |       |
                |   ●   |
                |       |
                |       |
                 -------
               """;
        String dice2= """
                 -------
                | ●     |
                |       |
                |       |
                |      ●|
                 -------
               """;
        String dice3 = """
                 -------
                | ●     |
                |    ●  |
                |       |
                |  ●    |
                 -------
               """;
        String dice4 = """
                 -------
                | ●    ●|
                |       |
                |       |
                | ●    ●|
                 -------
               """;
        String dice5 = """
                 -------
                | ●    ●|
                |    ●  |
                | ●    ●|
                |       |
                 -------
               """;
        String dice6 = """
                 -------
                | ●    ●|
                | ●    ●|
                | ●    ●|
                |       |
                 -------
               """;

switch (roll){
    case 1 :
        System.out.println(dice1);
        break;
    case 2 :
        System.out.println(dice2);
        break;
        case 3 :
        System.out.println(dice3);
        break;
        case 4 :
        System.out.println(dice4);
        break;
        case 5 :
        System.out.println(dice5);
        break;
        case 6 :
        System.out.println(dice6);
        break;
        default :
            System.out.println("invalid number");
}

    }
}
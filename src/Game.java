import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);

        System.out.println("enter your name:");
        String playerName= scanner.nextLine();

        System.out.println("enter your pet's name:");
        String PetName= scanner.nextLine();

        Pet myPet =new Pet(PetName);
        Player player=new Player(playerName,myPet);

        while(true){
            System.out.println("\nWhat do you want to do?");
            System.out.println("1.Feed the pet");
            System.out.println("2.play with the pet");
            System.out.println("3.let the pet sleep");
            System.out.println("4.check pet status");
            System.out.println("5.Exit");

            int choice=scanner.nextInt();
            scanner.nextLine();

            switch(choice){
                case 1 :
                    player.feedPet();
                    break;
                case 2 :
                    player.playWithPet();
                    break;
                case 3 :
                    player.sleepWithPet();
                    break;
                case 4 :
                    player.checkPetStatus();
                    break;
                case 5 :
                    System.out.println("thanks for playing :)");
                    scanner.close();
                    return;
                default:
                    System.out.println("invalid option try again");
            }
        }

    }

}

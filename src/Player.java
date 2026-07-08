public class Player {
    private String name;
    private Pet pet;

    public Player(String name, Pet pet){
        this.name=name;
        this.pet=pet;

    }
    public void feedPet(){
    pet.feed();
        System.out.println(name + " fed " + pet.getName() + ".");
    }
    public void playWithPet(){
        pet.play();
        System.out.println(name + " played with " + pet.getName() + ".");
    }
    public void sleepWithPet(){
        pet.sleep();
        System.out.println(name + " let " + pet.getName() + " sleep.");
    }
    public void checkPetStatus(){
        pet.printStatus();
    }
}

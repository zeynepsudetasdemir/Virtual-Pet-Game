public class Pet {
    private String name;
    private int age;
    private int happiness;
    private int hunger;
    private int agePoints;

    public Pet(String name ) {
        this.name = name;
        this.age = 0;
        this.happiness = 50;
        this.hunger = 50;
        this.agePoints=0;
    }


    public String getName(){
        return name;
    }

    public void feed(){
        hunger-=10;
        happiness+=5;
        hunger=Math.max(0,hunger);
        happiness=Math.min(100,happiness);
        agePoints+=3;
        checkAndIncreaseAge();
    }
    public void play(){
        happiness+=10;
        hunger+=5;
        happiness=Math.min(100,happiness);
        hunger=Math.min(100,hunger);
        agePoints+=3;
        checkAndIncreaseAge();
    }
    public void sleep(){
        hunger+=10;
        happiness+=5;
        happiness=Math.min(100,happiness);
        hunger=Math.min(100,hunger);
        agePoints+=4;
        checkAndIncreaseAge();
    }

    public void increaseAge(){
        age++;
        System.out.println(name + " has aged! Current age: " + age);
    }
    private void checkAndIncreaseAge(){
        while(agePoints >= 10){
            increaseAge();
            agePoints -= 10;
        }

        }

    public void printStatus(){
        System.out.println("Pet Name : " + name);
        System.out.println("Age      : " + age);
        System.out.println("Happiness: " + happiness);
        System.out.println("Hunger   : " + hunger);
    }
}

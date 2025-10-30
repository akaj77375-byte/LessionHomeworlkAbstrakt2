import java.util.Arrays;

public class Farm {
    private int address;
    private Animal[] cows;
    private Animal[] sheep;
    private Animal[] horse;
    private String ownerName;



    public Farm(int address, Animal[] cows, Animal[] sheep, Animal[] horse, String ownerName) {
        this.address = address;
        this.cows = cows;
        this.sheep = sheep;
        this.horse = horse;
        this.ownerName = ownerName;
    }

    public int getAddress() {
        return address;
    }

    public void setAddress(int address) {
        this.address = address;
    }

    public Animal[] getCows() {
        return cows;
    }

    public void setCows(Animal[] cows) {
        this.cows = cows;
    }

    public Animal[] getSheep() {
        return sheep;
    }

    public void setSheep(Animal[] sheep) {
        this.sheep = sheep;
    }

    public Animal[] getHorse() {
        return horse;
    }

    public void setHorse(Animal[] horse) {
        this.horse = horse;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }


    public void getInfo() {
        System.out.println("Farm: ");
        System.out.println("address=" + address);
        System.out.println(", cows=" + cows.length);
        System.out.println(", sheep=" + sheep.length);
        System.out.println(", horse=" + horse.length);
        System.out.println(", ownerName='" + ownerName  );

    }
}

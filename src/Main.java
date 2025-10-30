//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Animal[] cow = {
                new Cow(600, 10, "Girl", "KOROVA"),
                new Cow(600, 10, "Men", "KOROVA"),
                new Cow(600, 10, "Girl", "KOROVA"),
                new Cow(600, 10, "Men", "KOROVA"),
                new Cow(600, 10, "Girl", "KOROVA")
        };

        Animal[] sheep = {
                new Sheep(100, 5, "Girl", "Baran"),
                new Sheep(100, 5, "Girl", "Baran"),
                new Sheep(100, 5, "Girl", "Baran")
        };

        Animal[] horse = {
                new Horse(400, 7, "Men", "Kone", "White"),
                new Horse(400, 7, "Men", "Kone", "White")
        };

        Animal[] cow2 = {new Cow(600, 10, "Girl", "Korova")};
        Animal[] sheep2 = {new Sheep(100, 5, "Girl", "Baran")};
        Animal[] horse2 = {new Horse(400, 7, "Men", "Kone", "White")};

        Farm farm1 = new Farm(1,cow,sheep,horse,"Bekjan");
        Farm farm2 = new Farm(2, cow2, sheep2, horse2, "Alihan");

        farm1.getInfo();
        farm2.getInfo();
    }
}
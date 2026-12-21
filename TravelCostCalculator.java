public class TravelCostCalculator {
    public static void main(String[] args) {
        int distance = 450;
        double consumptionPer100Km = 7.5;
        double fuelPrice = 52;
        double highwayFee = 250;
        int numberOfPeople = 3;

        double totalFuel = distance * consumptionPer100Km / 100;
        double fuelCost = totalFuel * fuelPrice;
        double totalTravelCost = fuelCost + highwayFee;
        double costPerPerson = totalTravelCost / numberOfPeople;

        System.out.println("Total Fuel Consumption: " + totalFuel);
        System.out.println("Fuel Cost: " + fuelCost);
        System.out.println("Total Travel Cost: " + totalTravelCost);
        System.out.println("Cost Per Person: " + costPerPerson);
    }
}

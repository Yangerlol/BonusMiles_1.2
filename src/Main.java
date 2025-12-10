public class Main {
    public static void main(String[] args) {

        int ticketPrice = 13676; // Стоимость билета
        int rublesPerMile = 20;  // Стоимость одной мили

        int miles = ticketPrice / rublesPerMile; // Расчет

        System.out.println("Начислено миль: " + miles);
    }
}
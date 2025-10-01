import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class Booking {
    //само действие букинга - сбор данных от пассажиров
    //чтобы забронировать полет нужно указать куда полететь (в нашем случае тип отправки), внести оплату, получить билет



    public static void bookFlight(){
        FlightType flightType = null;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Добро пожаловать в аэропорт. Укажите, какой полет вас интересует: " +
                "\n" + "Домой, Из Дома");
        switch (scanner.nextLine()) {
            case "Домой": flightType = FlightType.ARRIVAL; break;
            case "Из Дома": flightType = FlightType.DEPARTURE; break;
        }
        System.out.println("Пожалуйста, оплатите полет, чтобы получить билет. Для оплаты введите сумму, указанную ниже:");
        System.out.println("К оплате 34000р. ");
        if (Objects.equals(scanner.nextLine(), "34000")) {
            System.out.println("Оплата произведена успешно! Вы добавлены в список пассажиров.");
        }
        Flight flight = new Flight(flightType);
    }

    


}

package packageb;

import model.entities.*;
import model.services.*;

import java.time.*;
import java.time.format.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        System.out.println("Enter rental details");
        System.out.println("Car model: ");
        String carModel = sc.nextLine();
        System.out.println("Withdrawal (dd/MM/yyyy hh:mm): ");
        LocalDateTime start = LocalDateTime.parse(sc.nextLine(), fmt);
        System.out.println("Return (dd/MM/yyyy hh:mm): ");
        LocalDateTime finish = LocalDateTime.parse(sc.nextLine(), fmt);
        CarRental cr = new CarRental(start,finish,new Vehicle(carModel));
        System.out.println("Enter the price per hour");
        double pricePerHour = sc.nextDouble();
        System.out.println("Enter the price per day");
        double pricePerDay = sc.nextDouble();
        RentalService rentalService = new RentalService(pricePerHour,pricePerDay, new BrazilTaxService());
        rentalService.processInvoice(cr);
        System.out.println("INVOICE: ");
        System.out.println("BASIC PAYMENT " + cr.getInvoice().getBasicPayment());
        System.out.println("TAX: " + cr.getInvoice().getTax());
        System.out.println("Total payment: " + cr.getInvoice().getTotalPayment());
    }
}
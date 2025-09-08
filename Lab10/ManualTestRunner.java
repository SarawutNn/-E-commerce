import java.util.List;

import DataModels.*;
import DecoratorPattern.*;
import FactoryMethodPattern.*;
import ObserverPattern.*;
import StrategyPattern.*;

public class ManualTestRunner {
    
    public static void main(String[] args) {
        System.out.println("--- E-commerce System Simulation ---");

        // Set up
        Product laptop = new Product("P001", "Laptop", 30000.0);
        Product mouse = new Product("P002", "Mouse", 800.0);
        Order myOrder = new Order("ORD-001", List.of(laptop, mouse), "customer");

        OrderCalculator calculator = new OrderCalculator();
        ShipmentFactory shipmentFactory = new ShipmentFactory();
        OrderProcessor orderProcessor = new OrderProcessor();

        InventoryService inventory = new InventoryService();
        EmailService emailer = new EmailService();
        orderProcessor.register(inventory);
        orderProcessor.register(emailer);

        System.out.println("\n--- Testing Strategy Pattern (Discounts) ---");
        double  originalPrice = myOrder.getTotalPrice();
        System.out.println("Original Price : " + originalPrice);

        DiscountStrategy tenPercentOff = new PercentageDiscount(10);
        double priceAfterPercentage = calculator.calculateFinalPrice(myOrder, tenPercentOff);
        System.out.println("Price with 10% discount : " + priceAfterPercentage);

        DiscountStrategy fiveHunderdOff = new PercentageDiscount(500);
        double priceAfterFixed = calculator.calculateFinalPrice(myOrder, fiveHunderdOff);
        System.out.println("Price with 10% discount : " + priceAfterFixed);

        System.out.println("\n--- Testing Factory and Decorator Patterns (Shipment) ---");
        //สร้างการจัดส่งแบบมาตรฐาน
        Shipment standardShipment = shipmentFactory.createShipment("STANDARD");
        System.out.println("Base Shipment : " + standardShipment.getInfo() + ", Cost : " + standardShipment.getCost());

        // "ห่อ" ด้วยบริการของขวัญ
        Shipment giftWrapped = new GiftWrapDecorator(standardShipment);
        System.out.println("Decorated : " + giftWrapped.getInfo() + ", Cost : " + giftWrapped.getCost());

        // "ห่อ" ทับด้วยบริการประกันสินค้า
        Shipment fullyLoaded = new InsuranceDecorator(standardShipment, myOrder);
        System.out.println("Fully Decorated : " + fullyLoaded.getInfo() + ", Cost : " + fullyLoaded.getCost());

        System.out.println("\n--- Printing Final Summary ---");
        double finalPrice = priceAfterPercentage; // สมมติว่าใช้ส่วนลด 10%
        double totalCost = finalPrice + fullyLoaded.getCost();
        System.out.println("Final price after discount : " + finalPrice);
        System.out.println("final shipment cost : " + fullyLoaded.getCost());
        System.out.println("Total To Pay : " + totalCost);

        // Testing Observer Pattern (Processing Order)
        orderProcessor.processOrder(myOrder);
    }
}

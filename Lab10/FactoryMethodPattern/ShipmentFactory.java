package FactoryMethodPattern;

public class ShipmentFactory{
    public static Shipment createShipment(String type){
        if("STANDARD".equalsIgnoreCase(type)){
            return new StandardShipment();
        } else if ("EXPRESS".equalsIgnoreCase(type)){
            return new ExpressShipment();
        }
        throw new IllegalArgumentException("Unknown shipment type : " + type);
    }
}

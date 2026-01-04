public class Bus extends Vehicle {
    private int passengerCapacity;

    public Bus(String model, int year, double basePrice, int passengerCapacity) {
        super(model, year, basePrice);
        setPassengerCapacity(passengerCapacity);
    }

    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    public void setPassengerCapacity(int passengerCapacity) {
        if (passengerCapacity < 20 || passengerCapacity > 100) {
            throw new IllegalArgumentException("Passenger capacity must be 20-100");
        }
        this.passengerCapacity = passengerCapacity;
    }

    public double calculateInsuranceFee() {
        int age = getAge(2026);
        return getBasePrice() * 0.08 + (passengerCapacity / 10.0) * 50.0 + age * 200.0;
    }

    @Override
    public void performService() {
        System.out.println("Bus service: Brake inspection, seat check for " + getModel());
    }

    @Override
    public int getServiceIntervalKm() {
        return 20000;
    }

    @Override
    public String toString() {
        return super.toString() + ", Capacity: " + passengerCapacity;
    }
}

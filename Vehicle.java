
class Vehicle {

    String regNo;
    String type;

    static int count = 0;

    Vehicle(String regNo, String type) {
        this.regNo = regNo;
        this.type = type;
        count++;
    }

    void display() {
        System.out.println("Registration No: " + regNo);
        System.out.println("Vehicle Type: " + type);
    }

    static boolean compareCategory(String a, String b) {
        return a.equalsIgnoreCase(b);
    }

    static void totalVehicles() {
        System.out.println("Total Vehicles: " + count);
    }

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD4567", "Bike");
        Vehicle v3 = new Vehicle("TN03EF7890", "Car");

        v1.display();
        v2.display();
        v3.display();

        totalVehicles();

        System.out.println("Same Category: " +
            compareCategory(v1.type, v3.type));
    }
}


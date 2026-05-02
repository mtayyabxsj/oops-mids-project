public class ElectronicShopProcedural {

    static String[] names = {
        "HP Laptop", "Dell PC", "Samsung S23", "Canon EOS"};

    static double[] prices = {
        220000, 300000, 250000, 180000};

    static String[] types = {
        "Laptop", "Desktop", "Android Phone", "Camera"};

    static String[] processor = {
        "Intel i5", "Intel i7", "", ""};

    static int[] ram = {
        12, 16, 0, 0 };

    static double[] batteryLife = {
        6.5, 0, 0, 0
    };

    static int[] gpu = {
        0, 4, 0, 0};

    static String[] brand = {
        "", "", "Samsung", ""};

    static String[] version = {
        "", "", "Android 14", ""};

    static int[] megapixels = {
        0, 0, 0, 24};

    static void displayProduct(int i) {

        System.out.println("Product Name: " + names[i]);
        System.out.println("Price: " + prices[i]);
        System.out.println("Type: " + types[i]);

        if (types[i].equals("Laptop") || types[i].equals("Desktop")) {
            System.out.println("Processor: " + processor[i]);
            System.out.println("RAM: " + ram[i]);

            if (types[i].equals("Laptop")) {
                System.out.println("Battery Life: " + batteryLife[i] + " hours");
            }

            if (types[i].equals("Desktop")) {
                System.out.println("GPU: " + gpu[i] + " GB");
            }
        }

        if (types[i].equals("Android Phone")) {
            System.out.println("Phone Type: Android");
            System.out.println("Brand: " + brand[i]);
            System.out.println("Version: " + version[i]);
        }

        if (types[i].equals("Camera")) {
            System.out.println("Megapixels: " + megapixels[i]);
        }

        System.out.println();
    }

    public static void main(String[] args) {

        System.out.println("Total Number of products available in shop: " + names.length + "\n");

        for (int i = 0; i < names.length; i++) {
            displayProduct(i);
        }
    }
}
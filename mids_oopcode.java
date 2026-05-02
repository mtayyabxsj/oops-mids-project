class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
    public String getName() {
    return name;
}

public double getPrice() {
        return price;
}
    public void displayInfo() {
        System.out.println("Product Name: " + name);
        System.out.println("Price: " + price);
    }
}

class Computer extends Product {
    private String pcType;
    private int ram;
    private String processor;
    public Computer(String name, double price,String pcType, String processor,int ram) {
        super(name,price);
        this.pcType=pcType;
        this.processor= processor;
        this.ram=ram;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type:" + pcType);
        System.out.println("Processor: " + processor);
        System.out.println("Ram: " + ram);
    }
}

class Laptop extends Computer {
    private double batteryLife;

    public Laptop(String name, double price, String processor,int ram, double batteryLife) {
        super(name,price,"Laptop", processor,ram);
        this.batteryLife = batteryLife;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Battery Life: " + batteryLife + " hours \n");
        
   }
}

class Desktop extends Computer {
    private int gpu;

    public Desktop(String name, double price, String processor,int ram, int gpu) {
        super(name, price,"Desktop" ,processor,ram);
        this.gpu = gpu;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("GPU: " + gpu+"GB \n");
 
    }
}


class Phone extends Product {
    private String phoneType;
    public Phone(String name, double price, String phoneType) {
        super(name, price);
        this.phoneType= phoneType;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Phone Type: " + phoneType);
    }
}

class Android extends Phone {
   private String brand;
    private String version;

    public Android(String name, double price,  String brand,String version) {
        super(name, price, "Android");
        this.brand=brand;
        this.version = version;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Android brand: "+brand);
        System.out.println("Android Version: "+version +"\n");
       

    }
}
class Camera extends Product {
    private int megapixels;
    public Camera(String name,double price,int megapixels) {
        super(name,price);
        this.megapixels=megapixels;
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Megapixels: " + megapixels+ "\n");
    }
}

public class ElectronicShop {
    public static void main(String[] args) {

        
        Product p1 = new Laptop("HP Laptop", 220000, "Intel i5",12, 6.5);
        Product p2 = new Desktop("Dell PC", 300000, "Intel i7",16, 4 );
        Product p3 = new Android("Samsung S23", 250000, "Samsung", "Android 14");
        Product p4 = new Camera("Canon EOS", 180000, 24);

        Product[] products = {p1, p2, p3, p4};

        System.out.println(" Total Number of products available in shop: "
        +products.length + "\n");
        for (int i=0;i<products.length;i++) {
            products[i].displayInfo();
        }
    }
}
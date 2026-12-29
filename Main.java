
class Driver{
    private String name;
    private String licenseNumber;
    public Driver(String name,String licenseNumber){
        this.name=name;
        this.licenseNumber=licenseNumber;
    }

    public String displayDriverInfo(){
        return " Drivername: "+name+" DriverlicenseNumber: "+licenseNumber;
    }

}

abstract class Vehicle{
    protected String brand;
    protected int year;
    protected boolean engine=false;
    protected Driver driver=null;

    public Vehicle(String brand,int year){
        this.brand=brand;
        this.year=year;
    }
    
    abstract void startEngine();
    abstract void stopEngine();
    abstract String displayInfo();

    public void addDriver(Driver driver){
        if(this.driver!=null){throw new IllegalArgumentException("driver already has this car");}
        this.driver=driver;
    }
    

}

class Car extends Vehicle{
    private int doors;
    private String fuelType;
    Car(String brand,int year,int doors,String fuelType){
        super(brand,year);
        this.doors=doors;
        this.fuelType=fuelType;
    }

    @Override
    public void startEngine(){
        if(engine){throw new IllegalArgumentException("engine already started");}
        engine=true;
        System.out.println("car engine started");
    }
    public void stopEngine(){
        if(!engine){throw new IllegalArgumentException("engine already stopped");}
        engine=false;
        System.out.println("car engine stopped");
    }
    public String displayInfo(){
        if(driver==null){return "brand: "+brand+" year: "+year+" doors: "+doors+" fuelType: "+fuelType+" Driver: there is not driver";}
        return "brand: "+brand+" year: "+year+" doors: "+doors+" fuelType: "+fuelType+" "+driver.displayDriverInfo();
    }

}

class Motorcycle extends Vehicle{
    private boolean hasSidecar;
    Motorcycle(String brand,int year,boolean hasSidecar){
        super(brand,year);
        this.hasSidecar=hasSidecar;
    }

    @Override
    public void startEngine(){
        if(engine){throw new IllegalArgumentException("engine already started");}
        engine=true;
        System.out.println("motocycle engine started");
    }
    public void stopEngine(){
        if(!engine){throw new IllegalArgumentException("engine already stopped");}
        engine=false;
        System.out.println("motocycle engine stopped");
    }
    public String displayInfo(){
        if(driver==null){return "brand: "+brand+" year: "+year+" hasSidecar: "+hasSidecar+" "+" Driver: there is not driver";}
        return "brand: "+brand+" year: "+year+" hasSidecar: "+hasSidecar+" "+driver.displayDriverInfo();
    }
    

}

class Truck extends Vehicle{
    private double capacity;
    private int numAxles;
    Truck(String brand,int year,double capacity,int numAxles){
        super(brand,year);
        this.capacity=capacity;
        this.numAxles=numAxles;
    }
    @Override
    public void startEngine(){
        if(engine){throw new IllegalArgumentException("engine already started");}
        engine=true;
        System.out.println("truck engine started");
    }
    public void stopEngine(){
        if(!engine){throw new IllegalArgumentException("engine already stopped");}
        engine=false;
        System.out.println("truck engine stopped");
    }
    public String displayInfo(){
        if(driver==null){return "brand: "+brand+" year: "+year+" capacity: "+capacity+" numAxles: "+numAxles+" "+" Driver: there is not driver";}
        return "brand: "+brand+" year: "+year+" capacity: "+capacity+" numAxles: "+numAxles+" "+driver.displayDriverInfo();
    }
    
}
public class Main{
    public static void main(String[] args){
    

    Vehicle[] transports={

        new Car("BMW", 2008, 4, "PETROL"),
        new Truck("MAN", 2015, 15.6, 3),
        new Motorcycle("YAMAXA", 2020, false),
        new Car("audi", 2015, 4, "PETROL")
    };
    Driver[] drivers={

        new Driver("Ali","546"),
        new Driver("Alinur","548"),
    };
    transports[0].addDriver(drivers[0]);
    transports[1].addDriver(drivers[0]);
    transports[2].addDriver(drivers[1]);
    for(Vehicle x:transports){
        x.startEngine();
        System.out.println(x.displayInfo());
        x.stopEngine();
        System.out.println();
    }

    }
}

//I asked gemini about abstractions that's all
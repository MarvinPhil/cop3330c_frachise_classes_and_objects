//This class is McDonald's and each object created from it is a restaurant/franchise
public class McD {
    boolean iceCreamMachineBroken;
    int numEmployees;
    double hourlyRate;

    //constructor
    McD (boolean iceCreamMachineBroken, int numEmployees, double hourlyRate) {
        this.iceCreamMachineBroken = iceCreamMachineBroken;
        this.numEmployees = numEmployees;
        this.hourlyRate = hourlyRate;
    }

    //constructor
    McD () {
        iceCreamMachineBroken = false;
        numEmployees = 0;
        hourlyRate = 0;
    }

    //getter
    public boolean isIceCreamMachineBroken() {
        return iceCreamMachineBroken;
    }

    //setter
    public void setIceCreamMachineBroken(boolean iceCreamMachineBroken) {
        this.iceCreamMachineBroken = iceCreamMachineBroken;
    }

    //getter
    public int getNumEmployees() {
        return numEmployees;
    }

    //setter
    public void setNumEmployees(int numEmployees) {
        this.numEmployees = numEmployees;
    }

    //getter
    public double getHourlyRate() {
        return hourlyRate;
    }

    //setter
    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    //print method
    @Override
    public String toString() {
        String result;
        result = "Ice cream machine is broken: " + isIceCreamMachineBroken() + "\n"
        + "Number of employees: " + getNumEmployees() + "\n"
        + "Hourly Rate: " + getHourlyRate() + "\n";
        return result;
    }

    //custom method
    void fries () {
        System.out.println("Would like fries with that.");
    }
}

//This class is Outback Steak House and each object created from it is a restaurant
public class Outback {
    boolean fullCapacity;
    int numServers;
    int steaksLeft;


    //constructor
    Outback(boolean fullCapacity, int numServers, int steaksLeft) {
        this.fullCapacity = fullCapacity;
        this.numServers = numServers;
        this.steaksLeft = steaksLeft;
    }

    //constructor
    Outback() {
        this.fullCapacity = false;
        this.numServers = 0;
        this.steaksLeft = 0;
    }

    //getter
    public boolean isFullCapacity() {
        return fullCapacity;
    }

    //setter
    public void setFullCapacity(boolean fullCapacity) {
        this.fullCapacity = fullCapacity;
    }

    //getter
    public int getNumServers() {
        return numServers;
    }

    //setter
    public void setNumServers(int numServers) {
        this.numServers = numServers;
    }

    //getter
    public int getSteaksLeft() {
        return steaksLeft;
    }

    //setter
    public void setSteaksLeft(int steaksLeft) {
        this.steaksLeft = steaksLeft;
    }

    //print method
    @Override
    public String toString (){
        String result;
        result = "Restaurant at full capacity: " + isFullCapacity() + "\n"
        + "Number of servers: " + getNumServers() + "\n"
        + "How many steaks left: " + getSteaksLeft() + "\n";
        return result;
    }

    //custom method
    void order(){
        System.out.println("Welcome to Outback, may I take your order?");
    }
}

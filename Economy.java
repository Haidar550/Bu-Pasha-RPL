package KerjaKelompokBuPasha;

public class Economy {
    public double arrivalTime;
    public int carriageAmt;

        public Economy() {
        super();
        arrivalTime = 06.00;
        carriageAmt = 6;
    }
        public Economy(String name, int age, char gender, int num, int amt, double price, double arrivalTime, int carriageAmt) {
        super(name, age, gender, num, amt, price);
        this.arrivalTime = arrivalTime;
        this.carriageAmt = carriageAmt;
    }
     public double getarrivalTime() {
        return arrivalTime;
    }
     public void setarrivalTime(double arrivalTime) {
        this.arrivalTime = arrivalTime;
    }
    public int gecarriageAmt() {
        return carriageAmt;
    }
      public void setcarriageAmt(int carriageAmt) {
        this.carriageAmt = carriageAmt;
    }

     public void displayEconomy(){
        super.display();
        System.out.println("Arrival Time: "+arrivalTime);
        System.out.println("Carriage Amt: "+carriageAmt);
    
    }
}

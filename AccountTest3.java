public class AccountTest3 {
    public class BondTabungan {
    public String name = "Nasabah Zaki";
    public double balance = 30000;
    public double rate;
    public int monthsRemaining = 12;
    public int term = 12;


    public void setTermAndRate(int t){
        if (t>=0 && t<12) {
            rate = 0.025;
        } else if (t>=12 && t<24){
            rate = 0.05;
        } else if (t>=24 && t<36){
            rate = 0.10;
        } else if (t>=48 && t<60){
            rate = 0.15;
        } else if (t>=120){
            rate = 0.20;
        } else {
            System.out.println("Invalid Term");
            t = 0;
        }
    }


    public void earnIntrest(){
        if(monthsRemaining>0){
            balance += (balance * rate);
            monthsRemaining--;
            System.out.println("Balance : $" + balance);
            System.out.println("Rate : " + rate);
            System.out.println("Months remaining : " + monthsRemaining);
        } else {
            System.out.println("Bond Matured");
        }
    }
    
}
}
    


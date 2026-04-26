package Phan3_OOP;



class Bank{
    int getRateOfInterest(){
        return 0;
    }
}

class Ari extends Bank{
    @Override
    int getRateOfInterest() {
        return 9;
    }
}

class VietCom extends Bank{
    @Override
    int getRateOfInterest() {
        return 10;
    }
}

class MB extends Bank{
    @Override
    int getRateOfInterest() {
        return 8;
    }
}

public class bt15_Overriding {
    public static void main(String[] args) {
        Bank ari = new Ari();
        Ari ari1 = new Ari();
        Bank vietcom = new VietCom();
        Bank mb = new MB();
        System.out.println("Ari rate of interest: "+ ari.getRateOfInterest());
        System.out.println("Ari rate of interest: "+ ari1.getRateOfInterest());
        System.out.println("VietCom rate of interest: "+ vietcom.getRateOfInterest());
        System.out.println("MB rate of interest: "+ mb.getRateOfInterest());
    }
}

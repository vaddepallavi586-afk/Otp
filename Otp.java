public class Otp {
    public static void main(String[] args) {
        double rndNum = Math.random();
        //0.644849936951174
        rndNum = rndNum * 10000;
        //6448.49936951174
        int otp = (int) rndNum;
        //6448
        System.out.println(otp);
    }
    
}

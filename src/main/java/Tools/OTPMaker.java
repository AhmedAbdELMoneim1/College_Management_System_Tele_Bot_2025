package Tools;

import java.util.Random;

public class OTPMaker {
    public static int make(){
        Random rand = new Random();
        return (rand.nextInt(8)+1)*10000 + rand.nextInt(9999);
    }
}

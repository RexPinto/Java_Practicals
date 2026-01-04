package W4_InterFace;
import java.util.*;
interface MobileDevice{
    String makeCall();
}

interface Camera{
    String takePicture();
}

class SmartPhone implements MobileDevice,Camera{
    String model;
    SmartPhone(String model){
        this.model=model;
    }
    public String makeCall(){
        return "Calling from " + model;
    }
    public String takePicture(){
        return "Taking picture with " + model;
    }
}
public class Interface_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> messages = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            System.out.println("Enter message " + (i + 1) + ":");
            String type = sc.nextLine();
            if (type.equals("M")){
                MobileDevice m=new SmartPhone(sc.next());
                messages.add(m.makeCall());
            }
            else if (type.equals("C")){
                Camera c=new SmartPhone(sc.next());
                messages.add(c.takePicture());
            }

            for (String msg : messages) {
                System.out.println(msg);
            }
        sc.close();
        }
    }
    
}

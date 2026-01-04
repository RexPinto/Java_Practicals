package W7_Exception_Handling;
import java.util.*;

//Define class WrongDestinationException
class WrongDestinationException extends Exception{
    WrongDestinationException(String m){
        super(m);
    }
}

//Define class ImproperHeadCountException
class ImproperHeadCountException extends Exception{
    ImproperHeadCountException(String m){
        super(m);
    }
}
class CarRental{
    int passenger_count;
    String chosen_destination;
    HashMap<String,Double> available_destinations;  
	
    public CarRental(int pc, String dest) {
        passenger_count = pc;
        chosen_destination = dest;
        //preassigned destinations and total car fare
        //Leave the code below as it is
        available_destinations = new HashMap<String,Double>();
        available_destinations.put("Marina Beach", 2000.0);
        available_destinations.put("Elliot's Beach", 5000.0);
        available_destinations.put("Film City", 8000.0);
    }
    public void carBooker() throws Exception {
        //define this method according to the problem description
        try{
            if(this.passenger_count<=0){
                throw new ImproperHeadCountException("Head Count should be greater than 0");
            }
            else{
                Double price=available_destinations.get(this.chosen_destination);
                Double price_per_head=price/this.passenger_count;
                System.out.println("Total fare to "+this.chosen_destination+" is: "+price);
            }
        }
        catch(ImproperHeadCountException e){
            System.out.println(e);  //this will give the error and message but just to get the message u do e.getMessage()
            
        }
        catch(NullPointerException e){  // this is runtime exception no need to use throws in the method definition
            e.initCause(new WrongDestinationException("This destination is not there in the list"));
            throw e;

        }

    }

}
public class Exception1{
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        
        int num = s.nextInt(); //input the number of car rental requests
        try {
            for(int i=1;i<=num;i++) {
                int heads = s.nextInt(); //enter head count
                s.nextLine();  //enter destination
                String dest = s.nextLine();     
                CarRental obj = new CarRental(heads,dest);
                obj.carBooker();
            }
        }catch(Exception e) {
            System.out.println(e.getCause());  // this is basically telling what is the root cause of the exception initCause() is used to set the cause of the exception
        }
    }
}
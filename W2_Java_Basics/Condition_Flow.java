

public class Condition_Flow {
    public void iff(){
        System.out.println("If-Else Condition");
        int a=10;
        int b=20;

        if (a>0 && a>b){
            System.out.println("a is greater than b");
        }
        else if (a==b){
            System.out.println("a is equal to b");
        }
        else{
            System.out.println("b is greater than a");
        }
    }
    public void whilee(){
        System.out.println("While Loop");
        int i=1;
        int n=5;
        while (i<=n){
            System.out.println(i);
            i++;
        }
    }

    public void for1(){
        System.out.println("For Loop");
        for(int i=0;i<=5;i++){
            System.out.println(i);
        }
    }

    public void dowhile(){
        System.out.println("Do-While Loop");
        int i=5;
        do{
            System.out.println(i);
            i++;
        } while (i<=4);
    }

    public void for2(){
        System.out.println("For-Each Loop");  // for iterators/ collections to loop that 
        int[] arr={10,20,30,40,50};
        for(int i: arr){
            System.out.println(i);
        }
    }

    public void switchh(){
        System.out.println("Switch Case");
        String s="Orange";
        switch(s){
            case "Mango":{
                System.out.println("King of Fruits");
                break;
            }
            case "Apple":{
                System.out.println("Red Fruit");
                break;
            }
            case "Banana":{
                System.out.println("Yellow Fruit");
                break;
            } 
            case "Orange","Grapes" :{ // -> Java 14 feature
                System.out.println("Citrus Fruit");
                break;
            }
            default:{
                System.out.println("No Match Found");
            
        }
        }
    }

    public static void main(String[] args) {
        Condition_Flow cf=new Condition_Flow();
        cf.iff();
        cf.whilee();
        cf.for1();
        cf.dowhile();
        cf.for2();
        cf.switchh();
    }


}

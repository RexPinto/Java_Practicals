package W4_InterFace;
interface ML{   // its like abstraction
    public void display();
}

class SupervisedLearning implements ML{
    public void display(){
        System.out.println("SupervisedLearning");
    }
}

class Regression extends SupervisedLearning{
    public void display(){
        System.out.println("Regression");
    }
}

class UnsupervisedLearning implements ML{
    public void display(){
        System.out.println("UnsupervisedLearning");
    }
}

class Clustering extends UnsupervisedLearning{
    public void display(){
        System.out.println("CLustering");
    }
    public void KmeansCLustering(){
        System.out.println("K-Means");
    }
}

public class Interface_2{
    public static void main(String[] args){
        Regression o1=new Regression();
        SupervisedLearning o2=o1;
        System.out.println(o2==o1);
        System.out.println(o2.equals(o1));

        //generic code
        Object[]  o=new Object[6];
        SupervisedLearning s=new SupervisedLearning();
        SupervisedLearning r=new Regression();
        Regression r1=new Regression();

        UnsupervisedLearning u=new UnsupervisedLearning();
        UnsupervisedLearning c=new Clustering();
        Clustering c1=new Clustering();


        o[0]=s;o[4]=u;
        o[1]=r;o[5]=c;
        o[2]=r1;o[6]=c1;

        for(Object i: o){
            ((ML)i).display(); // object type instance so wont work as display method is not a part of  Object class at all at compile time
            // we join SupervisedLearning n UnsupervisedLearning using ML to type caste it so that we can loop
        }

        System.out.println(u instanceof UnsupervisedLearning);

    }
}


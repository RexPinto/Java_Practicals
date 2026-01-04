package W4_InterFace;
import java.util.*;
interface IResearchScholar{
    public void teaches(String str);
    public void studies(String str);
}

class JuniorRS implements IResearchScholar{ // if u make it abstract teaches can be implemented in subclass
    public void studies(String str){
        System.out.println("TA studies "+str);
    }
    public void teaches(String str){
    }


}

class SeniorRS extends JuniorRS{
    public void teaches(String str){
        System.out.println("TA teaches "+str);
    }

}

class Interface_7 extends SeniorRS{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str1=sc.nextLine();
        String str2=sc.nextLine();

        JuniorRS jr=new JuniorRS();
        jr.studies(str1);

        SeniorRS sr=new SeniorRS();
        sr.studies(str2);
        sr.teaches(str2);

        sc.close();
    }
}
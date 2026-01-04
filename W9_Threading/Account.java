package W9_Threading;
 
class Bank{
    int[] acc=null;
    Bank(int num){
        acc=new int[num];
        for(int i=0;i<num;i++){
            acc[i]=10000;
        }
    }

    public boolean transfer(int from, int to, int amt){  //  use synrchonized to avoid race conditon 
        if (acc[from]<amt){
            return false;
        }
        acc[from]=acc[from]-amt;
        System.out.println("Account debited:" + from); 
         
        acc[to]=acc[to]+amt;
        System.out.println("Account credited:" + to);

        return true;
    }

    public void audit(){   // use synchronized
        int sum=0;
        for(int x: acc){
            sum+=x;
        }
        System.out.println("SUM: "+sum);
    }
    
}

class Transaction extends Thread{
    Bank b;
    int from,to,amt;
    Transaction(Bank obj,int f,int t,int a){
        b=obj;
        from =f;
        to=t;
        amt=a;
    }

    public void run(){
        b.transfer(from,to,amt);
    }
}  

class SumCheck extends Thread{
    Bank b;
    SumCheck(Bank obj){
        b=obj;
    }

    public void run(){
        for(int i=0;i<5;i++){
            b.audit();
        }
    }
}


public class Account {
    public static void main(String args[]){
        Bank b1=new Bank(10 );

        SumCheck s=new SumCheck(b1);
        s.start();

        Transaction[] t=new Transaction[10];
        for(int i=0;i<9;i++){
            t[i]= new Transaction(b1, i, i+1,8000); // ten threads will be created
            t[i].start();  // tis will strt 10 threads parallely/concurrently but now this will not run parrallely as thread can clash and cause race condition therefore use synchronised
        }

    }
}

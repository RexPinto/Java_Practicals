package W8_Cloning;
public class Copy_Constructor{
    String name;
    String[] items;
    Copy_Constructor(String n,String[] l){
        name=n;
        items=l;
    }

    Copy_Constructor(Copy_Constructor c){
        name=c.name;
        items=new String[c.items.length]; // Deep copy now this has a different memory location
        for(int i=0;i<c.items.length;i++){
            items[i]=c.items[i];
        }

    }

    public void SetItem(int index,String value){
        if(index>=0 && index<items.length){
            items[index]=value;
        }
        else{
            System.out.println("Index out of bounds");
        }
    }

    public static void main(String args[]){
        String[] arr={"item1","item2","item3"};
        Copy_Constructor original=new Copy_Constructor("Original",arr);
        Copy_Constructor copy=new Copy_Constructor(original);

        System.out.println("Original Name: " + original.name);
        System.out.println("Copied Name: " + copy.name);
        copy.SetItem(0,"newItem1");
    }


}
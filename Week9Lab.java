class twos{
    int[] twos;
    public twos() {
        twos = new int[50];
        for (int i=0; i<twos.length; i++){
            twos[i]= (i+1)*2;
        }
    }
}
public class Week9Lab {

public static void main(String[]args){
        twos dog = new twos();
        System.out.println("The twos Arrays:");
        for(int i=0; i<dog.twos.length; i++){
            System.out.print(dog.twos[i] +" ");
        }
}
}

import java.util.Scanner;
class addition{
    public static void main(String[] args){
        int a = 0;
        int arr[] = new int[6];
        Scanner ou = new Scanner(System.in);
        // System.out.println("Enter Number : "); 
        for(int i=0; i<5; i++){
            System.out.println(" Enter No. "+ (i+1));
            arr[i] = ou.nextInt();
            // ou.close();
        }
        for(int i=0; i<5; i++){
            a = a + arr[i];
        }
        System.out.println("Sum = "+a);
        System.out.println("Git Hub is called just ");
        ou.close();
    }
}

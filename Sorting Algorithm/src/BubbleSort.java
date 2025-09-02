import java.util.Scanner;

public class BubbleSort {
    public static void bubbleSort(int[] a) {
        int n = a.length;
        for(int i=0;i<n-1;i++){
            for(int j=n-1;j>i;j--){
                if(a[j]<a[j-1]){
                    int temp = a[j];
                    a[j] = a[j-1];
                    a[j-1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = Integer.parseInt(sc.nextLine());

        int[] a = new int[n];
        for(int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ":");
            a[i] = Integer.parseInt(sc.nextLine());
        }

        System.out.println("The input array is:");
        for(int i = 0; i < n; i++) {
            System.out.print(a[i]+" ");
        }

        bubbleSort(a);
        System.out.println("\nThe sorted array is:");
        for(int i = 0; i < n; i++) {
            System.out.print(a[i]+" ");
        }

    }
}

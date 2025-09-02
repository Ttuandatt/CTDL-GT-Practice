import java.util.Scanner;

public class Draft {

    public static void selectionSort(int[] a){
        int n= a.length;

        for(int i=0;i<n-1;i++){
            int minIndex = i;
            for(int j=i+1;j<n;j++){
                if(a[j]<a[minIndex]){
                    minIndex = j;
                }
            }
            if(a[i]>a[minIndex]){
                int temp = a[i];
                a[i] = a[minIndex];
                a[minIndex] = temp;
            }
        }
    }

    public static void insertionSort(int[] a){
        int n = a.length;

        for(int i=1;i<n;i++){
            int key = a[i];
            int j = i-1;
            while(j>=0 && a[j]>key){
                a[j+1]=a[j];
                j--;
            }
            a[j+1]=key;


        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = Integer.parseInt(sc.nextLine());

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ":");
            a[i] = Integer.parseInt(sc.nextLine());
        }

        System.out.println("The input array is:");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }

        //selectionSort(a);
        insertionSort(a);
        System.out.println("\nThe sorted array is:");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }

    }
}

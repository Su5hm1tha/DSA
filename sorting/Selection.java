/*Start from the first index of the array.

Find the smallest element in the unsorted part of the array.

Swap it with the first element of the unsorted part.

Move the boundary of the sorted part one step forward.

Repeat until the entire array is sorted.*/
import java.util.Scanner;
public class Selection 
{
    public static void main(String[] args) 
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the size of an array:");
        int n=scan.nextInt();
        int[] arr=new int[n];
        System.out.println("enter the elements into the array:");
        for(int i=0;i<n;i++)
        {
            arr[i]=scan.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            int min=i;
            for(int j=i+1;j<n;j++)
            {
                if(arr[j]<arr[min])
                {
                    min=j;
                }
                int temp=arr[i];
                arr[i]=arr[min];
                arr[min]=temp;
            }
        }
        System.out.println("SORTED ARRAY IS:");
        for(int i=0;i<n;i++)
        {
            System.out.println(arr[i]);
        }
    }
}
/*Choose a Pivot element from the array (commonly the last, first, or a random element).

Partition the array:

Place the pivot in its correct sorted position.

All elements less than pivot go to the left.

All elements greater than pivot go to the right.

Recursively apply the same process to the left and right subarrays. */
import java.util.Scanner;
public class QuikSort 
{
    public static void quickSort(int[] a,int low,int high)
    {
        if(low<high)
        {
            int Partition=parTion(a,low,high);
            quickSort(a, low, Partition-1);
            quickSort(a, Partition+1,high);
        }   
    }
    public static int parTion(int[] a,int low,int high)
    {
        int pivot=a[low];
        int start=low;
        int end=high;
        while(start<end)
        {
            while(start <= high && a[start] <= pivot)
            {
                start++;
            }
            while(end >= low && a[end] > pivot)
            {
                end--;
            }
            if(start<end)
            {
                int temp=a[start];
                a[start]=a[end];
                a[end]=temp;
            }
        }
        int temp=a[low];
        a[low]=a[end];
        a[end]=temp;
        return end;
    }
    public static void main(String[] args)
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the size of an array:");
        int n=scan.nextInt();
        int[] arr=new int[n];
        System.out.println("enter the values into array:");
        for(int i=0;i<n;i++)
        {
            arr[i]=scan.nextInt();
        }
        quickSort(arr,0,n-1);
        System.out.println("sorted array is:");
        for(int i=0;i<n;i++)
        {
            System.out.println(arr[i]);
        }
    }
}
/*Start from the second element (index 1), assuming the first element is already sorted.

Store the current element in a variable called key.

Compare the key with the elements before it (from right to left).

Shift all elements greater than the key one position to the right.

Insert the key in its correct position.

Repeat for all elements until the array is sorted. */
import java.util.Scanner;
public class Insertion 
{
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
        for(int i=1;i<n;i++)
        {
            int key=arr[i];
            int j=i-1;
            while(j>=0 && arr[j]>key)
            {
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }
        System.out.println("SORTED ARRAY IS:");
        for(int i=0;i<n;i++)
        {
            System.out.println(arr[i]);
        }
    }
}
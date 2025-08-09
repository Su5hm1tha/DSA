/*Start from the first element.

Compare the current element with the next.

If the current element is greater than the next one, swap them.

Move to the next pair and repeat until the end of the array.

After the first pass, the largest element will be at the last position.

Repeat this process for the remaining unsorted part of the array.

Stop when no swaps are needed (array is sorted).

 */
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the value of n:");
        int n=scan.nextInt();
        int[] arr=new int[n];
        System.out.println("enter the elements into array:");
        for(int i=0;i<n;i++)
        {
            arr[i]=scan.nextInt();
        }
        for(int i=0;i<n-1;i++)
        {
            for(int j=0;j<n-i-1;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.println("sorted array is:");
        for(int i=0;i<n;i++)
        {
            System.out.println(arr[i]);
        }
    }
}
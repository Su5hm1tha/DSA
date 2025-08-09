import java.util.Scanner;

public class Mergesort {
    public static void mergeSort(int[] arr,int low,int up)
    {
        if(low<up)
        {
            int mid=(low+up)/2;
            mergeSort(arr,low,mid);
            mergeSort(arr,mid+1,up);
            merge(arr,low,mid,up);
        }
    }
    public static void merge(int[] arr,int low,int mid,int up)
    {
        int[] b=new int[up+1];
        int i=low;
        int j=mid+1;
        int k=low;
        while(i<=mid && j<= up)
        {
            if(arr[i]<=arr[j])
            {
                b[k++]=arr[i++];
            }
            else
            {
                b[k++]=arr[j++];
            }
        }
        if(i>mid)
        {
            while(j<=up)
            {
                b[k++]=arr[j++];
            }
        }
        else
        {
            while(i<=mid)
            {
                b[k++]=arr[i++];
            }
        }
        for(int l=low;l<up+1;l++)
        {
            arr[l]=b[l];
        }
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
        mergeSort(arr,0,n-1);
        System.out.println("sorted array is:");
        for(int i=0;i<n;i++)
        {
            System.out.println(arr[i]);
        }
    }
}

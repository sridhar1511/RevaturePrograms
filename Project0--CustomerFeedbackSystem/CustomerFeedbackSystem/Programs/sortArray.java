package Com.Rev.Programs;

public class sortArray {
    public static void main (String[] args) {
        int arr[]={10,50,55,32,30};
        for(int j=0;j<arr.length-1;j++){
            for(int i=0;i<=arr.length-2;i++)
            {
                if(arr[i]>arr[i+1])
                {
                    int temp=arr[i];
                    arr[i]=arr[i+1];
                    arr[i+1]=temp;
                }
            }
        }
        for(int a:arr)
        {
            System.out.println(a);
        }

    }
}

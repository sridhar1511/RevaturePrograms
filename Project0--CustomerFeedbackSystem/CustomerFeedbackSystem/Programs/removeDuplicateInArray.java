package Com.Rev.Programs;

public class removeDuplicateInArray {
    public static void main(String[] args) {
        int arr[]={10,20,10,30,20,50};
        int temp[]=new int[arr.length-1];
        //sort the array
        for(int i=0;i<arr.length-1;i++)
        {
            for (int j=i+1;j<arr.length-1;j++)
                {
                if(arr[j]>arr[j+1])
                {
                    int emp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=emp;
                }
                }
        }
        //remove dupilcate
       int g=0;
        for(int i=0;i<arr.length-1;i++)
        {
            if(arr[i]!=arr[i+1])
            {
                temp[g]=arr[i];
                g++;
            }
        }
        temp[g]=arr[arr.length-1];
        for(int i=0;i<temp.length-1;i++)
        {
            System.out.print(temp[i]+" ");
        }
    }
}

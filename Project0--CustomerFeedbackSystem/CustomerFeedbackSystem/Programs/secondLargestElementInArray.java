package Com.Rev.Programs;

public class secondLargestElementInArray {
    public static void main(String[] args) {
        int arr[]={10,20,30,40,40,30,45,50,20};
        int maxele=0;
        int secondmax=0;
        for(int i=0;i<arr.length-1;i++)
        {
            if(arr[i]>maxele)
            {
                secondmax=maxele;
                maxele=arr[i];
            }

        }
        System.out.println("The Second Max Element Is --"+secondmax);
    }
}

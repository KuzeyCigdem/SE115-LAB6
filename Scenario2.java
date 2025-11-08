import java.util.Random;

public class Scenario2 {
    public static int [] rotatedArray(int[] arr){
         int[]newArr=new int[arr.length];
         newArr[0]=arr[arr.length-1];
         for(int i=0;i<arr.length-1;i++){
             newArr[i+1]=arr[i];
         }
         return newArr;
    }

    public static int[] createRandomArray(int minSize,int maxSize,int maxValue ) {
        Random rn=new Random();
        int size=rn.nextInt(minSize-1,maxSize);
        int[] rn_array=new int[size];
        for(int i=0;i< rn_array.length;i++){
            rn_array[i]= rn.nextInt(maxValue);
        }
        return rn_array;
    }
    public static void PrintArray (int[] arr){
        System.out.print("{");
        for(int i=0;i< arr.length;i++){
            System.out.print(arr[i]);
            if(i!= arr.length-1){
                System.out.print(",");
            }
            else{
                System.out.print("}");
                System.out.println();
            }
        }
    }
    public static void main(String[] args) {
        int[] arr1=createRandomArray(10,20,100);
        PrintArray(arr1);
        int[] arr2=rotatedArray(arr1);
        PrintArray(arr2);

    }
}

package ARRAY1D.ASSIGNMENT;
public class checkSorted {
    public static void main(String[] args) {
        int[] arr={5,0,-2,7,9,2};
        int flag=0;
        for(int i=0;i<=arr.length;i++){
            flag=0;
            if(arr[i]<arr[i+1]){
                flag=1;
            }
               else {
               break;
            }
        }
            if(flag==1){
                System.out.print("sorted");
            }
            else{
                System.out.print("not sorted");
            }
    }
}

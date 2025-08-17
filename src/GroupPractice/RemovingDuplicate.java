package GroupPractice;
//Given an array 1,2,6,7,4,2,7,3
//  Wap a program to first remove all duplicate data from the array then find the second largest number from it
public class RemovingDuplicate {
    public static void main(String[] args) {
        int[] arr = {1,2,6,7,4,2,7,3};
        int[] dup;
        int[] rem;
        
        try{
//        System.out.println(arr.length);
            for(int i = 1 ; i <= arr.length; i++) {
                if(arr[i] % i ==0)
                    System.out.println(arr[i]);
//                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

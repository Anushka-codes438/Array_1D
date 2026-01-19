import java.util.Scanner;

public class Check_Array_sorted {

    public static void main(String[] args){

            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int[] arr = new int[n];
             boolean flag = false;
            for (int i = 0; i < arr.length; i++) {
                arr[i] = sc.nextInt();
            }

            for(int i =0;i<arr.length-1;i++){
                if(arr[i]<arr[i+1]){
                    flag = true;
                    break;
                }
            }
            if(flag){
                System.out.println("Sorted Array");
            }
            else{
                System.out.println(" Unsorted Array");
            }
        }
    }


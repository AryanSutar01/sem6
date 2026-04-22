import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arraySize;
        System.out.print("Enter the size of the array = ");
        arraySize = sc.nextInt();

        int[] inputArray = new int[arraySize];
        for(int i = 0; i < arraySize; i++) {
            System.out.print("Enter " + (i+1) + "th element : ");
            inputArray[i] = sc.nextInt();
        }

        int userChoice;
        System.out.print("\nChoose the searching algorithm \n1. Linear Search \n2. Binary Search\nYour input = ");
        userChoice = sc.nextInt();

        int target;
        if(userChoice == 1) {
            System.out.println("Enter the element that you want to search : ");
            target = sc.nextInt();

            int ans = linearSearch(inputArray, target);

            if(ans == -1) {
                System.out.print("Target not present in the array");
            } else {
                System.out.println("Element found at index " + ans);
            }
        } else if (userChoice == 2) {
            System.out.print("Enter the element that you want to search : ");
            target = sc.nextInt();

            int ans = binarySearch(inputArray, target);

            if(ans == -1) {
                System.out.println("Target not present in the array");
            } else {
                System.out.println("Element found at index " + ans);
            }
        } else {
            System.out.println("Wrong Choice select from the given choices!");
        }

    }

    static int linearSearch(int[] inputArray,int target) {

        for(int i = 0; i < inputArray.length; i++) {
            if(inputArray[i] == target) {
                return i;
            }
        }
        return -1;
    }

    static int binarySearch(int[] inputArray, int target) {

        Arrays.sort(inputArray);
        int left = 0;
        int right = inputArray.length-1;

        while(left <= right) {
            int mid = (left + right) / 2;

            if(inputArray[mid] == target) {
                return mid;
            } else if(inputArray[mid] < target){
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }
}

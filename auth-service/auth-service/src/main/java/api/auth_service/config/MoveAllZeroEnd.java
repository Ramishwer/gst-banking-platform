package api.auth_service.config;


public class MoveAllZeroEnd {

    public static void main(String[] args) {

        int[] arr = {10, 5, 20, 8, 20};
        
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        System.out.println(largest);
        System.out.println(secondLargest);


        for(int num: arr) {
            if(num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num!= largest) {
                secondLargest = num;
            }
        }

        System.out.println("SeconfLargwst :" + secondLargest);
    }
}

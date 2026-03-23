public class FindLargestElement {
    public static void main(String[] args) {
        int [] arr ={3,2,6,7,10,24,54};
        int max = arr[0];

        for (int num:arr){
            if (num > max) {
                max = num;
            }
        }
        System.out.println(max);
    }
}

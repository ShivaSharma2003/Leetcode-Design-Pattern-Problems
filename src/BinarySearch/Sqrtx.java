package BinarySearch;

public class Sqrtx {

    static int sqrtx(int x){
        int left = 1;
        int right = x / 2;
        int answer = 0;

        if(x < 2){
            answer = x;
        }

        while(left <= right){
            int mid = (left + right) / 2;
            long square = (long) mid*mid;
            if(square == x){
                return mid;
            }else if(square < x){
                answer = mid;
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
        return answer;
    }

    public static void main(String[] args){
        int x= 8;
        System.out.println(sqrtx(x));
    }
}

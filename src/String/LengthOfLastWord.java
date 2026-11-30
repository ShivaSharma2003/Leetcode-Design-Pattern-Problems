package String;

public class LengthOfLastWord {

    static int lengthOfLastWord(String str){
        int length = 0;
        int right = str.length() -1;
        while(right >= 0 && str.charAt(right) == ' '){
            right--;
        }

        while(right >= 0 && str.charAt(right) != ' '){
            length++;
            right--;
        }
        return length;
    }

    public static void main(String[] args){
        String str = "Hello World thi is me  ";
        System.out.println(lengthOfLastWord(str));
    }
}

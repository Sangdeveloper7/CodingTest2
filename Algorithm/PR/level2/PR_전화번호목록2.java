package PR.level2;

import java.util.Arrays;

public class PR_전화번호목록2 {

    /*
    * 1. ~로 시작하는 것 메소드 String배열.startsWith(String 또 다른 배열)
    * 2.
    * */
    public static boolean solution(String[] phone_book) {
        Arrays.sort(phone_book);

        for(int i = 0; i < phone_book.length-1; i++){
            if(phone_book[i+1].startsWith(phone_book[i]))
                return false;
        }
        return true;
    }

    public static void main(String[] args){
        String[] arr1 = {"119", "97674223", "1195524421"};
        String[] arr2 = {"123","456","789"};
        System.out.println(solution(arr1));
    }
}

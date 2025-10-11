package PR.level2;

import java.util.HashMap;

public class PR_의상 {


    public static int solution(String[][] clothes) {
        int answer = 1;

        HashMap<String, Integer> map = new HashMap<>();

        for(int i = 0; i < clothes.length; i++){
//            if(!map.containsKey(clothes[i][0])){
//                map.put(clothes[i][0], 1);
//            }
            map.put(clothes[i][0], map.getOrDefault(clothes[i][0], 0) + 1);
        }



        return answer;
    }

    public static void main(String[] args){
        String[][] clothes1 = {
                {"yellow_hat", "headgear"},
                {"blue_sunglasses", "eyewear"},
                {"green_turban", "headgear"}
        };
        String[][] clothes2 = {
                {"crow_mask", "face"},
                {"blue_sunglasses", "face"},
                {"smoky_makeup", "face"}
        };

        System.out.println(solution(clothes1));
    }
}

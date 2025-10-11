package PR.level1;

import java.util.Arrays;
import java.util.HashMap;

public class PR_완주하지못한선수2 {
    /*
    * Hash 특성 묻는 문제
    * Hash 특징
    * 1. key & value
    * 2. key가 중복되지 않아야 함
    * 3. 시간 복잡도는 O(1)
    *
    *
    * 최대한 간단하게 풀어보자
    * 1. Hashmap이용해보기
    * */

    public static String solution(String[] participant, String[] completion) {
        HashMap<String, Integer> map = new HashMap<>();

        for(String s : participant){
            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        for(String s : completion){
            map.put(s, map.getOrDefault(s, 0) - 1);
        }

        for(String key : map.keySet()){
            if(map.get(key) != 0)
                return key;
        }
        return null;
    }

    public static void main(String[] args){
        String[] participant1 = {"leo", "kiki", "eden"};
        String[] participant2 = {"marina", "josipa", "nikola", "vinko", "filipa"};
        String[] participant3 = {"mislav", "stanko", "mislav", "ana"};

        String[] completion1 = {"eden", "kiki"};
        String[] completion2 = {"josipa", "filipa", "marina", "nikola"};
        String[] completion3 = {"stanko", "ana", "mislav"};

        String answer = solution(participant1, completion1);
        System.out.print(answer);

    }

}

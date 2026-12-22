import java.util.*;

class Solution {
    
    public int solution(String[] lines) {
        
        int n = lines.length;
        int[] start = new int[n];
        int[] end = new int[n];

        for (int i = 0; i < n; i++) {
            String[] parts = lines[i].split(" ");
            String[] time = parts[1].split(":");

            end[i] = Integer.parseInt(time[0]) * 3_600_000
                   + Integer.parseInt(time[1]) * 60_000
                   + toMillis(time[2]);

            int duration = toMillis(parts[2].replace("s", ""));
            start[i] = end[i] - duration + 1;
        }

        int answer = 0;
        
        for (int i = 0; i < n; i++) {
           
            int windowEnd = end[i] + 999;
            int count = 0;
           
            for (int j = i; j < n; j++) {
                if (start[j] <= windowEnd) count++;
            }
            
            answer = Math.max(answer, count);
        }
        return answer;
    }

    private int toMillis(String seconds) {
        return (int) Math.round(Double.parseDouble(seconds) * 1000);
    }
}
import java.util.*;

class Solution {
    public String solution(int n, int t, int m, String[] timetable) {
      
        // 셔틀 버스 
        // n = 운행 횟수, t = 분 , m = 최대 탑승 인원 
        // 콘 -> 같은 시각에 도착한 인원 있을 시 그 인원들 중 꼴지로 탑승 
        // 콘이 셔틀을 타고 사무실로 갈 수 있는 제일 늦은 도착 시각 
        // 9:00부터 n회 t분 간격 
        
        // 셔틀이 운영되는 최대 늦은 시간에 콘이 탑승해서 사무실로 가야됨 
        // 예제 3번 
        // -> 운행 두 번, 간격 1분 , 즉, 9시 한 번, 9시 1분 한 번, 최대 탑승 2명 
        // -> 현재 대기 인원 9시에 4명, -> 쿤까지 하면 5명 
        // -> 콘은 같은 도착인원 시 가장 늦게 탑승하므로 9시에 도착하면 최종 셔틀도 못탐
        // -> 가장 일찍와야 됨.
        int[] times = new int[timetable.length];
        for (int i = 0; i < timetable.length; i++) {
            String[] s = timetable[i].split(":");
            times[i] = Integer.parseInt(s[0]) * 60 + Integer.parseInt(s[1]);
        }
        Arrays.sort(times);
        
        // 9:00 시작
        //int busTime = 9*60;
        
        int idx = 0;
        int answer = 0;
        
        for(int i=0;i<n;i++){
            int busTime =9*60+i*t;
            
            //현재 탑승객
            int count = 0;
            
            while(idx<times.length&&times[idx]<=busTime&&count<m){
                count++;
                idx++;
            }
            
            if(i==n-1){
                if(count<m){
                    answer = busTime;
                    
                }else{
                    answer = times[idx-1]-1;
                }
            }
        }
      
      
        
        return String.format("%02d:%02d",answer/60,answer%60);
    }
}
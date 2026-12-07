import java.util.*;

class Solution {
    
    static int[] discount = {10,20,30,40};
    static int[][] users;
    static int[] emoticons;
    static int max_sales_amount =-1;
    static int max_accesions = -1;
    
    public int[] solution(int[][] users, int[] emoticons) {
        int[] answer = new int[2];
        this.users = users;
        this.emoticons = emoticons;
        
        int[] visited = new int[emoticons.length];
        dfs(0,visited);
        
        answer[0] = max_accesions;
        answer[1] =  max_sales_amount;
        
        return answer;
    }
    
    public static void dfs(int cnt,int[] visited){
        
        // 모든 이모티콘의 할인율을 책정했을 뗴
        if(cnt == emoticons.length){
            
            int pay = 0;
            int accesions=0;
            
            for(int i=0;i<users.length;i++){
                int percent = users[i][0];
                int max = users[i][1];
                
                int sum = 0;
                for(int j = 0;j<visited.length;j++){
                    
                    // 할인율이 만족하지 않았을 떼
                    if(visited[j]<percent) continue;
                    
                    sum +=((100-visited[j])*emoticons[j])/100;
                }
                
                // 구매한 이모티콘의 비용이 넘었을 떄
                if(sum>=max){
                    //가입
                  accesions +=1;  
                } else{
                    //판매액 누적
                    pay +=sum;    
                }
                
            }
            
            // 가입자 수가 동일하면 
            if(max_accesions == accesions){
                // 판매액 비교 
                if(max_sales_amount<pay){
                    max_sales_amount =pay;
                }
            }else if(max_accesions<accesions){
                max_accesions = accesions;
                max_sales_amount = pay;
            }
            
            return ;
        }
        
        for(int i=0;i<discount.length;i++){
            visited[cnt] = discount[i];
            dfs(cnt+1, visited);
            
        }
    }
}
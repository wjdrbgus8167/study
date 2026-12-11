import java.util.*;

class Solution {
    public int solution(int[][] board, int[] moves) {
        int answer = 0;
        
        Stack<Integer> bag = new Stack<>();
        
        int n = board.length;
        
        for(int i=0;i<moves.length;i++){
            
            int num = moves[i]-1;
            int cnt = 0;
            
            while(true){
                if(cnt==n) break;
                
                if(board[cnt][num]!=0){
                    bag.add(board[cnt][num]);
                    board[cnt][num] =0;
                    break;
                }else{
                    cnt++;
                }
            }
            
            if(!bag.isEmpty()&&bag.size()>=2){
                int doll1 = bag.pop();
                int doll2 = bag.pop();
                
                if(doll1!=doll2){
                    bag.add(doll2);
                    bag.add(doll1);
                }else{
                 answer +=2;     
                }
               
            }
            
        }
        
        
        
        return answer;
    }
}
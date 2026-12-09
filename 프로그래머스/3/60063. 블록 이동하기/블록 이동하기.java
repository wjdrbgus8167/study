import java.util.*;

class Solution {
    
    static int[] dx = {1,0,-1,0};
    static int[] dy = {0,1,0,-1};
    
    static int[][] board;
    static int answer=Integer.MAX_VALUE;
    static int n;
    
    public int solution(int[][] board) {
        
        this.board = board;
        n = board.length;
        
        int result = bfs(0,0,0,1);
        
        return result;
    }
    
    public static int bfs(int x1,int y1,int x2,int y2){
       
        
        ArrayDeque<int[]> que = new ArrayDeque<>();
        boolean[][][][] visited= new boolean[n][n][n][n];
        
        visited[x1][y1][x2][y2] = true;
        visited[x2][y2][x1][y1] = true;
        
        que.add(new int[]{x1,y1,x2,y2,0});
        
        while(!que.isEmpty()){
            
            int[] cur = que.poll();
            
            int r1 = cur[0];
            int c1 = cur[1];
            int r2 = cur[2];
            int c2 = cur[3];
            int d = cur[4];
            
            if(isArrive(r1,c1)||isArrive(r2,c2)){
                
                return d;
            }
            
            for(int i=0;i<4;i++){
                int nr1 = r1+dx[i];
                int nc1 = c1+dy[i];
                int nr2 = r2+dx[i];
                int nc2 = c2+dy[i];
                
                add(que,visited,nr1,nc1,nr2,nc2,d+1);
            }
           
            if(r1==r2){
                
                for(int dr:new int[]{-1,1}){
                    if(canMove(r1+dr,c1)&&canMove(r2+dr,c2)){
                        add(que,visited,r1,c1,r1+dr,c1,d+1);
                        add(que,visited,r2,c2,r2+dr,c2,d+1);
                    }
                }
            }else{
                for(int dc:new int[]{-1,1}){
                    if(canMove(r1,c1+dc)&&canMove(r2,c2+dc)){
                        add(que,visited,r1,c1,r1,c1+dc,d+1);
                        add(que,visited,r2,c2,r2,c2+dc,d+1);
                    }
                }
            }
            
                  
        }
        
        return 0;
    }
      
    static void add(ArrayDeque<int[]> que, boolean[][][][] visited,
                    int r1, int c1, int r2, int c2, int d) {
        
        if (!canMove(r1, c1) || !canMove(r2, c2)) return;
        
        if (visited[r1][c1][r2][c2]) return;
        
        visited[r1][c1][r2][c2] = true;
        visited[r2][c2][r1][c1] = true;
        
        que.add(new int[]{r1, c1, r2, c2, d});
    }
    
    public static boolean isArrive(int x,int y){
        return (x==n-1)&&(y==n-1);
    }
    public static boolean canMove(int x,int y){
        return x>=0&&x<n&&y>=0&&y<n&&board[x][y]==0;
    }
}
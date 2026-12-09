import java.util.*;

class Solution {
    
    static int[] dr = {1,0,-1,0};
    static int[] dc = {0,1,0,-1};
    
    static int[][] board ;
    static List<int[]>[] pos ;
    static List<Integer>types ;
    static boolean[] used;
    static int answer = Integer.MAX_VALUE;
    
    public int solution(int[][] board, int r, int c) {
        
        this.board = board;
        pos = new List[7];
        
        for(int i=0;i<7;i++) pos[i] = new ArrayList<>();
        
        for(int i=0;i<4;i++){
            
            for(int j=0;j<4;j++){
                
                if(board[i][j]!=0){
                    pos[board[i][j]].add(new int[]{i,j});
                }
            }
        }
        
        // 카드 종류 
        types = new ArrayList<>();
        
        // 카드 종류 저장
        for(int i=1;i<=6;i++){
            
            if(!pos[i].isEmpty()) types.add(i);
        }
        
        used = new boolean[types.size()];
        
        dfs(0,r,c,0);
    
        return answer;
    }
    
    public static void dfs(int cnt,int r,int c,int sum){
        
        // 모든 카드를 뒤집었다면
        if(cnt==types.size()){
            
            answer = Math.min(answer,sum);
            return ;
        }
        
        for(int i=0;i<types.size();i++){
            
            if(used[i]) continue;
            
            used[i] = true;
            int num = types.get(i);
            int[] a = pos[num].get(0);
            int[] b = pos[num].get(1);
            
            // 뒤집을 카드 순서 -> 2가지 모두 탐색
            int cost1 = bfs(r,c,a[0],a[1])+bfs(a[0],a[1],b[0],b[1])+2;
            int cost2 = bfs(r,c,b[0],b[1])+bfs(b[0],b[1],a[0],a[1])+2;
            
            // 뒤집은 카드 0으로 초기화 
            board[a[0]][a[1]] = 0;
            board[b[0]][b[1]] = 0;
            
            // 다음 카드 
            dfs(cnt+1, b[0],b[1], sum+cost1);
            dfs(cnt+1, a[0],a[1], sum+cost2);
            
            // board 초기화 
            board[a[0]][a[1]] = num;
            board[b[0]][b[1]] = num;
            
            used[i] = false;
            
        }
        
        return;
    }
    public static int bfs(int sr,int sc,int er,int ec){
        
        if(sr==er&&sc==ec) return 0;
        
        
        ArrayDeque<int[]> que = new ArrayDeque<>();
        
        boolean[][] visited = new boolean[4][4];
        que.add(new int[]{sr,sc,0});
        visited[sr][sc] = true;
        
        while(!que.isEmpty()){
            
            int[] cur = que.poll();
            int x = cur[0];
            int y = cur[1];
            int d = cur[2];
            
            if(x==er&&y==ec) return d;
            
            for(int i=0;i<4;i++){
                
                int nr = x+dr[i];
                int nc = y+dc[i];
                
                if(inRange(nr,nc)&&!visited[nr][nc]){
                    visited[nr][nc] = true;
                    que.add(new int[]{nr,nc,d+1});
                }
                
                int[] p = ctrlMove(x,y,i);
                
                if(inRange(p[0],p[1])&&!visited[p[0]][p[1]]){
                    visited[p[0]][p[1]] =  true;
                    que.add(new int[]{p[0],p[1],d+1});
                }
                
            }
        }
        
        return 0;
        
    }
    
    // ctrl + 방향키 
    public static int[] ctrlMove(int r,int c,int i){
        int nx = r;
        int ny = c;
        
        while(true){
            
            int tx = nx+dr[i];
            int ty = ny+dc[i];
            
            // board 범위 밖이면 -> 끝
            if(!inRange(tx,ty)) break;
            
            nx = tx;
            ny = ty;
            
            // 다음 카드가 0이 아니면 -> 즉, 다른 카드이면 stop
            if(board[nx][ny]!=0) break;
            
        }
        
        return new int[]{nx,ny};
        
        
    }
    public static boolean inRange(int x,int y){
        
        return x>=0&&x<4&&y>=0&&y<4;
            
    }
    
}
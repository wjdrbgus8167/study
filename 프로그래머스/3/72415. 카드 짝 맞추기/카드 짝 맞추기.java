import java.util.*;

class Solution {
    
    static int[] dx= {1,0,-1,0};
    static int[] dy= {0,1,0,-1};
    
    static List<int[]>[] pos;
    static boolean[] used;
    static List<Integer> types;
    static int[][] board;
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
        
        types = new ArrayList<>();
        
        for(int i=1;i<=6;i++){
            if(!pos[i].isEmpty()) types.add(i);
        }
        
        used = new boolean[types.size()];
        
        dfs(0,r,c,0);
        
        return answer;
    }
    
    static void dfs(int cnt, int r,int c,int sum){
        
        if(cnt==types.size()){
            
            answer = Math.min(answer, sum);
            return ;
        }
        
        for(int i=0;i<types.size();i++){
            
            if(used[i]) continue;
            
            used[i]=true;
            
            int num = types.get(i);
            int[] a = pos[num].get(0);
            int[] b = pos[num].get(1);
            
            int cost1 = bfs(r,c,a[0],a[1]) + bfs(a[0],a[1],b[0],b[1])+2;
            int cost2 = bfs(r,c,b[0],b[1]) + bfs(b[0],b[1],a[0],a[1])+2;
            
            board[a[0]][a[1]] = 0;
            board[b[0]][b[1]] = 0;
            
            dfs(cnt+1, b[0],b[1],sum+cost1);
            dfs(cnt+1, a[0],a[1],sum+cost2);
            
            board[a[0]][a[1]] = num;
            board[b[0]][b[1]] = num;
            
            used[i] = false;
            
        }
        
    }
    static int bfs(int sr,int sc,int er,int ec){
        
        if(sr==er&&sc==ec) return 0;
        
        ArrayDeque<int[]> que = new ArrayDeque<>();
        boolean[][] visited = new boolean[4][4];
        
        visited[sr][sc] = true;
        
        que.add(new int[]{sr,sc,0});
        
        while(!que.isEmpty()){
            
            int[] cur = que.poll();
            
            int x= cur[0];
            int y = cur[1];
            int depth = cur[2];
            
            if(x==er&&y==ec) return depth;
            
            for(int i=0;i<4;i++){
                
                int nr = x + dx[i];
                int nc = y + dy[i];
                
                if(inRange(nr,nc)&&!visited[nr][nc]){
                    visited[nr][nc] =true;
                    que.add(new int[]{nr,nc,depth+1});
                   
                }
                
                
                int[] p= ctrlMove(x,y,i);
                
                if(!visited[p[0]][p[1]]){
                    visited[p[0]][p[1]] = true;
                    que.add(new int[]{p[0],p[1],depth+1});
                }
            }
        }
        
        return 0;
        
    }
    
    public static int[] ctrlMove(int x,int y, int k){
        int nx =x;
        int ny =y;
        
        while(true){
            int tx = nx+dx[k];
            int ty = ny+dy[k];
            
            if(!inRange(tx,ty)) break;
            
            nx = tx;
            ny = ty;
            
            if(board[nx][ny]!=0)break;
            
        }
        
        return new int[]{nx,ny};
    }
    public static boolean inRange(int x,int y){
        
        return x>=0&&x<4&&y>=0&&y<4;
    }
}
import java.io.*;
import java.util.*;

class Main{
    
    static int n,m;
    static char[][] map;
    static int[] dx = {1,0,-1,0};
    static int[] dy = {0,1,0,-1};
    
    public static void main(String args[])throws IOException{
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
       
        
        map = new char[n][m];
        
        for(int i=0;i<n;i++){
            String s = br.readLine();
            for(int j=0;j<m;j++){
               map[i][j] = s.charAt(j);
            }
        }
      
        
        int distance = Integer.MIN_VALUE;
        
        
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(map[i][j]=='L'){                  
                    distance = Math.max(distance,bfs(i,j));  
                } 
            }
        }
        
        System.out.println(distance);        
        
    }
    
    public static int bfs(int x,int y){
        ArrayDeque<int[]> que = new ArrayDeque<>();
        boolean[][] visited = new boolean[n][m];
        visited[x][y] = true;
        que.add(new int[]{x,y,0});
        
        int distance = 0;
        
        while(!que.isEmpty()){
            
            int[] now = que.poll();
            int r = now[0];
            int c = now[1];
            int d = now[2];
            
            distance = Math.max(distance,d);
            
            for(int i=0;i<4;i++){
                int nr = dx[i]+r;
                int nc = dy[i]+c;

                if(!inRange(nr,nc)) continue;
                if(visited[nr][nc]||map[nr][nc]=='W') continue;

                visited[nr][nc] = true;
                que.add(new int[]{nr,nc,d+1});
            }
        }
        
        
        return distance;
    }
    
    public static boolean inRange(int x,int y){
       return x>=0&&x<n&&y>=0&&y<m;
    }
}
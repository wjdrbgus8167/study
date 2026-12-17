import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

class Main{

    static int[] dx = {1,0,-1,0};
    static int[] dy = {0,1,0,-1};

    static List<int[]> list;
    static List<int[]> space;
    ;
    static int n,m;
    static int result = Integer.MIN_VALUE;

    public static void main(String[] args)throws IOException{
        BufferedReader br=  new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st=  new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        int[][]board = new int[n][m];
        list = new ArrayList<>();
        space = new ArrayList<>();

        for(int i=0;i<n;i++){
            st = new StringTokenizer(br.readLine());

            for(int j=0;j<m;j++){
                board[i][j] = Integer.parseInt(st.nextToken());

                if(board[i][j]==2){
                    list.add(new int[]{i,j});
                }else if(board[i][j]==0) space.add(new int[]{i,j});
            }
        }

        dfs(board,0,0);

        System.out.println(result);

    }
    public static void dfs(int[][]board,int start,int cnt){

        if(cnt==3){
            List<int[]> changed = new ArrayList<>();   

            for (int[] v : list) spread(board, v[0], v[1], changed);

            result = Math.max(result, calculate(board));

            for (int[] p : changed) board[p[0]][p[1]] = 0;

            return ;
        }


        for(int i=start;i<space.size();i++){
            int[] p = space.get(i);
            board[p[0]][p[1]] =1;

            dfs(board,i+1,cnt+1);
            board[p[0]][p[1]] = 0;
        }

    }

    public static void spread(int[][] map,int x,int y,List<int[]> changed){
       for(int i=0;i<4;i++){
           int nx = x + dx[i];
           int ny = y + dy[i];

           if(inRange(nx,ny)&&map[nx][ny]==0){
               map[nx][ny] =2;
               changed.add(new int[]{nx,ny});
               spread(map,nx,ny,changed);
           }
       }

    }

    public static int calculate(int[][] map){
        int cnt= 0;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(map[i][j]==0) cnt++;
            }
        }
        return cnt;
    }
    public static boolean inRange(int x,int y){

        return x>=0&&x<n&&y>=0&&y<m;
    }


}
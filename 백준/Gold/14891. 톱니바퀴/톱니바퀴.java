/*
10101111
01111101
11001110
00000010
2
3 -1
1 1
*/
import java.io.*;
import java.util.*;
class Main{
    
    static int[][] wheel = new int[4][8];
    static int[] top = new int[4];
    static boolean[] visited = new boolean[4];
    
    public static void main(String[] args)throws IOException{
        
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        for(int i=0;i<4;i++){
            String s = br.readLine();
            
            for(int j=0;j<8;j++){
                wheel[i][j] = s.charAt(j)-'0';
            }
        }
        
        int cnt = Integer.parseInt(br.readLine());
        
        StringTokenizer st;
       
        
        for(int i=0;i<cnt;i++){
            st = new StringTokenizer(br.readLine());

            
            int num = Integer.parseInt(st.nextToken())-1;
            int dir = Integer.parseInt(st.nextToken());
            Arrays.fill(visited, false);
           
            turn(num,dir);
        }
                
        int score =0;
        
        for (int i = 0; i < 4; i++) if (wheel[i][top[i]] == 1) score += 1<<i;
        
        System.out.println(score);
    }
    
    public static void turn(int n,int dir){
        visited[n] = true;
        
         if (n > 0 && !visited[n-1]
            && wheel[n][(top[n]+6)%8] != wheel[n-1][(top[n-1]+2)%8])
        turn(n-1, -dir);

        if (n < 3 && !visited[n+1]
            && wheel[n][(top[n]+2)%8] != wheel[n+1][(top[n+1]+6)%8])
            turn(n+1, -dir);
        
         top[n] = (top[n] + (dir == 1 ? 7 : 1)) % 8;
        return ;
    }
   
    
}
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
    static boolean[] visited =new boolean[4];
    static int[] turn = new int[4];
    
    public static void main(String[] args)throws IOException{
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        
        for(int i=0;i<4;i++){
            String s = br.readLine();    
            for(int j=0;j<8;j++){
                wheel[i][j] = s.charAt(j)-'0';
            }
        }
        
        int cnt = Integer.parseInt(br.readLine());
        
        StringTokenizer st;
        
        for(int i=0;i<cnt;i++){
            st=  new StringTokenizer(br.readLine());
            
            int num = Integer.parseInt(st.nextToken())-1;
            int dir = Integer.parseInt(st.nextToken());
            Arrays.fill(visited,false);
            
            rotate(num,dir);
        }
        
        int score = 0;
        
        for(int i=0;i<4;i++) score += wheel[i][turn[i]]<<i;
        
        System.out.println(score);
        
    }
    
    public static void rotate(int num, int dir){
       visited[num] = true;

        
        if(num>0&&!visited[num-1]){
            
            if(wheel[num][(turn[num]+6)%8]!=wheel[num-1][(turn[num-1]+2)%8]){
                rotate(num-1,-dir);
            }
        }
        
        if(num<3&&!visited[num+1]){
            
            if(wheel[num][(turn[num]+2)%8]!=wheel[num+1][(turn[num+1]+6)%8]){
                rotate(num+1,-dir);
            }
        }
        
        turn[num] = dir==1? (turn[num]+7)%8 : (turn[num]+1)%8;
        
        return ; 
        
    }
    
    
}
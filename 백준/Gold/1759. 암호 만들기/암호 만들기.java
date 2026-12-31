/*
4 6
a t c i s w
a e i o u
*/

import java.util.*;
import java.io.*;

class Main{
    
    static int n,m;
    static ArrayList<Character> list;
    static StringBuilder sb = new StringBuilder();
    
    public static void main(String[] args)throws IOException{
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st= new StringTokenizer(br.readLine());
        
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        
        list = new ArrayList<>();
        st = new StringTokenizer(br.readLine());
        
        for(int i=0;i<m;i++){
            char c = st.nextToken().charAt(0);
            list.add(c);
        }
        
        Collections.sort(list);
        
        dfs(0,0,0);
    }
    public static void dfs(int start,int cnt, int v){
        
        if(cnt == n){
            
            int consonant = n -v;
            
            if(consonant>=2&&v>=1) System.out.println(sb.toString());
            return;
        }
        
        
        for(int i=start;i<m;i++){
            sb.append(list.get(i));
            dfs(i+1,cnt+1,v+(check(list.get(i)) ? 1 :0));
            sb.deleteCharAt(sb.length()-1);
            
        }
    }
    
    public static boolean check(char c){
        return c=='a'||c=='e'||c=='i'||c=='o'||c=='u';
    }
}
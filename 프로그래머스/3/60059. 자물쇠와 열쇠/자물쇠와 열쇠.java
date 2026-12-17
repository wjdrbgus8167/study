import java.util.*;

class Solution {
    
    public boolean solution(int[][] key, int[][] lock) {
        int m = key.length;
        int n = lock.length;
        
        List<int[]> holes = new ArrayList<>();
        
        for(int i=0;i<n;i++){
            
            for(int j=0;j<n;j++){
                if(lock[i][j]==0) holes.add(new int[]{i,j});
            }
        }
        
        
        if(holes.isEmpty()) return true;
        
        for(int r=0;r<4;r++){
            key = rotate(key);
            
            List<int[]> bumps = new ArrayList<>();
            
            for(int i=0;i<m;i++){
                for(int j=0;j<m;j++){
                    if(key[i][j]==1) bumps.add(new int[]{i,j});
                }
            }
            
            // m-1+dx = 0, dx =n-1;
            for(int dx = -(m-1);dx<=n-1;dx++){
                
                for(int dy = -(m-1);dy<=n-1;dy++){
                    if(match(bumps,lock,holes.size(),dx,dy,n)) return true;
                }
            }
        }
        
        return false;
    }
    public static boolean match(List<int[]>bumps, int[][] lock,int holesCnt,
                               int dx,int dy, int n){
        int filled = 0;
        
        for(int[] b : bumps){
            int x = b[0]+dx;
            int y = b[1]+dy;
            
            if(!inRange(x,y,n)) continue;
            if(lock[x][y]==1) return false;
            
            filled++;
        }
        
        return filled ==holesCnt;
    }
    
    public static int[][] rotate(int[][] a){
        int m = a.length;
        
        int[][] res = new int[m][m];
        
        for(int i=0;i<m;i++){
            for(int j=0;j<m;j++){
                res[j][m-1-i] = a[i][j]; 
            }
        }
        
        return res;
    }
    
    public static boolean inRange(int x,int y , int n){
        return x>=0&&x<n&&y>=0&&y<n;
    }

}
import java.util.*;

class Solution {
       static boolean[][] pillar;
        static boolean[][] girder;
        static int n;
   
    public int[][] solution(int n, int[][] build_frame) {
        int[][] answer = {};
        this.n = n;

        pillar = new boolean[n+2][n+2];
        girder = new boolean[n+2][n+2];

        // 기둥 규칙
        // 바닥(x)에서만 가능, 보의 한 쪽 끝 위, 다른 기둥 위

        // 보 규칙
        // 한 쪽 끝 부분이 기둥 위, 양 쪽 끝 부분이 다른 보와 연결

        // x,y,a,b
        // a=0 기둥, a=1 보
        // b=0 삭제, b=1 설치

        for(int i=0;i<build_frame.length;i++) {
            int x = build_frame[i][0];
            int y = build_frame[i][1];
            int a = build_frame[i][2];
            int b = build_frame[i][3];

            if (b == 1) {
                set(x, y, a, true);
                if (!isValid()) set(x, y, a, false);
            } else {
                set(x, y, a, false);
                if (!isValid()) set(x, y, a, true);
            }


        }

       List<int[]> list = new ArrayList<>();
        for (int x = 0; x <= n; x++) {
            for (int y = 0; y <= n; y++) {
                if (pillar[x][y]) list.add(new int[]{x, y, 0});
                if (girder[x][y]) list.add(new int[]{x, y, 1});
            }
        }
        
        return list.toArray(new int[0][]);

       
    }

    static void set(int x,int y,int a, boolean v){
        if(a==0) pillar[x][y] = v;
        else girder[x][y]=v;
    }

    static boolean isValid(){
        for(int x=0;x<=n;x++){

            for(int y=0;y<=n;y++){
                if(pillar[x][y]){
                    boolean ok = (y==0)|| pillar[x][y-1]||girder[x][y]||(x>0&&girder[x-1][y]);

                    if(!ok) return false;
                }

                if(girder[x][y]){
                    boolean ok = (y>0&&pillar[x][y-1])||(y>0&&pillar[x+1][y-1])
                            || (x>0&& girder[x-1][y]&&girder[x+1][y]);

                    if(!ok) return false;
                }
            }
        }

        return true;
}
}
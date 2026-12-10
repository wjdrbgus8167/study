import java.util.*;

class Solution {
    public int solution(String dartResult) {
         double answer = 0;

        StringBuilder sb = new StringBuilder();

        int start=0;
        double[] result = new double[3];
        int cnt=0;

        for(int i=0;i<dartResult.length();i++){
            char a = dartResult.charAt(i);

            if(a>='0'&&a<='9'){
                sb.append(a);
            }else{

                if(a=='S'){
                    int num = Integer.parseInt(sb.toString());
                    result[cnt]= Math.pow(num,1);
                    cnt++;
                }else if(a=='D'){
                    int num = Integer.parseInt(sb.toString());
                    result[cnt] =Math.pow(num,2);
                    cnt++;
                }else if(a=='T'){
                    int num = Integer.parseInt(sb.toString());
                    result[cnt] = Math.pow(num,3);
                    cnt++;
                }else if(a=='*'){
                    if(cnt==1){
                        result[cnt-1] *=2;
                    }else{
                        result[cnt-1] *=2;
                        result[cnt-2] *=2;
                    }

                }else if(a=='#'){
                    result[cnt-1] *= -1;
                }
                sb = new StringBuilder();
            }


        }

        for(double a :result) answer +=a;

        return (int)answer;
    }
}
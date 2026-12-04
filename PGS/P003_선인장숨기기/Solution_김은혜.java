package PGS.P003_선인장숨기기;

public class Solution_김은혜 {

    // 격자 세로, 가로 | 선인장 구역 세로, 가로 | 빗방울 떨어지는 순서
    // 선인장 구역의 좌상단 좌표 배열 리턴
    public int[] solution(int m, int n, int h, int w, int[][] drops) {
        int[] answer=new int[2];

        int[][] map=new int[m][n];
        for(int i=0; i<drops.length; i++){
            map[drops[i][0]][drops[i][1]]=i+1;
        }

        // 이분 탐색
        int left=0, right=drops.length;
        while(left<=right){
            int mid=(left+right)/2;
            int[][] sum=new int[m+1][n+1];

            // 누적합
            for(int i=1; i<m+1; i++){
                for(int j=1; j<n+1; j++){
                    int time=map[i-1][j-1];
                    int rain=0;
                    if(time>0 && time<=mid){
                        rain=1;
                    }

                    sum[i][j]=rain+sum[i-1][j]+sum[i][j-1]-sum[i-1][j-1];
                }
            }

            // 선인장 구역 찾기
            boolean flag=false;
            for(int i=0; i<=m-h; i++){
                for(int j=0; j<=n-w; j++){
                    int count=sum[i+h][j+w]-sum[i][j+w]-sum[i+h][j]+sum[i][j];

                    if(count==0){
                        answer[0]=i;
                        answer[1]=j;
                        flag=true;
                        break;
                    }
                }

                if(flag) break;
            }

            if(flag){
                left=mid+1;
            } else{
                right=mid-1;
            }
        }

        return answer;
    }
}

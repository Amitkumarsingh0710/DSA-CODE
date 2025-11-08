
import java.util.*;

public class Unique_Paths {

    public static int countPath(int m, int n, int indx1, int indx2,int dp[][]) {
       
        if (indx1 == m - 1 && indx2 == n - 1) {
            return 1;
        }
        if(indx1<m && indx2<n) {if(dp[indx1][indx2] !=-1 ) return dp[indx1][indx2];}
        int r = 0 , d =0;
        if (indx1 < m && indx2 < n) {
             r = countPath(m, n, indx1, indx2 + 1,dp);
             d = countPath(m, n, indx1 + 1, indx2 ,dp);
        }
        if (indx1 < n && !(indx2 < n)) {
             d = countPath(m, n, indx1 + 1, indx2,dp);
        }
        if (!(indx1 < m ) && indx2 < n) {
             r = countPath(m, n, indx1, indx2 + 1,dp);
        }
        if(indx1<m && indx2<n){
            dp[indx1][indx2] = d+r;
        }
        return d+r;
    }

    public static void main(String[] args) {
        int m = 3,n =7;
        int dp[][] = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j = 0;j<n;j++){
                dp[i][j] = -1;
            }
        }
        int ans = countPath(m, n, 0, 0,dp);
        System.out.println("The answer is:" + ans);
    }
}

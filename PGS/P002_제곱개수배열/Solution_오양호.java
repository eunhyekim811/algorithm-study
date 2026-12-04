import java.util.*;

class Solution {
    static long[] prefix;
    static long[] ele_count_prefix;
    
    public long[] solution(int[] arr, long l, long r) {
        
        ele_count_prefix = new long[arr.length]; // 원소 개수 누적합
        prefix = new long[arr.length]; // 누적합
        long e_sum = 0;
        for (int i = 0; i < arr.length; i++) {
            e_sum += arr[i];
            ele_count_prefix[i] = e_sum;
        }
        long p_sum = 0;
        for (int i = 0; i < arr.length; i++) {
            p_sum += (long) arr[i] * arr[i];
            prefix[i] = p_sum;
        }
        
        long len = r-l+1;
        long K = f(arr, r) - f(arr, l-1);
        long C = 0;
        long s = 0;
        long e = len;
        long end = ele_count_prefix[arr.length-1];
        while (e <= end) {
            int i = position(s); int j = position(e-1);
            long m = Math.min(ele_count_prefix[j]-(e-1), ele_count_prefix[i]-s);
            long d = arr[j] - arr[i];
            long ws = f(arr, e) - f(arr, s);
            
            if (d == 0) {
                if (ws == K) C += m;
            } else {
                long x = (K - ws) / d;
                if ((K - ws) % d == 0 && x >= 0 && x < m) C++;
            }

            s += m;
            e += m;
        }
        
        long[] ans = new long[]{K, C};
        
//         System.out.println(Arrays.toString(prefix));
//         System.out.println(f(arr, 5));
        
        
        return ans;
    }
    
    static long f(int[] arr, long idx) {
        int area = findingArea(idx);
        // System.out.println("area: "+area);
        long sum = 0;
        long x = idx;
        if (area > 0) {
            x = idx - ele_count_prefix[area-1];
            sum = prefix[area-1];
        }
        
        sum += arr[area] * x;
        
        return sum;
    }
    
    static int position(long idx){
        for (int i = 0; i < ele_count_prefix.length; i++)
            if (idx < ele_count_prefix[i]) return i;
        return -1;
    }
    
    static int findingArea(long idx){
        for (int i = 0; i < ele_count_prefix.length; i++)
            if (idx <= ele_count_prefix[i]) return i;
        return -1;
    }
}
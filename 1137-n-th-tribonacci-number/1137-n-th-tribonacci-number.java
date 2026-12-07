class Solution {
    public int tribonacci(int n) {
        int first=0;
        int sec=1;
        int third=1;

        if(n==0){
            return 0;
        }
        else if(n==1 || n==2){
            return 1;
        }

        for( int i=0; i<n; i++){
            int d= first + sec + third;

            first = sec;
            sec = third;
            third = d;
        }
        return first;
        
    }
}
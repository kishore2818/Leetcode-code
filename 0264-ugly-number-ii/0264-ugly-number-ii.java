class Solution {
    public int nthUglyNumber(int n) {
        int arr[]=new int[n];
        arr[0]=1;

        int p2=0;
        int p3=0;
        int p5=0;

        for(int i=1;i<n;i++){
            int a=arr[p2]*2;
            int b=arr[p3]*3;
            int c=arr[p5]*5;

            int min=Math.min(a,Math.min(b,c));
            arr[i]=min;

            if(min==a) p2++;
            if(min==b) p3++;
            if(min==c) p5++;
        }
        return arr[n-1];
    }
}
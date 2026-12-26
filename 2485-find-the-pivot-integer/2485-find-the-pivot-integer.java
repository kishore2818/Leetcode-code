class Solution {
    public int pivotInteger(int n) {
        int tot=0;
        for(int i=1;i<=n;i++){
            tot+=i;
        }
        int l=0;
        for(int i=1;i<=n;i++){
            l+=i;

            if(l==tot-l+i) return i;
        }
        return -1;
    }
}
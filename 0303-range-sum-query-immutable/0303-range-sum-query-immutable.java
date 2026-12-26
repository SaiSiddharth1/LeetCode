class NumArray {
    int n;
    int[] seg;
    int[] arr;
    public NumArray(int[] nums) {
        arr = nums.clone();
        n = nums.length;
        seg = new int[n * 4];
        buildSeg(0,0,n - 1);
    }

    void buildSeg(int idx,int l,int h){
        if(l == h){
            seg[idx] = arr[l];
            return;
        }
        int mid = l + (h - l)/2;
        buildSeg(2 * idx + 1 , l , mid);
        buildSeg(2 * idx + 2, mid + 1 , h);
        seg[idx] = seg[2 * idx + 1] + seg[2 * idx + 2];
    }

    void update(int idx,int l,int h,int changeIdx,int val){
        if(l == h){
            seg[idx] = val;
            return;
        }
        int mid = l + (h - l)/2;
        if(mid > changeIdx ) update(2 * idx + 1,l,mid,changeIdx,val);
        else update(2 * idx + 2,mid + 1,h,changeIdx,val);
        seg[idx] = seg[2 * idx + 1] + seg[2 * idx + 2];
    }
    
    int query(int idx,int l,int h,int qs,int qe){
        if(qe < l || qs > h){
            return 0;
        }
        if(l >= qs && h <= qe){
            return seg[idx];
        }
        int mid = l + (h - l)/2;
        int left = query(2 * idx + 1,l,mid,qs,qe);
        int right = query(2 * idx + 2,mid + 1,h,qs,qe);
        return left + right;
    }

    public int sumRange(int left, int right) {
        return query(0,0,n-1,left,right);
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */
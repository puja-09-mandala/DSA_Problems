class Solution {
    public int distributeCandies(int[] candyType) {
        HashSet<Integer>hs=new HashSet<>();
        int res=0;
        for(int i=0;i<candyType.length;i++)
        {
            hs.add(candyType[i]);
        }
        int ans=candyType.length/2;
        if(ans<hs.size())
        {
            res=ans;
        }
        else if(ans==hs.size())
        res=ans;
        else
        {
            res=hs.size();
        }
return res;
    }
}
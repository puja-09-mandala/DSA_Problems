class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
           List<String> list=new ArrayList<>();
     int minn=Integer.MAX_VALUE;
     for(int i=0;i<list1.length;i++)
     {
        for(int j=0;j<list2.length;j++)
        {
            if(list1[i].equals(list2[j]))
            {
            if((i+j)<minn){
                list.clear();
            minn=(i+j);
            list.add(list1[i]);
            }
            else if((i+j)==minn)
            {
                list.add(list1[i]);
            }
            }
        }
     }
    String ans[]=new String[list.size()];
    for(int i=0;i<list.size();i++)
    {
        ans[i]=list.get(i);
    }
    return ans;
    }
}
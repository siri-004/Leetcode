import java.util.*;
class Solution {
    public int minimumSum(int num) {
        int[] ans=new int[2];
        int k=0;
        ArrayList<Integer> list=new ArrayList<>();
        while(num>0){
            list.add(num%10);
            num=num/10;
        }
        Collections.sort(list);
        for(int i=0;i<list.size();i++){
            int min=Integer.MAX_VALUE;
            int max=Integer.MIN_VALUE;
            for(int j=0;j<list.size();j++){
                min=Math.min(list.get(j),min);
                max=Math.max(list.get(j),max);
            }
            ans[k]=min*10+max;
            k++;
            list.remove(Integer.valueOf(max));
            list.remove(Integer.valueOf(min));
        }
        return ans[0]+ans[1];
    }
}
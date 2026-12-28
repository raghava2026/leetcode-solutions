class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int diff[]=new int[n+1];
        for(int i=0;i<n;i++)
        {
            if(lights[i]>0)
            {

            int left=Math.max(0,i-lights[i]);
            int right =Math.min(n-1,i+lights[i]);
            diff[left]++;
            diff[right+1]--;
            }

        }
         int []cover=new int[n];
         int running=0;
         for(int i=0;i<n;i++)
         {
            running +=diff[i];
            cover[i]=running;
         }
         int added=0;
         for(int i=0;i<n;)
         {
            if(cover[i]==0)
            {
                added++;
                i+=3;
            }
            else{
                i++;
            }
         }
        return added;
    }
}
class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five=0,ten=0;
        for(int a:bills)
        {
            if(a==5)
            {
                five+=1;
            }
            else if(a==10)
            {
                if(five>0)
                {

                ten+=1;
                five--;
                }
                else
                {
                    return false;
                }

            }
            else
            {
                if(five>0 && ten>0)
                {
                    ten--;
                    five--;
                    
                }
                else if(five>=3)
                {
                    five-=3;

                }
                else{
                    return false;
                }
            }
        }
        return true;
        
    }
}
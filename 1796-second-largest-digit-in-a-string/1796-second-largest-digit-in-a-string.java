class Solution {
    public int secondHighest(String s) {
        int a=-1,b=-1;
        for(char ch:s.toCharArray())
        {
            if(Character.isDigit(ch))
            {
                int c=ch-'0';
                if(a<c)
                {
                    b=a;
                    a=c;

                }
                else if(c>b && c<a ){
                    b=c;


                }
            }

        }
        return b;
        
    }
}
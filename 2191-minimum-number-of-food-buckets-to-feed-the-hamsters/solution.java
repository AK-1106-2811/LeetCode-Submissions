class Solution {
    public int minimumBuckets(String hamsters) {
        StringBuilder sbr = new StringBuilder(hamsters);
        int counter = 0;
        if(sbr.length() == 1)
        {
            if(hamsters.charAt(0) == 'H')
            {
            return -1;
            }
            else
            {
                return 0;
            }
        }
        if(sbr.charAt(0) == 'H' && sbr.charAt(1) == sbr.charAt(0))
        {
            return -1;
        }
        if(sbr.charAt(sbr.length()-1) == 'H' && sbr.charAt(sbr.length()-2) == 'H')
        {
            return -1;
        }
        for(int i = 1;i<sbr.length()-1;i++)
        {
            if(sbr.charAt(i-1) == sbr.charAt(i+1) && sbr.charAt(i) == sbr.charAt(i-1) &&  sbr.charAt(i) == 'H')
            {
                return -1;
            }
        }
        for(int i = 0;i<sbr.length();i++)
        {
            if(sbr.charAt(i) == 'H')
            {
                if(i > 0 && i < sbr.length() - 1)
                {
                    if(sbr.charAt(i-1) == 'C')
                    {
                        continue;
                    }
                    else
                    {
                        if(sbr.charAt(i+1) == 'H')
                        {
                            sbr.setCharAt(i-1,'C');
                        }
                        else
                        {
                        sbr.setCharAt(i+1,'C');
                        }
                        counter++;
                    }
                }
                
                else if(i == sbr.length()-1)
                    {
                        if(sbr.charAt(i-1) != 'C')
                        {
                            counter++;
                        }
                    }
                    else if(i == 0)
                    {
                        sbr.setCharAt((i+1) , 'C');
                        counter++;
                    }
            }
        
        else
            {
                continue;
            }
        }
            return counter;



    }
    
}


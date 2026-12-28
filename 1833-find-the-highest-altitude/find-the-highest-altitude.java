class Solution {
    public int largestAltitude(int[] gain) {
    int maxalt=0;
    int sumalt=0;
    for(int i=0;i<gain.length;i++)
    {
        sumalt+=gain[i];
        if(sumalt>maxalt)
        {
            maxalt=sumalt;
        }
    }
    return maxalt;
    }
}
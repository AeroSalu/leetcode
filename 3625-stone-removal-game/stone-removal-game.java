class Solution {
    public boolean canAliceWin(int n) {
        int initialmove = 10;
        int eachturn = 0;
        while(n >= initialmove){
            n=n-initialmove;
            initialmove--;
            eachturn++;
        }
        return eachturn % 2 == 1;
    }
}
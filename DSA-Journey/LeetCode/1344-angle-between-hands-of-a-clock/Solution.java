class Solution {
    public double angleClock(int hour, int minutes) {
        double ha=(hour%12)*30+minutes*0.5;
        double ma=minutes*6;
        double diff=Math.abs(ha-ma);
        return Math.min(360.0-diff,diff);
    }
}
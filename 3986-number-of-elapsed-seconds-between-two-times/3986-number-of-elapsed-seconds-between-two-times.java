class Solution {
    public int secondsBetweenTimes(String startTime, String endTime) {
        String[] sTime = startTime.split(":");
        String[] eTime = endTime.split(":");
        int hours = Integer.parseInt(eTime[0]) - Integer.parseInt(sTime[0]);
        int minutes = Integer.parseInt(eTime[1]) - Integer.parseInt(sTime[1]);
        int seconds = Integer.parseInt(eTime[2]) - Integer.parseInt(sTime[2]);
        return hours*60*60+minutes*60+seconds;
    }
}
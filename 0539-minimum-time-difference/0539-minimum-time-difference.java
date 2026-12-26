class Solution {
    public int findMinDifference(List<String> timePoints) {
        ArrayList<Integer> arr = new ArrayList<>();
        for (int i = 0; i < timePoints.size(); i++) {
            String s = timePoints.get(i);
            int hours = Integer.parseInt(s.substring(0, 2));
            int minutes = Integer.parseInt(s.substring(3, 5));
            int total = hours * 60 + minutes;
            arr.add(total);
        }
        Collections.sort(arr);
        int min = 1440;
        for (int i = 1; i < arr.size(); i++) {
            int diff = arr.get(i) - arr.get(i - 1);
            if (diff < min) {
                min = diff;
            }
        }
        int diff = 1440 - arr.get(arr.size() - 1) + arr.get(0);
        if (diff < min) {
            min = diff;
        }
    return min;
    }
}
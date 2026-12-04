class Solution {
    public int findMinDifference(List<String> timePoints) {
        int n = timePoints.size();
        int arr[] = new int[n];

        for(int i=0;i<n;i++){
            String s = timePoints.get(i);
            String[] p = s.split(":");

            int h = Integer.parseInt(p[0]);
            int m = Integer.parseInt(p[1]);

            arr[i] = h*60 + m;
            
        }
        Arrays.sort(arr);
        int min = Integer.MAX_VALUE;
        
        for(int i=1;i<arr.length;i++){
            min = Math.min(min,arr[i] - arr[i-1]);
        }

        int circuilar = 1440 + arr[0] - arr[n-1];
        min = Math.min(min,circuilar);

        return min; 
    }
}
class Solution {
    public int findChampion(int n, int[][] edges) {
        boolean[] isWeaker = new boolean[n];
        
        for (int[] edge : edges) {
            isWeaker[edge[1]] = true;
        }
        
        int champion = -1;
        for (int i = 0; i < n; i++) {
            if (!isWeaker[i]) {
                if (champion != -1) return -1;
                champion = i;
            }
        }
        
        return champion;
    }
}
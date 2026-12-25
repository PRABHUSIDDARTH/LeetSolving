class Solution {
    public int equalPairs(int[][] grid) {
        int r = grid.length;
        int c=0;
       HashMap<ArrayList<Integer>, Integer> hm = new HashMap<>();
        for(int i=0;i<r;i++){
            ArrayList<Integer> row = new ArrayList<>();
            for(int j=0;j<r;j++){
                row.add(grid[i][j]);                
            }
            hm.put(row,hm.getOrDefault(row,0)+1);

        }
        for(int i=0;i<r;i++){
            ArrayList<Integer> col = new ArrayList<>();
            for(int j=0;j<r;j++){
                col.add(grid[j][i]);
            }
            c+=hm.getOrDefault(col,0);
        }
        return c;
        
    }
}
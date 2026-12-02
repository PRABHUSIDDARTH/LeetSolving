class Solution {
    int[] parent;
    int[] size;
    void initialize(int n) {
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }
    int find(int x) {
        if (x == parent[x]) {
            return x;
        }

        parent[x] = find(parent[x]);
        return parent[x];
    }


    void union(int x, int y) {
        int a = find(x);
        int b = find(y);
        if (a != b) {
            if (size[a] >= size[b]) {
                parent[b] = a;
                size[a] += size[b];
            } else {
                parent[a] = b;
                size[b] += size[a];
            }
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        char[] result = s.toCharArray();
        initialize(s.length());
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            int root = find(i);
            if (!map.containsKey(root)) {
                ArrayList<Integer> arr = new ArrayList<>();
                map.put(root, arr);
            }
            map.get(root).add(i);
        }

        for (ArrayList<Integer> indices : map.values()) {
            ArrayList<Character> chars = new ArrayList<>();
            // Extract characters
            for (int i = 0; i < indices.size(); i++) {
                chars.add(s.charAt(indices.get(i)));
            }
            // Sort characters
            Collections.sort(chars);

            // Place characters at their actual indices
            for (int i = 0; i < chars.size(); i++) {
                result[indices.get(i)] = chars.get(i);
            }
        }

     return new String(result);
        
    }
}

//Skeleton code:
// class Solution {
//     int[] parent;
//     int[] size;

//     void initialize(int n) {
//         // initialization code
//     }

//     int find(int x) {
//         // path compression code
//     }

//     void union(int x, int y) {
//         // union by size code
//     }

//     public String smallestStringWithSwaps(
//         String s, List<List<Integer>> pairs) {

//         // 1. Initialize DSU

//         // 2. Iterate through pairs and perform union

//         // 3. Group indices using HashMap

//         // 4. Extract and sort characters

//         // 5. Reconstruct and return the string
//     }
// }
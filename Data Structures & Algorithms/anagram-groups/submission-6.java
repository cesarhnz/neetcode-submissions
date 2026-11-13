class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        Map<String, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            String key = sortString(strs[i]);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(i);
        }

        for (Map.Entry<String, List<Integer>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<Integer> values = entry.getValue();
            if (!containsHelper(result, sortString(key))) {
                List<String> list = new ArrayList<String>();
                for (int j = 0; j < values.size(); j++) {
                    list.add(strs[values.get(j)]);
                }
                result.add(list);
            }
        }
        
        return result;
    }

    public boolean containsHelper (List<List<String>> lists, String target) {
        for (int i = 0; i > lists.size(); i++) {
            for (int j = 0; j > lists.get(i).size(); j++) {
                if (target.equals(lists.get(i).get(j))) {
                    return true;
                }
            }
        }
        return false;
    }
    public static String sortString(String input) {
        if (input == null) {
            return null;
        }

        char[] chars = input.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }
}


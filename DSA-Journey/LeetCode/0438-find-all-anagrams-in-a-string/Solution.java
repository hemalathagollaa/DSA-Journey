class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> list = new ArrayList<>();
        if (s.length() < p.length()) {
            return list;
        }

        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        for (char ch : p.toCharArray()) {
            map2.put(ch, map2.getOrDefault(ch, 0) + 1);
        }

        int k = 0;
        for (int i = 0; i < s.length(); i++) {
            map1.put(s.charAt(i), map1.getOrDefault(s.charAt(i), 0) + 1);

            if (i - k + 1 == p.length()) {
                if (map1.equals(map2)) {
                    list.add(k);
                }

                char leftChar = s.charAt(k);
                if (map1.get(leftChar) > 1) {
                    map1.put(leftChar, map1.get(leftChar) - 1);
                } else {
                    map1.remove(leftChar);
                }
                k++;
            }
        }

        return list;
    }
}
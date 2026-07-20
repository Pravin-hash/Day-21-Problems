class Solution {
    public boolean canConvert(String str1, String str2) {
        if (str1.equals(str2))
            return true;

        java.util.HashMap<Character, Character> map = new java.util.HashMap<>();

        for (int i = 0; i < str1.length(); i++) {
            char a = str1.charAt(i);
            char b = str2.charAt(i);

            if (map.containsKey(a)) {
                if (map.get(a) != b)
                    return false;
            } else {
                map.put(a, b);
            }
        }

        return new java.util.HashSet<Character>() {{
            for (char c : str2.toCharArray()) add(c);
        }}.size() < 26;
    }
}

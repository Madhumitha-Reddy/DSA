class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();

        if (s.length() < 4 || s.length() > 12) {
            return result;
        }

        backtrack(s, 0, 0, "", result);
        return result;
    }

    private void backtrack(String s, int index, int parts,
                           String ip, List<String> result) {
        if (parts == 4) {
            if (index == s.length()) {
                result.add(ip);
            }
            return;
        }

        for (int len = 1; len <= 3 && index + len <= s.length(); len++) {
            String segment = s.substring(index, index + len);

            if (segment.length() > 1 && segment.charAt(0) == '0') {
                break;
            }

            if (Integer.parseInt(segment) > 255) {
                break;
            }

            backtrack(s, index + len, parts + 1,
                      ip + (parts == 0 ? "" : ".") + segment, result);
        }
    }
}
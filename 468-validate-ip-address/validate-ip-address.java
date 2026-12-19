class Solution {
    public String validIPAddress(String queryIP) {
        if (queryIP.contains(".")) {
            String[] parts = queryIP.split("\\.", -1);

            if (parts.length != 4) {
                return "Neither";
            }

            for (String part : parts) {
                if (part.length() == 0 || part.length() > 3) {
                    return "Neither";
                }

                if (part.length() > 1 && part.charAt(0) == '0') {
                    return "Neither";
                }

                for (char ch : part.toCharArray()) {
                    if (ch < '0' || ch > '9') {
                        return "Neither";
                    }
                }

                if (Integer.parseInt(part) > 255) {
                    return "Neither";
                }
            }

            return "IPv4";
        }

        if (queryIP.contains(":")) {
            String[] parts = queryIP.split(":", -1);

            if (parts.length != 8) {
                return "Neither";
            }

            for (String part : parts) {
                if (part.length() == 0 || part.length() > 4) {
                    return "Neither";
                }

                for (char ch : part.toCharArray()) {
                    if (!((ch >= '0' && ch <= '9') ||
                          (ch >= 'a' && ch <= 'f') ||
                          (ch >= 'A' && ch <= 'F'))) {
                        return "Neither";
                    }
                }
            }

            return "IPv6";
        }

        return "Neither";
    }
}
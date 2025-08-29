package com.example.bfhl.util;

import java.util.List;

public final class AlternateCapsUtil {
    private AlternateCapsUtil() {}

    
    public static String reverseAlternatingCaps(List<Character> letters) {
        StringBuilder sb = new StringBuilder();
        boolean upper = true;
        for (int i = letters.size() - 1; i >= 0; i--) {
            char ch = letters.get(i);
            sb.append(upper ? Character.toUpperCase(ch) : Character.toLowerCase(ch));
            upper = !upper;
        }
        return sb.toString();
    }
}
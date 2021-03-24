package m0.h.a.b.b.p;

import java.util.regex.Pattern;

public class g {
    static {
        Pattern.compile("\\$\\{(.*?)\\}");
    }

    public static boolean a(String str) {
        return str == null || str.trim().isEmpty();
    }
}

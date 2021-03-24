package o0.h.c;

import java.lang.reflect.Field;
import java.util.Locale;

public enum c implements d {
    IDENTITY {
        @Override // o0.h.c.d
        public String f(Field field) {
            return field.getName();
        }
    },
    UPPER_CAMEL_CASE {
        @Override // o0.h.c.d
        public String f(Field field) {
            return c.l(field.getName());
        }
    },
    UPPER_CAMEL_CASE_WITH_SPACES {
        @Override // o0.h.c.d
        public String f(Field field) {
            return c.l(c.j(field.getName(), " "));
        }
    },
    LOWER_CASE_WITH_UNDERSCORES {
        @Override // o0.h.c.d
        public String f(Field field) {
            return c.j(field.getName(), "_").toLowerCase(Locale.ENGLISH);
        }
    },
    LOWER_CASE_WITH_DASHES {
        @Override // o0.h.c.d
        public String f(Field field) {
            return c.j(field.getName(), "-").toLowerCase(Locale.ENGLISH);
        }
    },
    LOWER_CASE_WITH_DOTS {
        @Override // o0.h.c.d
        public String f(Field field) {
            return c.j(field.getName(), ".").toLowerCase(Locale.ENGLISH);
        }
    };

    /* access modifiers changed from: public */
    c(a aVar) {
    }

    public static String j(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isUpperCase(charAt) && sb.length() != 0) {
                sb.append(str2);
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    public static String l(String str) {
        int length = str.length() - 1;
        int i = 0;
        while (!Character.isLetter(str.charAt(i)) && i < length) {
            i++;
        }
        char charAt = str.charAt(i);
        if (Character.isUpperCase(charAt)) {
            return str;
        }
        char upperCase = Character.toUpperCase(charAt);
        if (i == 0) {
            StringBuilder q = o0.b.a.a.a.q(upperCase);
            q.append(str.substring(1));
            return q.toString();
        }
        return str.substring(0, i) + upperCase + str.substring(i + 1);
    }
}

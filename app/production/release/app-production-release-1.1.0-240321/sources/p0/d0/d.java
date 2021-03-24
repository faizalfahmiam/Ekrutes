package p0.d0;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o0.k.a.a;
import p0.z.c.i;

public final class d implements Serializable {
    public final Pattern f;

    public d(String str) {
        if (str != null) {
            Pattern compile = Pattern.compile(str);
            i.b(compile, "Pattern.compile(pattern)");
            this.f = compile;
            return;
        }
        i.f("pattern");
        throw null;
    }

    public final boolean a(CharSequence charSequence) {
        if (charSequence != null) {
            return this.f.matcher(charSequence).matches();
        }
        i.f("input");
        throw null;
    }

    public final String b(CharSequence charSequence, String str) {
        String replaceAll = this.f.matcher(charSequence).replaceAll(str);
        i.b(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        return replaceAll;
    }

    public final List<String> c(CharSequence charSequence, int i) {
        int i2 = 0;
        if (i >= 0) {
            Matcher matcher = this.f.matcher(charSequence);
            if (!matcher.find() || i == 1) {
                return a.c2(charSequence.toString());
            }
            int i3 = 10;
            if (i > 0 && i <= 10) {
                i3 = i;
            }
            ArrayList arrayList = new ArrayList(i3);
            int i4 = i - 1;
            do {
                arrayList.add(charSequence.subSequence(i2, matcher.start()).toString());
                i2 = matcher.end();
                if (i4 >= 0 && arrayList.size() == i4) {
                    break;
                }
            } while (matcher.find());
            arrayList.add(charSequence.subSequence(i2, charSequence.length()).toString());
            return arrayList;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i + '.').toString());
    }

    public String toString() {
        String pattern = this.f.toString();
        i.b(pattern, "nativePattern.toString()");
        return pattern;
    }
}

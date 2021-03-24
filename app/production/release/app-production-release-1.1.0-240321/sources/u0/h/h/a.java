package u0.h.h;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.karumi.dexter.BuildConfig;
import java.util.Locale;
import u0.h.h.d;

public final class a {
    public static final c d;
    public static final String e = Character.toString(8206);
    public static final String f = Character.toString(8207);
    public static final a g;
    public static final a h;
    public final boolean a;
    public final int b;
    public final c c;

    /* renamed from: u0.h.h.a$a  reason: collision with other inner class name */
    public static class C0229a {
        public static final byte[] e = new byte[1792];
        public final CharSequence a;
        public final int b;
        public int c;
        public char d;

        static {
            for (int i = 0; i < 1792; i++) {
                e[i] = Character.getDirectionality(i);
            }
        }

        public C0229a(CharSequence charSequence, boolean z) {
            this.a = charSequence;
            this.b = charSequence.length();
        }

        public byte a() {
            char charAt = this.a.charAt(this.c - 1);
            this.d = charAt;
            if (Character.isLowSurrogate(charAt)) {
                int codePointBefore = Character.codePointBefore(this.a, this.c);
                this.c -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.c--;
            char c2 = this.d;
            return c2 < 1792 ? e[c2] : Character.getDirectionality(c2);
        }
    }

    static {
        c cVar = d.c;
        d = cVar;
        g = new a(false, 2, cVar);
        h = new a(true, 2, cVar);
    }

    public a(boolean z, int i, c cVar) {
        this.a = z;
        this.b = i;
        this.c = cVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0088, code lost:
        return 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int a(java.lang.CharSequence r9) {
        /*
        // Method dump skipped, instructions count: 174
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.h.h.a.a(java.lang.CharSequence):int");
    }

    public static int b(CharSequence charSequence) {
        C0229a aVar = new C0229a(charSequence, false);
        aVar.c = aVar.b;
        int i = 0;
        int i2 = 0;
        while (aVar.c > 0) {
            byte a2 = aVar.a();
            if (a2 != 0) {
                if (a2 == 1 || a2 == 2) {
                    if (i != 0) {
                        if (i2 != 0) {
                        }
                        i2 = i;
                    }
                } else if (a2 != 9) {
                    switch (a2) {
                        case 14:
                        case 15:
                            if (i2 == i) {
                                break;
                            }
                            i--;
                            break;
                        case 16:
                        case 17:
                            if (i2 == i) {
                                break;
                            }
                            i--;
                            break;
                        case 18:
                            i++;
                            break;
                        default:
                            if (i2 != 0) {
                                break;
                            }
                            i2 = i;
                            break;
                    }
                } else {
                    continue;
                }
                return 1;
            } else if (i != 0) {
                if (i2 != 0) {
                }
                i2 = i;
            }
            return -1;
        }
        return 0;
    }

    public static a c() {
        Locale locale = Locale.getDefault();
        Locale locale2 = e.a;
        boolean z = true;
        if (TextUtils.getLayoutDirectionFromLocale(locale) != 1) {
            z = false;
        }
        c cVar = d;
        if (cVar == d) {
            return z ? h : g;
        }
        return new a(z, 2, cVar);
    }

    public CharSequence d(CharSequence charSequence, c cVar, boolean z) {
        if (charSequence == null) {
            return null;
        }
        boolean b2 = ((d.c) cVar).b(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z2 = (this.b & 2) != 0;
        String str = BuildConfig.FLAVOR;
        if (z2 && z) {
            boolean b3 = ((d.c) (b2 ? d.b : d.a)).b(charSequence, 0, charSequence.length());
            spannableStringBuilder.append((CharSequence) ((this.a || (!b3 && a(charSequence) != 1)) ? (!this.a || (b3 && a(charSequence) != -1)) ? str : f : e));
        }
        if (b2 != this.a) {
            spannableStringBuilder.append(b2 ? (char) 8235 : 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            boolean b4 = ((d.c) (b2 ? d.b : d.a)).b(charSequence, 0, charSequence.length());
            if (!this.a && (b4 || b(charSequence) == 1)) {
                str = e;
            } else if (this.a && (!b4 || b(charSequence) == -1)) {
                str = f;
            }
            spannableStringBuilder.append((CharSequence) str);
        }
        return spannableStringBuilder;
    }
}

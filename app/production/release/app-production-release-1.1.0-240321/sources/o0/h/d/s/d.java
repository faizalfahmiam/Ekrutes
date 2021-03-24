package o0.h.d.s;

import java.util.HashMap;
import java.util.Map;
import o0.h.d.f;

public enum d {
    Cp437(new int[]{0, 2}, new String[0]),
    ISO8859_1(new int[]{1, 3}, "ISO-8859-1"),
    ISO8859_2(4, "ISO-8859-2"),
    ISO8859_3(5, "ISO-8859-3"),
    ISO8859_4(6, "ISO-8859-4"),
    ISO8859_5(7, "ISO-8859-5"),
    ISO8859_6(8, "ISO-8859-6"),
    ISO8859_7(9, "ISO-8859-7"),
    ISO8859_8(10, "ISO-8859-8"),
    ISO8859_9(11, "ISO-8859-9"),
    ISO8859_10(12, "ISO-8859-10"),
    ISO8859_11(13, "ISO-8859-11"),
    ISO8859_13(15, "ISO-8859-13"),
    ISO8859_14(16, "ISO-8859-14"),
    ISO8859_15(17, "ISO-8859-15"),
    ISO8859_16(18, "ISO-8859-16"),
    SJIS(20, "Shift_JIS"),
    Cp1250(21, "windows-1250"),
    Cp1251(22, "windows-1251"),
    Cp1252(23, "windows-1252"),
    Cp1256(24, "windows-1256"),
    UnicodeBigUnmarked(25, "UTF-16BE", "UnicodeBig"),
    UTF8(26, "UTF-8"),
    ASCII(new int[]{27, 170}, "US-ASCII"),
    Big5(28),
    GB18030(29, "GB2312", "EUC_CN", "GBK"),
    EUC_KR(30, "EUC-KR");
    
    public static final Map<Integer, d> I = new HashMap();
    public static final Map<String, d> J = new HashMap();
    public final int[] f;
    public final String[] g;

    /* access modifiers changed from: public */
    static {
        d[] values = values();
        for (int i = 0; i < 27; i++) {
            d dVar = values[i];
            for (int i2 : dVar.f) {
                I.put(Integer.valueOf(i2), dVar);
            }
            J.put(dVar.name(), dVar);
            for (String str : dVar.g) {
                J.put(str, dVar);
            }
        }
    }

    /* access modifiers changed from: public */
    d(int i) {
        this.f = new int[]{i};
        this.g = new String[0];
    }

    /* access modifiers changed from: public */
    d(int i, String... strArr) {
        this.f = new int[]{i};
        this.g = strArr;
    }

    /* access modifiers changed from: public */
    d(int[] iArr, String... strArr) {
        this.f = iArr;
        this.g = strArr;
    }

    public static d f(int i) {
        if (i >= 0 && i < 900) {
            return I.get(Integer.valueOf(i));
        }
        throw f.a();
    }
}

package o0.g.b.a.e;

import java.text.DecimalFormat;

public class a {
    public DecimalFormat a;
    public int b = 0;

    public a(int i) {
        this.b = i;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 == 0) {
                stringBuffer.append(".");
            }
            stringBuffer.append("0");
        }
        StringBuilder s = o0.b.a.a.a.s("###,###,###,##0");
        s.append(stringBuffer.toString());
        this.a = new DecimalFormat(s.toString());
    }
}

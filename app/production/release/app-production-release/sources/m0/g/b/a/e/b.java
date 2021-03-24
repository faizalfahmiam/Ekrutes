package m0.g.b.a.e;

import java.text.DecimalFormat;
import m0.b.a.a.a;

public class b implements c {
    public DecimalFormat a;

    public b(int i) {
        a(i);
    }

    public void a(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 == 0) {
                stringBuffer.append(".");
            }
            stringBuffer.append("0");
        }
        StringBuilder s = a.s("###,###,###,##0");
        s.append(stringBuffer.toString());
        this.a = new DecimalFormat(s.toString());
    }
}

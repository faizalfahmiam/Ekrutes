package s0.h.g;

import android.util.Base64;
import java.util.List;
import java.util.Objects;

public final class a {
    public final String a;
    public final String b;
    public final String c;
    public final List<List<byte[]>> d;
    public final String e;

    public a(String str, String str2, String str3, List<List<byte[]>> list) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        Objects.requireNonNull(list);
        this.d = list;
        this.e = str + "-" + str2 + "-" + str3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder s = m0.b.a.a.a.s("FontRequest {mProviderAuthority: ");
        s.append(this.a);
        s.append(", mProviderPackage: ");
        s.append(this.b);
        s.append(", mQuery: ");
        s.append(this.c);
        s.append(", mCertificates:");
        sb.append(s.toString());
        for (int i = 0; i < this.d.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.d.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        return m0.b.a.a.a.l(sb, "}", "mCertificatesArray: 0");
    }
}

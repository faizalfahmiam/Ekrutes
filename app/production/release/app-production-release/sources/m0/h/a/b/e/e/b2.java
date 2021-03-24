package m0.h.a.b.e.e;

import android.util.Log;

public final class b2 extends z1<Long> {
    public b2(g2 g2Var, String str, Long l, boolean z) {
        super(g2Var, str, l, z, null);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // m0.h.a.b.e.e.z1
    public final Long a(Object obj) {
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof String) {
            try {
                return Long.valueOf(Long.parseLong((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        String c = c();
        String valueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(valueOf.length() + String.valueOf(c).length() + 25);
        sb.append("Invalid long value for ");
        sb.append(c);
        sb.append(": ");
        sb.append(valueOf);
        Log.e("PhenotypeFlag", sb.toString());
        return null;
    }
}

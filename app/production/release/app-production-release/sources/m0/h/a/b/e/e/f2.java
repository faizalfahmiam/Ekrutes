package m0.h.a.b.e.e;

import android.util.Log;

public final class f2 extends z1<Boolean> {
    public f2(g2 g2Var, String str, Boolean bool, boolean z) {
        super(g2Var, str, bool, z, null);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // m0.h.a.b.e.e.z1
    public final /* synthetic */ Boolean a(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (m1.c.matcher(str).matches()) {
                return Boolean.TRUE;
            }
            if (m1.d.matcher(str).matches()) {
                return Boolean.FALSE;
            }
        }
        String c = c();
        String valueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(valueOf.length() + String.valueOf(c).length() + 28);
        sb.append("Invalid boolean value for ");
        sb.append(c);
        sb.append(": ");
        sb.append(valueOf);
        Log.e("PhenotypeFlag", sb.toString());
        return null;
    }
}

package m0.h.a.b.e.e;

import android.util.Log;

public final class d2 extends z1<Double> {
    public d2(g2 g2Var, String str, Double d, boolean z) {
        super(g2Var, str, d, z, null);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // m0.h.a.b.e.e.z1
    public final Double a(Object obj) {
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if (obj instanceof String) {
            try {
                return Double.valueOf(Double.parseDouble((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        String c = c();
        String valueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(valueOf.length() + String.valueOf(c).length() + 27);
        sb.append("Invalid double value for ");
        sb.append(c);
        sb.append(": ");
        sb.append(valueOf);
        Log.e("PhenotypeFlag", sb.toString());
        return null;
    }
}

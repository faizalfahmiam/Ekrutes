package o0.h.a.b.f.b;

import java.util.Map;
import java.util.Set;

public final class x9 extends i9 {
    public String d;
    public Set<Integer> e;
    public Map<Integer, z9> f;
    public Long g;
    public Long h;

    public x9(k9 k9Var) {
        super(k9Var);
    }

    @Override // o0.h.a.b.f.b.i9
    public final boolean o() {
        return false;
    }

    public final z9 s(int i) {
        if (this.f.containsKey(Integer.valueOf(i))) {
            return this.f.get(Integer.valueOf(i));
        }
        z9 z9Var = new z9(this, this.d, null);
        this.f.put(Integer.valueOf(i), z9Var);
        return z9Var;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:385:0x0335 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:386:0x0347 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:389:0x0347 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v93, types: [u0.e.a, u0.e.h] */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v113, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v118, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v122 */
    /* JADX WARN: Type inference failed for: r0v123 */
    /* JADX WARN: Type inference failed for: r0v130, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v148, types: [java.util.Map] */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0256, code lost:
        if (r4 == null) goto L_0x025b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x0305, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x0306, code lost:
        r7 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x0333, code lost:
        if (r5 != null) goto L_0x0335;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x0455, code lost:
        r7.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:286:0x06f4, code lost:
        if (r62.a.g.s(r62.d, o0.h.a.b.f.b.p.T0) == false) goto L_0x06f9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0177, code lost:
        if (r5 != null) goto L_0x0179;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x024e, code lost:
        if (r4 != null) goto L_0x0250;
     */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0263  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0305 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:116:0x02b0] */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x0323 A[Catch:{ all -> 0x0451 }] */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x033b  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x034d  */
    /* JADX WARNING: Removed duplicated region for block: B:196:0x0455  */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x046a  */
    /* JADX WARNING: Removed duplicated region for block: B:244:0x055a  */
    /* JADX WARNING: Removed duplicated region for block: B:272:0x061c  */
    /* JADX WARNING: Removed duplicated region for block: B:313:0x07cd  */
    /* JADX WARNING: Removed duplicated region for block: B:363:0x095c  */
    /* JADX WARNING: Removed duplicated region for block: B:379:0x09e3  */
    /* JADX WARNING: Removed duplicated region for block: B:412:0x0561 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0181  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01b8 A[Catch:{ SQLiteException -> 0x0221 }] */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01d0 A[Catch:{ SQLiteException -> 0x0221 }] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<o0.h.a.b.e.e.y0> t(java.lang.String r63, java.util.List<o0.h.a.b.e.e.a1> r64, java.util.List<o0.h.a.b.e.e.i1> r65, java.lang.Long r66, java.lang.Long r67) {
        /*
        // Method dump skipped, instructions count: 2535
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.x9.t(java.lang.String, java.util.List, java.util.List, java.lang.Long, java.lang.Long):java.util.List");
    }

    public final boolean u(int i, int i2) {
        if (this.f.get(Integer.valueOf(i)) == null) {
            return false;
        }
        return this.f.get(Integer.valueOf(i)).d.get(i2);
    }
}

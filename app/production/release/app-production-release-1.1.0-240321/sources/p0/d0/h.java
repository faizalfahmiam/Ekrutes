package p0.d0;

import p0.l;
import p0.z.b.p;
import p0.z.c.i;
import p0.z.c.j;

public final class h extends j implements p<CharSequence, Integer, l<? extends Integer, ? extends Integer>> {
    public final /* synthetic */ char[] g;
    public final /* synthetic */ boolean h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(char[] cArr, boolean z) {
        super(2);
        this.g = cArr;
        this.h = z;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public l<? extends Integer, ? extends Integer> h(CharSequence charSequence, Integer num) {
        CharSequence charSequence2 = charSequence;
        int intValue = num.intValue();
        if (charSequence2 != null) {
            int m = g.m(charSequence2, this.g, intValue, this.h);
            if (m < 0) {
                return null;
            }
            return new l(Integer.valueOf(m), 1);
        }
        i.f("$receiver");
        throw null;
    }
}

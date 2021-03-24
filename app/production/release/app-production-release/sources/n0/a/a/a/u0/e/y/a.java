package n0.a.a.a.u0.e.y;

import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import n0.b0.b;
import n0.b0.c;
import n0.v.e;
import n0.v.r;
import n0.z.c.f;
import n0.z.c.i;

public final class a extends n0.a.a.a.u0.e.z.a {
    public static final a f = new a(1, 0, 7);
    public static final C0163a g = new C0163a(null);

    /* renamed from: n0.a.a.a.u0.e.y.a$a  reason: collision with other inner class name */
    public static final class C0163a {
        public C0163a(f fVar) {
        }

        public final a a(InputStream inputStream) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            c cVar = new c(1, dataInputStream.readInt());
            ArrayList arrayList = new ArrayList(m0.k.a.a.A(cVar, 10));
            Iterator<Integer> it = cVar.iterator();
            while (((b) it).g) {
                ((r) it).b();
                arrayList.add(Integer.valueOf(dataInputStream.readInt()));
            }
            int size = arrayList.size();
            int[] iArr = new int[size];
            int i = 0;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                iArr[i] = ((Number) it2.next()).intValue();
                i++;
            }
            return new a(Arrays.copyOf(iArr, size));
        }
    }

    static {
        int[] iArr = new int[0];
        int[] copyOf = Arrays.copyOf(iArr, iArr.length);
        if (copyOf != null) {
            Integer Q0 = m0.k.a.a.Q0(copyOf, 0);
            if (Q0 != null) {
                Q0.intValue();
            }
            Integer Q02 = m0.k.a.a.Q0(copyOf, 1);
            if (Q02 != null) {
                Q02.intValue();
            }
            Integer Q03 = m0.k.a.a.Q0(copyOf, 2);
            if (Q03 != null) {
                Q03.intValue();
            }
            if (copyOf.length > 3) {
                n0.v.f.V(new e(copyOf).subList(3, copyOf.length));
                return;
            }
            return;
        }
        i.f("numbers");
        throw null;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(int... iArr) {
        super(Arrays.copyOf(iArr, iArr.length));
        if (iArr != null) {
        } else {
            i.f("numbers");
            throw null;
        }
    }
}

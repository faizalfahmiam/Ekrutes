package u0.s.u;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Iterator;
import u0.l.b.q;
import u0.s.j;
import u0.s.q;

@q.b("fragment")
public class a extends q<C0244a> {
    public final Context a;
    public final u0.l.b.q b;
    public final int c;
    public ArrayDeque<Integer> d = new ArrayDeque<>();

    /* renamed from: u0.s.u.a$a  reason: collision with other inner class name */
    public static class C0244a extends j {
        public String n;

        public C0244a(q<? extends C0244a> qVar) {
            super(qVar);
        }

        @Override // u0.s.j
        public void l(Context context, AttributeSet attributeSet) {
            super.l(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, b.b);
            String string = obtainAttributes.getString(0);
            if (string != null) {
                this.n = string;
            }
            obtainAttributes.recycle();
        }

        @Override // u0.s.j
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            sb.append(" class=");
            String str = this.n;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            return sb.toString();
        }
    }

    public static final class b implements q.a {
    }

    public a(Context context, u0.l.b.q qVar, int i) {
        this.a = context;
        this.b = qVar;
        this.c = i;
    }

    /* Return type fixed from 'u0.s.j' to match base method */
    @Override // u0.s.q
    public C0244a a() {
        return new C0244a(this);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [u0.s.j, android.os.Bundle, u0.s.o, u0.s.q$a] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0116  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x01a0  */
    @Override // u0.s.q
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public u0.s.j b(u0.s.u.a.C0244a r9, android.os.Bundle r10, u0.s.o r11, u0.s.q.a r12) {
        /*
        // Method dump skipped, instructions count: 450
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.s.u.a.b(u0.s.j, android.os.Bundle, u0.s.o, u0.s.q$a):u0.s.j");
    }

    @Override // u0.s.q
    public void c(Bundle bundle) {
        int[] intArray = bundle.getIntArray("androidx-nav-fragment:navigator:backStackIds");
        if (intArray != null) {
            this.d.clear();
            for (int i : intArray) {
                this.d.add(Integer.valueOf(i));
            }
        }
    }

    @Override // u0.s.q
    public Bundle d() {
        Bundle bundle = new Bundle();
        int[] iArr = new int[this.d.size()];
        Iterator<Integer> it = this.d.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        bundle.putIntArray("androidx-nav-fragment:navigator:backStackIds", iArr);
        return bundle;
    }

    @Override // u0.s.q
    public boolean e() {
        if (this.d.isEmpty()) {
            return false;
        }
        if (this.b.R()) {
            Log.i("FragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return false;
        }
        u0.l.b.q qVar = this.b;
        qVar.z(new q.g(f(this.d.size(), this.d.peekLast().intValue()), -1, 1), false);
        this.d.removeLast();
        return true;
    }

    public final String f(int i, int i2) {
        return i + "-" + i2;
    }
}

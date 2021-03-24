package u0.l.b;

import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import u0.e.g;
import u0.h.j.l;

public class f0 {
    public static final int[] a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};
    public static final k0 b = new g0();
    public static final k0 c;

    public interface a {
    }

    public static class b {
        public Fragment a;
        public boolean b;
        public a c;
        public Fragment d;
        public boolean e;
        public a f;
    }

    static {
        k0 k0Var;
        try {
            k0Var = (k0) Class.forName("u0.x.d").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            k0Var = null;
        }
        c = k0Var;
    }

    public static void a(ArrayList<View> arrayList, u0.e.a<String, View> aVar, Collection<String> collection) {
        for (int i = aVar.h - 1; i >= 0; i--) {
            View m = aVar.m(i);
            AtomicInteger atomicInteger = l.a;
            if (collection.contains(m.getTransitionName())) {
                arrayList.add(m);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0038, code lost:
        if (r0.o != false) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0074, code lost:
        r9 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0086, code lost:
        if (r0.C == false) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0088, code lost:
        r9 = true;
     */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x00e4 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:99:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(u0.l.b.a r8, u0.l.b.y.a r9, android.util.SparseArray<u0.l.b.f0.b> r10, boolean r11, boolean r12) {
        /*
        // Method dump skipped, instructions count: 239
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.l.b.f0.b(u0.l.b.a, u0.l.b.y$a, android.util.SparseArray, boolean, boolean):void");
    }

    public static void c(Fragment fragment, Fragment fragment2, boolean z, u0.e.a<String, View> aVar, boolean z2) {
        if (z) {
            fragment2.k();
        } else {
            fragment.k();
        }
    }

    public static boolean d(k0 k0Var, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!k0Var.e(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static u0.e.a<String, View> e(k0 k0Var, u0.e.a<String, String> aVar, Object obj, b bVar) {
        ArrayList<String> arrayList;
        Fragment fragment = bVar.a;
        View view = fragment.I;
        if (aVar.isEmpty() || obj == null || view == null) {
            aVar.clear();
            return null;
        }
        u0.e.a<String, View> aVar2 = new u0.e.a<>();
        k0Var.i(aVar2, view);
        a aVar3 = bVar.c;
        if (bVar.b) {
            fragment.m();
            arrayList = aVar3.n;
        } else {
            fragment.k();
            arrayList = aVar3.o;
        }
        if (arrayList != null) {
            g.k(aVar2, arrayList);
            g.k(aVar2, aVar.values());
        }
        int i = aVar.h;
        while (true) {
            i--;
            if (i < 0) {
                return aVar2;
            }
            if (!aVar2.containsKey(aVar.m(i))) {
                aVar.k(i);
            }
        }
    }

    public static u0.e.a<String, View> f(k0 k0Var, u0.e.a<String, String> aVar, Object obj, b bVar) {
        ArrayList<String> arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        Fragment fragment = bVar.d;
        u0.e.a<String, View> aVar2 = new u0.e.a<>();
        k0Var.i(aVar2, fragment.i0());
        a aVar3 = bVar.f;
        if (bVar.e) {
            fragment.k();
            arrayList = aVar3.o;
        } else {
            fragment.m();
            arrayList = aVar3.n;
        }
        if (arrayList != null) {
            g.k(aVar2, arrayList);
        }
        g.k(aVar, aVar2.keySet());
        return aVar2;
    }

    public static k0 g(Fragment fragment, Fragment fragment2) {
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            fragment.l();
            Object s = fragment.s();
            if (s != null) {
                arrayList.add(s);
            }
            Object u = fragment.u();
            if (u != null) {
                arrayList.add(u);
            }
        }
        if (fragment2 != null) {
            fragment2.j();
            Object q = fragment2.q();
            if (q != null) {
                arrayList.add(q);
            }
            fragment2.t();
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        k0 k0Var = b;
        if (d(k0Var, arrayList)) {
            return k0Var;
        }
        k0 k0Var2 = c;
        if (k0Var2 != null && d(k0Var2, arrayList)) {
            return k0Var2;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    public static ArrayList<View> h(k0 k0Var, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View view2 = fragment.I;
        if (view2 != null) {
            k0Var.f(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        k0Var.b(obj, arrayList2);
        return arrayList2;
    }

    public static Object i(k0 k0Var, Fragment fragment, boolean z) {
        Object obj = null;
        if (fragment == null) {
            return null;
        }
        if (z) {
            obj = fragment.q();
        } else {
            fragment.j();
        }
        return k0Var.g(obj);
    }

    public static Object j(k0 k0Var, Fragment fragment, boolean z) {
        Object obj = null;
        if (fragment == null) {
            return null;
        }
        if (z) {
            obj = fragment.s();
        } else {
            fragment.l();
        }
        return k0Var.g(obj);
    }

    public static View k(u0.e.a<String, View> aVar, b bVar, Object obj, boolean z) {
        ArrayList<String> arrayList;
        a aVar2 = bVar.c;
        if (obj == null || aVar == null || (arrayList = aVar2.n) == null || arrayList.isEmpty()) {
            return null;
        }
        return aVar.get((z ? aVar2.n : aVar2.o).get(0));
    }

    public static Object l(k0 k0Var, Fragment fragment, Fragment fragment2, boolean z) {
        Object obj;
        if (z) {
            obj = fragment2.u();
        } else {
            fragment.t();
            obj = null;
        }
        return k0Var.v(k0Var.g(obj));
    }

    public static void m(k0 k0Var, Object obj, Object obj2, u0.e.a<String, View> aVar, boolean z, a aVar2) {
        ArrayList<String> arrayList = aVar2.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            View view = aVar.get((z ? aVar2.o : aVar2.n).get(0));
            k0Var.r(obj, view);
            if (obj2 != null) {
                k0Var.r(obj2, view);
            }
        }
    }

    public static void n(ArrayList<View> arrayList, int i) {
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).setVisibility(i);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:166:0x043b  */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x047c A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0234 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void o(u0.l.b.q r38, java.util.ArrayList<u0.l.b.a> r39, java.util.ArrayList<java.lang.Boolean> r40, int r41, int r42, boolean r43, u0.l.b.f0.a r44) {
        /*
        // Method dump skipped, instructions count: 1169
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.l.b.f0.o(u0.l.b.q, java.util.ArrayList, java.util.ArrayList, int, int, boolean, u0.l.b.f0$a):void");
    }
}

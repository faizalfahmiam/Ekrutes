package s0.l.b;

import android.util.Log;
import androidx.fragment.app.Fragment;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import s0.l.b.q;
import s0.l.b.y;
import s0.o.e;
import y0.l0.d.e;

public final class a extends y implements q.f {
    public final q q;
    public boolean r;
    public int s;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a(s0.l.b.q r3) {
        /*
            r2 = this;
            s0.l.b.m r0 = r3.K()
            s0.l.b.n<?> r1 = r3.n
            if (r1 == 0) goto L_0x000f
            android.content.Context r1 = r1.g
            java.lang.ClassLoader r1 = r1.getClassLoader()
            goto L_0x0010
        L_0x000f:
            r1 = 0
        L_0x0010:
            r2.<init>(r0, r1)
            r0 = -1
            r2.s = r0
            r2.q = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.l.b.a.<init>(s0.l.b.q):void");
    }

    public static boolean m(y.a aVar) {
        Fragment fragment = aVar.b;
        if (fragment == null || !fragment.o || fragment.I == null || fragment.D || fragment.C) {
            return false;
        }
        Fragment.a aVar2 = fragment.L;
        return false;
    }

    @Override // s0.l.b.q.f
    public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (q.N(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        q qVar = this.q;
        if (qVar.d == null) {
            qVar.d = new ArrayList<>();
        }
        qVar.d.add(this);
        return true;
    }

    @Override // s0.l.b.y
    public int c() {
        return f(false);
    }

    @Override // s0.l.b.y
    public void d() {
        if (!this.g) {
            this.h = false;
            this.q.C(this, false);
            return;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    public void e(int i) {
        if (this.g) {
            if (q.N(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                y.a aVar = this.a.get(i2);
                Fragment fragment = aVar.b;
                if (fragment != null) {
                    fragment.u += i;
                    if (q.N(2)) {
                        StringBuilder s2 = m0.b.a.a.a.s("Bump nesting of ");
                        s2.append(aVar.b);
                        s2.append(" to ");
                        s2.append(aVar.b.u);
                        Log.v("FragmentManager", s2.toString());
                    }
                }
            }
        }
    }

    public int f(boolean z) {
        if (!this.r) {
            if (q.N(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new s0.h.i.a("FragmentManager"));
                h("  ", printWriter, true);
                printWriter.close();
            }
            this.r = true;
            this.s = this.g ? this.q.i.getAndIncrement() : -1;
            this.q.z(this, z);
            return this.s;
        }
        throw new IllegalStateException("commit already called");
    }

    public void g(int i, Fragment fragment, String str, int i2) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            StringBuilder s2 = m0.b.a.a.a.s("Fragment ");
            s2.append(cls.getCanonicalName());
            s2.append(" must be a public static class to be  properly recreated from instance state.");
            throw new IllegalStateException(s2.toString());
        }
        if (str != null) {
            String str2 = fragment.B;
            if (str2 == null || str.equals(str2)) {
                fragment.B = str;
            } else {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.B + " now " + str);
            }
        }
        if (i != 0) {
            if (i != -1) {
                int i3 = fragment.z;
                if (i3 == 0 || i3 == i) {
                    fragment.z = i;
                    fragment.A = i;
                } else {
                    throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.z + " now " + i);
                }
            } else {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
        }
        b(new y.a(i2, fragment));
        fragment.v = this.q;
    }

    public void h(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.i);
            printWriter.print(" mIndex=");
            printWriter.print(this.s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.r);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (!(this.b == 0 && this.c == 0)) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (!(this.d == 0 && this.e == 0)) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (!(this.j == 0 && this.k == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.k);
            }
            if (!(this.l == 0 && this.m == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.m);
            }
        }
        if (!this.a.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                y.a aVar = this.a.get(i);
                switch (aVar.a) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = e.A;
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case 9:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    case 10:
                        str2 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        StringBuilder s2 = m0.b.a.a.a.s("cmd=");
                        s2.append(aVar.a);
                        str2 = s2.toString();
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(aVar.b);
                if (z) {
                    if (!(aVar.c == 0 && aVar.d == 0)) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.c));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.d));
                    }
                    if (aVar.e != 0 || aVar.f != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.e));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f));
                    }
                }
            }
        }
    }

    public void i() {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            y.a aVar = this.a.get(i);
            Fragment fragment = aVar.b;
            if (fragment != null) {
                int i2 = this.f;
                if (!(fragment.L == null && i2 == 0)) {
                    fragment.b();
                    fragment.L.e = i2;
                }
            }
            switch (aVar.a) {
                case 1:
                    fragment.o0(aVar.c);
                    this.q.f0(fragment, false);
                    this.q.b(fragment);
                    break;
                case 2:
                default:
                    StringBuilder s2 = m0.b.a.a.a.s("Unknown cmd: ");
                    s2.append(aVar.a);
                    throw new IllegalArgumentException(s2.toString());
                case 3:
                    fragment.o0(aVar.d);
                    this.q.Z(fragment);
                    break;
                case 4:
                    fragment.o0(aVar.d);
                    this.q.M(fragment);
                    break;
                case 5:
                    fragment.o0(aVar.c);
                    this.q.f0(fragment, false);
                    this.q.j0(fragment);
                    break;
                case 6:
                    fragment.o0(aVar.d);
                    this.q.i(fragment);
                    break;
                case 7:
                    fragment.o0(aVar.c);
                    this.q.f0(fragment, false);
                    this.q.d(fragment);
                    break;
                case 8:
                    this.q.h0(fragment);
                    break;
                case 9:
                    this.q.h0(null);
                    break;
                case 10:
                    this.q.g0(fragment, aVar.h);
                    break;
            }
            if (!(this.p || aVar.a == 1 || fragment == null)) {
                this.q.T(fragment);
            }
        }
        if (!this.p) {
            q qVar = this.q;
            qVar.U(qVar.m, true);
        }
    }

    public void j(boolean z) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            y.a aVar = this.a.get(size);
            Fragment fragment = aVar.b;
            if (fragment != null) {
                int i = this.f;
                int i2 = 8194;
                if (i != 4097) {
                    i2 = i != 4099 ? i != 8194 ? 0 : 4097 : 4099;
                }
                if (!(fragment.L == null && i2 == 0)) {
                    fragment.b();
                    fragment.L.e = i2;
                }
            }
            switch (aVar.a) {
                case 1:
                    fragment.o0(aVar.f);
                    this.q.f0(fragment, true);
                    this.q.Z(fragment);
                    break;
                case 2:
                default:
                    StringBuilder s2 = m0.b.a.a.a.s("Unknown cmd: ");
                    s2.append(aVar.a);
                    throw new IllegalArgumentException(s2.toString());
                case 3:
                    fragment.o0(aVar.e);
                    this.q.b(fragment);
                    break;
                case 4:
                    fragment.o0(aVar.e);
                    this.q.j0(fragment);
                    break;
                case 5:
                    fragment.o0(aVar.f);
                    this.q.f0(fragment, true);
                    this.q.M(fragment);
                    break;
                case 6:
                    fragment.o0(aVar.e);
                    this.q.d(fragment);
                    break;
                case 7:
                    fragment.o0(aVar.f);
                    this.q.f0(fragment, true);
                    this.q.i(fragment);
                    break;
                case 8:
                    this.q.h0(null);
                    break;
                case 9:
                    this.q.h0(fragment);
                    break;
                case 10:
                    this.q.g0(fragment, aVar.g);
                    break;
            }
            if (!(this.p || aVar.a == 3 || fragment == null)) {
                this.q.T(fragment);
            }
        }
        if (!this.p && z) {
            q qVar = this.q;
            qVar.U(qVar.m, true);
        }
    }

    public boolean k(int i) {
        int size = this.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.a.get(i2).b;
            int i3 = fragment != null ? fragment.A : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    public boolean l(ArrayList<a> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.a.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            Fragment fragment = this.a.get(i4).b;
            int i5 = fragment != null ? fragment.A : 0;
            if (!(i5 == 0 || i5 == i3)) {
                for (int i6 = i; i6 < i2; i6++) {
                    a aVar = arrayList.get(i6);
                    int size2 = aVar.a.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        Fragment fragment2 = aVar.a.get(i7).b;
                        if ((fragment2 != null ? fragment2.A : 0) == i5) {
                            return true;
                        }
                    }
                }
                i3 = i5;
            }
        }
        return false;
    }

    public y n(Fragment fragment) {
        q qVar = fragment.v;
        if (qVar == null || qVar == this.q) {
            b(new y.a(3, fragment));
            return this;
        }
        StringBuilder s2 = m0.b.a.a.a.s("Cannot remove Fragment attached to a different FragmentManager. Fragment ");
        s2.append(fragment.toString());
        s2.append(" is already attached to a FragmentManager.");
        throw new IllegalStateException(s2.toString());
    }

    public y o(Fragment fragment, e.b bVar) {
        if (fragment.v == this.q) {
            e.b bVar2 = e.b.CREATED;
            if (bVar.compareTo(bVar2) >= 0) {
                b(new y.a(10, fragment, bVar));
                return this;
            }
            throw new IllegalArgumentException("Cannot set maximum Lifecycle below " + bVar2);
        }
        StringBuilder s2 = m0.b.a.a.a.s("Cannot setMaxLifecycle for Fragment not attached to FragmentManager ");
        s2.append(this.q);
        throw new IllegalArgumentException(s2.toString());
    }

    public y p(Fragment fragment) {
        q qVar = fragment.v;
        if (qVar == null || qVar == this.q) {
            b(new y.a(8, fragment));
            return this;
        }
        StringBuilder s2 = m0.b.a.a.a.s("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment ");
        s2.append(fragment.toString());
        s2.append(" is already attached to a FragmentManager.");
        throw new IllegalStateException(s2.toString());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.s >= 0) {
            sb.append(" #");
            sb.append(this.s);
        }
        if (this.i != null) {
            sb.append(" ");
            sb.append(this.i);
        }
        sb.append("}");
        return sb.toString();
    }
}

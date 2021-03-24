package m0.h.a.b.f.b;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import m0.g.a.a.c;

public final class c4 {
    public long A;
    public long B;
    public long C;
    public String D;
    public boolean E;
    public long F;
    public long G;
    public final a5 a;
    public final String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public long g;
    public long h;
    public long i;
    public String j;
    public long k;
    public String l;
    public long m;
    public long n;
    public boolean o;
    public long p;
    public boolean q;
    public boolean r;
    public String s;
    public Boolean t;
    public long u;
    public List<String> v;
    public String w;
    public long x;
    public long y;
    public long z;

    public c4(a5 a5Var, String str) {
        Objects.requireNonNull(a5Var, "null reference");
        c.e(str);
        this.a = a5Var;
        this.b = str;
        a5Var.h().b();
    }

    public final void A(String str) {
        this.a.h().b();
        this.E |= !s9.q0(this.f, str);
        this.f = str;
    }

    public final String B() {
        this.a.h().b();
        return this.w;
    }

    public final void C(long j2) {
        boolean z2 = true;
        c.a(j2 >= 0);
        this.a.h().b();
        boolean z3 = this.E;
        if (this.g == j2) {
            z2 = false;
        }
        this.E = z2 | z3;
        this.g = j2;
    }

    public final void D(String str) {
        this.a.h().b();
        this.E |= !s9.q0(this.j, str);
        this.j = str;
    }

    public final String E() {
        this.a.h().b();
        return this.e;
    }

    public final void F(long j2) {
        this.a.h().b();
        this.E |= this.F != j2;
        this.F = j2;
    }

    public final void G(String str) {
        this.a.h().b();
        this.E |= !s9.q0(this.l, str);
        this.l = str;
    }

    public final String H() {
        this.a.h().b();
        return this.f;
    }

    public final void I(long j2) {
        this.a.h().b();
        this.E |= this.G != j2;
        this.G = j2;
    }

    public final void J(String str) {
        this.a.h().b();
        this.E |= !s9.q0(this.D, str);
        this.D = str;
    }

    public final long K() {
        this.a.h().b();
        return this.h;
    }

    public final long L() {
        this.a.h().b();
        return this.i;
    }

    public final String M() {
        this.a.h().b();
        return this.j;
    }

    public final long N() {
        this.a.h().b();
        return this.k;
    }

    public final String O() {
        this.a.h().b();
        return this.l;
    }

    public final long P() {
        this.a.h().b();
        return this.m;
    }

    public final long Q() {
        this.a.h().b();
        return this.n;
    }

    public final void R(long j2) {
        this.a.h().b();
        this.E |= this.p != j2;
        this.p = j2;
    }

    public final long S() {
        this.a.h().b();
        return this.u;
    }

    public final boolean T() {
        this.a.h().b();
        return this.o;
    }

    public final long U() {
        this.a.h().b();
        return this.g;
    }

    public final long V() {
        this.a.h().b();
        return this.F;
    }

    public final long W() {
        this.a.h().b();
        return this.G;
    }

    public final void X() {
        this.a.h().b();
        long j2 = this.g + 1;
        if (j2 > 2147483647L) {
            this.a.j().i.b("Bundle index overflow. appId", w3.s(this.b));
            j2 = 0;
        }
        this.E = true;
        this.g = j2;
    }

    public final void a(long j2) {
        this.a.h().b();
        this.E |= this.h != j2;
        this.h = j2;
    }

    public final void b(Boolean bool) {
        this.a.h().b();
        boolean z2 = this.E;
        Boolean bool2 = this.t;
        this.E = z2 | (!((bool2 == null && bool == null) ? true : bool2 == null ? false : bool2.equals(bool)));
        this.t = bool;
    }

    public final void c(String str) {
        this.a.h().b();
        this.E |= !s9.q0(this.c, str);
        this.c = str;
    }

    public final void d(List<String> list) {
        this.a.h().b();
        List<String> list2 = this.v;
        if (!((list2 == null && list == null) ? true : list2 == null ? false : list2.equals(list))) {
            this.E = true;
            this.v = list != null ? new ArrayList(list) : null;
        }
    }

    public final void e(boolean z2) {
        this.a.h().b();
        this.E |= this.o != z2;
        this.o = z2;
    }

    public final String f() {
        this.a.h().b();
        String str = this.D;
        J(null);
        return str;
    }

    public final long g() {
        this.a.h().b();
        return this.p;
    }

    public final boolean h() {
        this.a.h().b();
        return this.q;
    }

    public final boolean i() {
        this.a.h().b();
        return this.r;
    }

    public final Boolean j() {
        this.a.h().b();
        return this.t;
    }

    public final List<String> k() {
        this.a.h().b();
        return this.v;
    }

    public final void l(long j2) {
        this.a.h().b();
        this.E |= this.i != j2;
        this.i = j2;
    }

    public final void m(String str) {
        this.a.h().b();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.E |= !s9.q0(this.d, str);
        this.d = str;
    }

    public final void n(boolean z2) {
        this.a.h().b();
        this.E |= this.q != z2;
        this.q = z2;
    }

    public final String o() {
        this.a.h().b();
        return this.b;
    }

    public final void p(long j2) {
        this.a.h().b();
        this.E |= this.k != j2;
        this.k = j2;
    }

    public final void q(String str) {
        this.a.h().b();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.E |= !s9.q0(this.s, str);
        this.s = str;
    }

    public final void r(boolean z2) {
        this.a.h().b();
        this.E |= this.r != z2;
        this.r = z2;
    }

    public final String s() {
        this.a.h().b();
        return this.c;
    }

    public final void t(long j2) {
        this.a.h().b();
        this.E |= this.m != j2;
        this.m = j2;
    }

    public final void u(String str) {
        this.a.h().b();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.E |= !s9.q0(this.w, str);
        this.w = str;
    }

    public final String v() {
        this.a.h().b();
        return this.d;
    }

    public final void w(long j2) {
        this.a.h().b();
        this.E |= this.n != j2;
        this.n = j2;
    }

    public final void x(String str) {
        this.a.h().b();
        this.E |= !s9.q0(this.e, str);
        this.e = str;
    }

    public final String y() {
        this.a.h().b();
        return this.s;
    }

    public final void z(long j2) {
        this.a.h().b();
        this.E |= this.u != j2;
        this.u = j2;
    }
}

package a1.l0.d;

import a1.l0.k.g;
import b1.h;
import b1.x;
import b1.z;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import p0.d0.g;
import p0.q;
import p0.t;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class e implements Closeable, Flushable {
    public static final String A = A;
    public static final String B = B;
    public static final p0.d0.d x = new p0.d0.d("[a-z0-9_-]{1,120}");
    public static final String y = y;
    public static final String z = z;
    public long f;
    public final File g;
    public final File h;
    public final File i;
    public long j;
    public h k;
    public final LinkedHashMap<String, b> l;
    public int m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public long s;
    public final a1.l0.e.b t;
    public final d u;
    public final a1.l0.j.b v;
    public final File w;

    public final class a {
        public final boolean[] a;
        public boolean b;
        public final b c;

        /* renamed from: a1.l0.d.e$a$a  reason: collision with other inner class name */
        public static final class C0003a extends j implements l<IOException, t> {
            public final /* synthetic */ a g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0003a(a aVar, int i) {
                super(1);
                this.g = aVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // p0.z.b.l
            public t i(IOException iOException) {
                if (iOException != null) {
                    synchronized (e.this) {
                        this.g.c();
                    }
                    return t.a;
                }
                i.f("it");
                throw null;
            }
        }

        public a(b bVar) {
            this.c = bVar;
            this.a = bVar.d ? null : new boolean[2];
        }

        public final void a() {
            synchronized (e.this) {
                if (!this.b) {
                    if (i.a(this.c.e, this)) {
                        e.this.f(this, false);
                    }
                    this.b = true;
                } else {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }

        public final void b() {
            synchronized (e.this) {
                if (!this.b) {
                    if (i.a(this.c.e, this)) {
                        e.this.f(this, true);
                    }
                    this.b = true;
                } else {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }

        public final void c() {
            if (i.a(this.c.e, this)) {
                Objects.requireNonNull(e.this);
                for (int i = 0; i < 2; i++) {
                    try {
                        e.this.v.a(this.c.c.get(i));
                    } catch (IOException unused) {
                    }
                }
                this.c.e = null;
            }
        }

        public final x d(int i) {
            synchronized (e.this) {
                if (!(!this.b)) {
                    throw new IllegalStateException("Check failed.".toString());
                } else if (!i.a(this.c.e, this)) {
                    return new b1.e();
                } else {
                    b bVar = this.c;
                    if (!bVar.d) {
                        boolean[] zArr = this.a;
                        if (zArr != null) {
                            zArr[i] = true;
                        } else {
                            i.e();
                            throw null;
                        }
                    }
                    try {
                        return new f(e.this.v.c(bVar.c.get(i)), new C0003a(this, i));
                    } catch (FileNotFoundException unused) {
                        return new b1.e();
                    }
                }
            }
        }
    }

    public final class b {
        public final long[] a = new long[2];
        public final List<File> b = new ArrayList();
        public final List<File> c = new ArrayList();
        public boolean d;
        public a e;
        public long f;
        public final String g;

        public b(String str) {
            this.g = str;
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < 2; i++) {
                sb.append(i);
                this.b.add(new File(e.this.w, sb.toString()));
                sb.append(".tmp");
                this.c.add(new File(e.this.w, sb.toString()));
                sb.setLength(length);
            }
        }

        public final c a() {
            byte[] bArr = a1.l0.c.a;
            ArrayList<z> arrayList = new ArrayList();
            long[] jArr = (long[]) this.a.clone();
            try {
                Objects.requireNonNull(e.this);
                for (int i = 0; i < 2; i++) {
                    arrayList.add(e.this.v.b(this.b.get(i)));
                }
                return new c(e.this, this.g, this.f, arrayList, jArr);
            } catch (FileNotFoundException unused) {
                for (z zVar : arrayList) {
                    a1.l0.c.d(zVar);
                }
                try {
                    e.this.W(this);
                    return null;
                } catch (IOException unused2) {
                    return null;
                }
            }
        }

        public final void b(h hVar) {
            for (long j : this.a) {
                hVar.y(32).P(j);
            }
        }
    }

    public final class c implements Closeable {
        public final String f;
        public final long g;
        public final List<z> h;
        public final /* synthetic */ e i;

        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: java.util.List<? extends b1.z> */
        /* JADX WARN: Multi-variable type inference failed */
        public c(e eVar, String str, long j, List<? extends z> list, long[] jArr) {
            if (str == null) {
                i.f("key");
                throw null;
            } else if (jArr != null) {
                this.i = eVar;
                this.f = str;
                this.g = j;
                this.h = list;
            } else {
                i.f("lengths");
                throw null;
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (z zVar : this.h) {
                a1.l0.c.d(zVar);
            }
        }
    }

    public static final class d extends a1.l0.e.a {
        public final /* synthetic */ e e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(e eVar, String str) {
            super(str, true);
            this.e = eVar;
        }

        @Override // a1.l0.e.a
        public long a() {
            synchronized (this.e) {
                e eVar = this.e;
                if (!eVar.o || eVar.p) {
                    return -1;
                }
                try {
                    eVar.X();
                } catch (IOException unused) {
                    this.e.q = true;
                }
                try {
                    if (this.e.l()) {
                        this.e.V();
                        this.e.m = 0;
                    }
                } catch (IOException unused2) {
                    e eVar2 = this.e;
                    eVar2.r = true;
                    eVar2.k = p0.a.a.a.u0.m.o1.c.k(new b1.e());
                }
                return -1;
            }
        }
    }

    /* renamed from: a1.l0.d.e$e  reason: collision with other inner class name */
    public static final class C0004e extends j implements l<IOException, t> {
        public final /* synthetic */ e g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0004e(e eVar) {
            super(1);
            this.g = eVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public t i(IOException iOException) {
            if (iOException != null) {
                e eVar = this.g;
                byte[] bArr = a1.l0.c.a;
                eVar.n = true;
                return t.a;
            }
            i.f("it");
            throw null;
        }
    }

    public e(a1.l0.j.b bVar, File file, int i2, int i3, long j2, a1.l0.e.c cVar) {
        if (cVar != null) {
            this.v = bVar;
            this.w = file;
            this.f = j2;
            boolean z2 = false;
            this.l = new LinkedHashMap<>(0, 0.75f, true);
            this.t = cVar.f();
            this.u = new d(this, "OkHttp Cache");
            if (j2 > 0) {
                if (i3 > 0 ? true : z2) {
                    this.g = new File(file, "journal");
                    this.h = new File(file, "journal.tmp");
                    this.i = new File(file, "journal.bkp");
                    return;
                }
                throw new IllegalArgumentException("valueCount <= 0".toString());
            }
            throw new IllegalArgumentException("maxSize <= 0".toString());
        }
        i.f("taskRunner");
        throw null;
    }

    public final void D() {
        this.v.a(this.h);
        Iterator<b> it = this.l.values().iterator();
        while (it.hasNext()) {
            b next = it.next();
            i.b(next, "i.next()");
            b bVar = next;
            int i2 = 0;
            if (bVar.e == null) {
                while (i2 < 2) {
                    this.j += bVar.a[i2];
                    i2++;
                }
            } else {
                bVar.e = null;
                while (i2 < 2) {
                    this.v.a(bVar.b.get(i2));
                    this.v.a(bVar.c.get(i2));
                    i2++;
                }
                it.remove();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00b2, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00b3, code lost:
        o0.k.a.a.y(r1, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00b6, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void N() {
        /*
        // Method dump skipped, instructions count: 183
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.l0.d.e.N():void");
    }

    public final void U(String str) {
        String str2;
        int k2 = g.k(str, ' ', 0, false, 6);
        if (k2 != -1) {
            int i2 = k2 + 1;
            int k3 = g.k(str, ' ', i2, false, 4);
            if (k3 == -1) {
                str2 = str.substring(i2);
                i.b(str2, "(this as java.lang.String).substring(startIndex)");
                String str3 = A;
                if (k2 == str3.length() && g.C(str, str3, false)) {
                    this.l.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i2, k3);
                i.b(str2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            }
            b bVar = this.l.get(str2);
            if (bVar == null) {
                bVar = new b(str2);
                this.l.put(str2, bVar);
            }
            if (k3 != -1) {
                String str4 = y;
                if (k2 == str4.length() && g.C(str, str4, false)) {
                    String substring = str.substring(k3 + 1);
                    i.b(substring, "(this as java.lang.String).substring(startIndex)");
                    List y2 = g.y(substring, new char[]{' '}, false, 0, 6);
                    bVar.d = true;
                    bVar.e = null;
                    int size = y2.size();
                    Objects.requireNonNull(e.this);
                    if (size == 2) {
                        try {
                            int size2 = y2.size();
                            for (int i3 = 0; i3 < size2; i3++) {
                                bVar.a[i3] = Long.parseLong((String) y2.get(i3));
                            }
                            return;
                        } catch (NumberFormatException unused) {
                            throw new IOException("unexpected journal line: " + y2);
                        }
                    } else {
                        throw new IOException("unexpected journal line: " + y2);
                    }
                }
            }
            if (k3 == -1) {
                String str5 = z;
                if (k2 == str5.length() && g.C(str, str5, false)) {
                    bVar.e = new a(bVar);
                    return;
                }
            }
            if (k3 == -1) {
                String str6 = B;
                if (k2 == str6.length() && g.C(str, str6, false)) {
                    return;
                }
            }
            throw new IOException(o0.b.a.a.a.h("unexpected journal line: ", str));
        }
        throw new IOException(o0.b.a.a.a.h("unexpected journal line: ", str));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00b3, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00b4, code lost:
        o0.k.a.a.y(r0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00b7, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void V() {
        /*
        // Method dump skipped, instructions count: 187
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.l0.d.e.V():void");
    }

    public final boolean W(b bVar) {
        a aVar = bVar.e;
        if (aVar != null) {
            aVar.c();
        }
        for (int i2 = 0; i2 < 2; i2++) {
            this.v.a(bVar.b.get(i2));
            long j2 = this.j;
            long[] jArr = bVar.a;
            this.j = j2 - jArr[i2];
            jArr[i2] = 0;
        }
        this.m++;
        h hVar = this.k;
        if (hVar != null) {
            hVar.O(A).y(32).O(bVar.g).y(10);
            this.l.remove(bVar.g);
            if (l()) {
                a1.l0.e.b.d(this.t, this.u, 0, 2);
            }
            return true;
        }
        i.e();
        throw null;
    }

    public final void X() {
        while (this.j > this.f) {
            b next = this.l.values().iterator().next();
            i.b(next, "lruEntries.values.iterator().next()");
            W(next);
        }
        this.q = false;
    }

    public final void Y(String str) {
        if (!x.a(str)) {
            throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
        }
    }

    public final synchronized void a() {
        if (!(!this.p)) {
            throw new IllegalStateException("cache is closed".toString());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.o) {
            if (!this.p) {
                Collection<b> values = this.l.values();
                i.b(values, "lruEntries.values");
                Object[] array = values.toArray(new b[0]);
                if (array != null) {
                    for (b bVar : (b[]) array) {
                        a aVar = bVar.e;
                        if (aVar != null) {
                            if (aVar != null) {
                                aVar.a();
                            } else {
                                i.e();
                                throw null;
                            }
                        }
                    }
                    X();
                    h hVar = this.k;
                    if (hVar != null) {
                        hVar.close();
                        this.k = null;
                        this.p = true;
                        return;
                    }
                    i.e();
                    throw null;
                }
                throw new q("null cannot be cast to non-null type kotlin.Array<T>");
            }
        }
        this.p = true;
    }

    public final synchronized void f(a aVar, boolean z2) {
        b bVar = aVar.c;
        if (i.a(bVar.e, aVar)) {
            if (z2 && !bVar.d) {
                for (int i2 = 0; i2 < 2; i2++) {
                    boolean[] zArr = aVar.a;
                    if (zArr == null) {
                        i.e();
                        throw null;
                    } else if (!zArr[i2]) {
                        aVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                    } else if (!this.v.f(bVar.c.get(i2))) {
                        aVar.a();
                        return;
                    }
                }
            }
            for (int i3 = 0; i3 < 2; i3++) {
                File file = bVar.c.get(i3);
                if (!z2) {
                    this.v.a(file);
                } else if (this.v.f(file)) {
                    File file2 = bVar.b.get(i3);
                    this.v.g(file, file2);
                    long j2 = bVar.a[i3];
                    long h2 = this.v.h(file2);
                    bVar.a[i3] = h2;
                    this.j = (this.j - j2) + h2;
                }
            }
            this.m++;
            bVar.e = null;
            h hVar = this.k;
            if (hVar != null) {
                if (bVar.d || z2) {
                    bVar.d = true;
                    hVar.O(y).y(32);
                    hVar.O(bVar.g);
                    bVar.b(hVar);
                    hVar.y(10);
                    if (z2) {
                        long j3 = this.s;
                        this.s = 1 + j3;
                        bVar.f = j3;
                    }
                } else {
                    this.l.remove(bVar.g);
                    hVar.O(A).y(32);
                    hVar.O(bVar.g);
                    hVar.y(10);
                }
                hVar.flush();
                if (this.j > this.f || l()) {
                    a1.l0.e.b.d(this.t, this.u, 0, 2);
                }
                return;
            }
            i.e();
            throw null;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.o) {
            a();
            X();
            h hVar = this.k;
            if (hVar != null) {
                hVar.flush();
            } else {
                i.e();
                throw null;
            }
        }
    }

    public final synchronized a g(String str, long j2) {
        if (str != null) {
            i();
            a();
            Y(str);
            b bVar = this.l.get(str);
            if (j2 != -1 && (bVar == null || bVar.f != j2)) {
                return null;
            }
            if ((bVar != null ? bVar.e : null) != null) {
                return null;
            }
            if (this.q || this.r) {
                a1.l0.e.b.d(this.t, this.u, 0, 2);
                return null;
            }
            h hVar = this.k;
            if (hVar != null) {
                hVar.O(z).y(32).O(str).y(10);
                hVar.flush();
                if (this.n) {
                    return null;
                }
                if (bVar == null) {
                    bVar = new b(str);
                    this.l.put(str, bVar);
                }
                a aVar = new a(bVar);
                bVar.e = aVar;
                return aVar;
            }
            i.e();
            throw null;
        }
        i.f("key");
        throw null;
    }

    public final synchronized c h(String str) {
        if (str != null) {
            i();
            a();
            Y(str);
            b bVar = this.l.get(str);
            if (bVar == null) {
                return null;
            }
            i.b(bVar, "lruEntries[key] ?: return null");
            if (!bVar.d) {
                return null;
            }
            c a2 = bVar.a();
            if (a2 == null) {
                return null;
            }
            this.m++;
            h hVar = this.k;
            if (hVar != null) {
                hVar.O(B).y(32).O(str).y(10);
                if (l()) {
                    a1.l0.e.b.d(this.t, this.u, 0, 2);
                }
                return a2;
            }
            i.e();
            throw null;
        }
        i.f("key");
        throw null;
    }

    public final synchronized void i() {
        byte[] bArr = a1.l0.c.a;
        if (!this.o) {
            if (this.v.f(this.i)) {
                if (this.v.f(this.g)) {
                    this.v.a(this.i);
                } else {
                    this.v.g(this.i, this.g);
                }
            }
            if (this.v.f(this.g)) {
                try {
                    N();
                    D();
                    this.o = true;
                    return;
                } catch (IOException e) {
                    g.a aVar = a1.l0.k.g.c;
                    a1.l0.k.g gVar = a1.l0.k.g.a;
                    gVar.k("DiskLruCache " + this.w + " is corrupt: " + e.getMessage() + ", removing", 5, e);
                    close();
                    this.v.d(this.w);
                    this.p = false;
                } catch (Throwable th) {
                    this.p = false;
                    throw th;
                }
            }
            V();
            this.o = true;
        }
    }

    public final boolean l() {
        int i2 = this.m;
        return i2 >= 2000 && i2 >= this.l.size();
    }

    public final h u() {
        return p0.a.a.a.u0.m.o1.c.k(new f(this.v.e(this.g), new C0004e(this)));
    }
}

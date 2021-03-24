package a1.l0.k;

import a1.b0;
import a1.l0.k.b;
import a1.l0.k.c;
import a1.l0.k.h.g;
import a1.l0.k.h.h;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import p0.z.c.f;
import p0.z.c.i;

public final class a extends g {
    public static final boolean e = (b.f && Build.VERSION.SDK_INT >= 29);
    public static final C0008a f = new C0008a(null);
    public final List<h> d;

    /* renamed from: a1.l0.k.a$a  reason: collision with other inner class name */
    public static final class C0008a {
        public C0008a(f fVar) {
        }
    }

    static {
        b.a aVar = b.h;
    }

    public a() {
        h[] hVarArr = new h[3];
        b.a aVar = b.h;
        a1.l0.k.h.f fVar = null;
        hVarArr[0] = b.f && Build.VERSION.SDK_INT >= 29 ? new a1.l0.k.h.b() : null;
        c.a aVar2 = c.f;
        hVarArr[1] = c.e ? new a1.l0.k.h.f() : fVar;
        hVarArr[2] = new g("com.google.android.gms.org.conscrypt");
        List D = p0.v.f.D(hVarArr);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) D).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((h) next).c()) {
                arrayList.add(next);
            }
        }
        this.d = arrayList;
    }

    @Override // a1.l0.k.g
    public a1.l0.m.c b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        a1.l0.k.h.a aVar = null;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        if (x509TrustManagerExtensions != null) {
            aVar = new a1.l0.k.h.a(x509TrustManager, x509TrustManagerExtensions);
        }
        return aVar != null ? aVar : super.b(x509TrustManager);
    }

    @Override // a1.l0.k.g
    public void e(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        T t = null;
        if (list != null) {
            Iterator<T> it = this.d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                T next = it.next();
                if (next.b(sSLSocket)) {
                    t = next;
                    break;
                }
            }
            T t2 = t;
            if (t2 != null) {
                t2.d(sSLSocket, str, list);
                return;
            }
            return;
        }
        i.f("protocols");
        throw null;
    }

    @Override // a1.l0.k.g
    public String h(SSLSocket sSLSocket) {
        T t;
        Iterator<T> it = this.d.iterator();
        while (true) {
            if (!it.hasNext()) {
                t = null;
                break;
            }
            t = it.next();
            if (t.b(sSLSocket)) {
                break;
            }
        }
        T t2 = t;
        if (t2 != null) {
            return t2.a(sSLSocket);
        }
        return null;
    }

    @Override // a1.l0.k.g
    public boolean j(String str) {
        if (str != null) {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
        }
        i.f("hostname");
        throw null;
    }

    @Override // a1.l0.k.g
    public void k(String str, int i, Throwable th) {
        if (str != null) {
            p0.a.a.a.u0.m.o1.c.d(i, str, th);
        } else {
            i.f("message");
            throw null;
        }
    }
}

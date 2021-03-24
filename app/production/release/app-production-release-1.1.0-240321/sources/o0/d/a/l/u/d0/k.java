package o0.d.a.l.u.d0;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;
import o0.d.a.l.m;
import o0.d.a.r.g;
import o0.d.a.r.j;
import o0.d.a.r.k.a;
import o0.d.a.r.k.d;
import u0.h.i.c;

public class k {
    public final g<m, String> a = new g<>(1000);
    public final c<b> b = o0.d.a.r.k.a.a(10, new a(this));

    public class a implements a.b<b> {
        public a(k kVar) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // o0.d.a.r.k.a.b
        public b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static final class b implements a.d {
        public final MessageDigest f;
        public final d g = new d.b();

        public b(MessageDigest messageDigest) {
            this.f = messageDigest;
        }

        @Override // o0.d.a.r.k.a.d
        public d m() {
            return this.g;
        }
    }

    public String a(m mVar) {
        String a2;
        synchronized (this.a) {
            a2 = this.a.a(mVar);
        }
        if (a2 == null) {
            b b2 = this.b.b();
            Objects.requireNonNull(b2, "Argument must not be null");
            b bVar = b2;
            try {
                mVar.b(bVar.f);
                byte[] digest = bVar.f.digest();
                char[] cArr = j.b;
                synchronized (cArr) {
                    for (int i = 0; i < digest.length; i++) {
                        int i2 = digest[i] & 255;
                        int i3 = i * 2;
                        char[] cArr2 = j.a;
                        cArr[i3] = cArr2[i2 >>> 4];
                        cArr[i3 + 1] = cArr2[i2 & 15];
                    }
                    a2 = new String(cArr);
                }
            } finally {
                this.b.a(bVar);
            }
        }
        synchronized (this.a) {
            this.a.d(mVar, a2);
        }
        return a2;
    }
}

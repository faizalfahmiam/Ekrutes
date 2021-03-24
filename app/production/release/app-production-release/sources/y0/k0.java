package y0;

import n0.z.c.f;
import n0.z.c.i;

public enum k0 {
    TLS_1_3("TLSv1.3"),
    TLS_1_2("TLSv1.2"),
    TLS_1_1("TLSv1.1"),
    TLS_1_0("TLSv1"),
    SSL_3_0("SSLv3");
    
    public static final a m = new a(null);
    public final String f;

    public static final class a {
        public a(f fVar) {
        }

        public final k0 a(String str) {
            if (str != null) {
                int hashCode = str.hashCode();
                if (hashCode != 79201641) {
                    if (hashCode != 79923350) {
                        switch (hashCode) {
                            case -503070503:
                                if (str.equals("TLSv1.1")) {
                                    return k0.TLS_1_1;
                                }
                                break;
                            case -503070502:
                                if (str.equals("TLSv1.2")) {
                                    return k0.TLS_1_2;
                                }
                                break;
                            case -503070501:
                                if (str.equals("TLSv1.3")) {
                                    return k0.TLS_1_3;
                                }
                                break;
                        }
                    } else if (str.equals("TLSv1")) {
                        return k0.TLS_1_0;
                    }
                } else if (str.equals("SSLv3")) {
                    return k0.SSL_3_0;
                }
                throw new IllegalArgumentException(m0.b.a.a.a.h("Unexpected TLS version: ", str));
            }
            i.f("javaName");
            throw null;
        }
    }

    /* access modifiers changed from: public */
    k0(String str) {
        this.f = str;
    }
}

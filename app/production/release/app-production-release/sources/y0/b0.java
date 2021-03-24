package y0;

import n0.z.c.f;

public enum b0 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");
    
    public static final a n = new a(null);
    public final String f;

    public static final class a {
        public a(f fVar) {
        }
    }

    /* access modifiers changed from: public */
    b0(String str) {
        this.f = str;
    }

    public String toString() {
        return this.f;
    }
}

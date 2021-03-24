package o0.h.b.l;

public interface c {

    public enum a {
        NONE(0),
        SDK(1),
        GLOBAL(2),
        COMBINED(3);
        
        public final int f;

        /* access modifiers changed from: public */
        a(int i) {
            this.f = i;
        }
    }

    a a(String str);
}

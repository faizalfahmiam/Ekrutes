package p0.a.a.a.u0.m.n1;

import com.karumi.dexter.BuildConfig;

public enum n {
    IN("in"),
    OUT("out"),
    INV(BuildConfig.FLAVOR);
    
    public final String f;

    /* access modifiers changed from: public */
    n(String str) {
        this.f = str;
    }

    public String toString() {
        return this.f;
    }
}

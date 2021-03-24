package n0.a.a.a.u0.m;

import com.karumi.dexter.BuildConfig;

public enum j1 {
    INVARIANT(BuildConfig.FLAVOR, true, true, 0),
    IN_VARIANCE("in", true, false, -1),
    OUT_VARIANCE("out", false, true, 1);
    
    public final String f;
    public final boolean g;

    /* access modifiers changed from: public */
    j1(String str, boolean z, boolean z2, int i) {
        this.f = str;
        this.g = z2;
    }

    public String toString() {
        return this.f;
    }
}

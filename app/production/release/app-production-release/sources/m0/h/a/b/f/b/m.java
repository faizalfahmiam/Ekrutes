package m0.h.a.b.f.b;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import m0.g.a.a.c;
import m0.h.a.b.b.m.m.a;

public final class m extends a implements Iterable<String> {
    public static final Parcelable.Creator<m> CREATOR = new o();
    public final Bundle f;

    public m(Bundle bundle) {
        this.f = bundle;
    }

    public final String A(String str) {
        return this.f.getString(str);
    }

    public final Object g(String str) {
        return this.f.get(str);
    }

    public final Bundle h() {
        return new Bundle(this.f);
    }

    public final Long i(String str) {
        return Long.valueOf(this.f.getLong(str));
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new l(this);
    }

    public final String toString() {
        return this.f.toString();
    }

    public final void writeToParcel(Parcel parcel, int i) {
        int L = c.L(parcel, 20293);
        c.G(parcel, 2, h(), false);
        c.Q(parcel, L);
    }

    public final Double z(String str) {
        return Double.valueOf(this.f.getDouble(str));
    }
}

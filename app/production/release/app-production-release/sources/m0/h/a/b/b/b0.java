package m0.h.a.b.b;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import java.util.Objects;
import javax.annotation.Nullable;
import m0.g.a.a.c;
import m0.h.a.b.b.m.m.a;
import m0.h.a.b.b.m.v;
import m0.h.a.b.b.m.w;
import m0.h.a.b.c.b;

public final class b0 extends a {
    public static final Parcelable.Creator<b0> CREATOR = new c0();
    public final String f;
    @Nullable
    public final v g;
    public final boolean h;
    public final boolean i;

    public b0(String str, @Nullable IBinder iBinder, boolean z, boolean z2) {
        this.f = str;
        w wVar = null;
        if (iBinder != null) {
            try {
                int i2 = v.b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
                m0.h.a.b.c.a b = (queryLocalInterface instanceof v ? (v) queryLocalInterface : new w(iBinder)).b();
                byte[] bArr = b == null ? null : (byte[]) b.H(b);
                if (bArr != null) {
                    wVar = new w(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e);
            }
        }
        this.g = wVar;
        this.h = z;
        this.i = z2;
    }

    public b0(String str, @Nullable v vVar, boolean z, boolean z2) {
        this.f = str;
        this.g = vVar;
        this.h = z;
        this.i = z2;
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        int L = c.L(parcel, 20293);
        c.J(parcel, 1, this.f, false);
        v vVar = this.g;
        if (vVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            vVar = null;
        } else {
            Objects.requireNonNull(vVar);
        }
        c.H(parcel, 2, vVar, false);
        boolean z = this.h;
        c.R(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.i;
        c.R(parcel, 4, 4);
        parcel.writeInt(z2 ? 1 : 0);
        c.Q(parcel, L);
    }
}

package m0.h.a.b.b;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import m0.g.a.a.c;
import m0.h.a.b.c.a;
import m0.h.a.b.e.c.b;

public abstract class v extends b implements m0.h.a.b.b.m.v {
    public static final /* synthetic */ int b = 0;
    public int a;

    public v(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData");
        c.a(bArr.length == 25);
        this.a = Arrays.hashCode(bArr);
    }

    public static byte[] H(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    @Override // m0.h.a.b.e.c.b
    public final boolean F(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            a b2 = b();
            parcel2.writeNoException();
            m0.h.a.b.e.c.c.b(parcel2, b2);
            return true;
        } else if (i != 2) {
            return false;
        } else {
            int i3 = this.a;
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
    }

    public abstract byte[] G();

    @Override // m0.h.a.b.b.m.v
    public final a b() {
        return new m0.h.a.b.c.b(G());
    }

    @Override // m0.h.a.b.b.m.v
    public final int c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        a b2;
        if (obj != null && (obj instanceof m0.h.a.b.b.m.v)) {
            try {
                m0.h.a.b.b.m.v vVar = (m0.h.a.b.b.m.v) obj;
                if (vVar.c() == this.a && (b2 = vVar.b()) != null) {
                    return Arrays.equals(G(), (byte[]) m0.h.a.b.c.b.H(b2));
                }
                return false;
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    public int hashCode() {
        return this.a;
    }
}

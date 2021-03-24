package o0.h.a.b.f.b;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
import o0.h.a.b.e.e.a;
import o0.h.a.b.e.e.w;

public final class q3 extends a implements o3 {
    public q3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // o0.h.a.b.f.b.o3
    public final void A(long j, String str, String str2, String str3) {
        Parcel F = F();
        F.writeLong(j);
        F.writeString(str);
        F.writeString(str2);
        F.writeString(str3);
        H(10, F);
    }

    @Override // o0.h.a.b.f.b.o3
    public final void B(w9 w9Var) {
        Parcel F = F();
        w.c(F, w9Var);
        H(18, F);
    }

    @Override // o0.h.a.b.f.b.o3
    public final List<fa> C(String str, String str2, String str3) {
        Parcel F = F();
        F.writeString(str);
        F.writeString(str2);
        F.writeString(str3);
        Parcel G = G(17, F);
        ArrayList createTypedArrayList = G.createTypedArrayList(fa.CREATOR);
        G.recycle();
        return createTypedArrayList;
    }

    @Override // o0.h.a.b.f.b.o3
    public final List<fa> D(String str, String str2, w9 w9Var) {
        Parcel F = F();
        F.writeString(str);
        F.writeString(str2);
        w.c(F, w9Var);
        Parcel G = G(16, F);
        ArrayList createTypedArrayList = G.createTypedArrayList(fa.CREATOR);
        G.recycle();
        return createTypedArrayList;
    }

    @Override // o0.h.a.b.f.b.o3
    public final void E(r9 r9Var, w9 w9Var) {
        Parcel F = F();
        w.c(F, r9Var);
        w.c(F, w9Var);
        H(2, F);
    }

    @Override // o0.h.a.b.f.b.o3
    public final List<r9> g(String str, String str2, boolean z, w9 w9Var) {
        Parcel F = F();
        F.writeString(str);
        F.writeString(str2);
        ClassLoader classLoader = w.a;
        F.writeInt(z ? 1 : 0);
        w.c(F, w9Var);
        Parcel G = G(14, F);
        ArrayList createTypedArrayList = G.createTypedArrayList(r9.CREATOR);
        G.recycle();
        return createTypedArrayList;
    }

    @Override // o0.h.a.b.f.b.o3
    public final void h(fa faVar, w9 w9Var) {
        Parcel F = F();
        w.c(F, faVar);
        w.c(F, w9Var);
        H(12, F);
    }

    @Override // o0.h.a.b.f.b.o3
    public final void i(w9 w9Var) {
        Parcel F = F();
        w.c(F, w9Var);
        H(4, F);
    }

    @Override // o0.h.a.b.f.b.o3
    public final void l(n nVar, w9 w9Var) {
        Parcel F = F();
        w.c(F, nVar);
        w.c(F, w9Var);
        H(1, F);
    }

    @Override // o0.h.a.b.f.b.o3
    public final void p(w9 w9Var) {
        Parcel F = F();
        w.c(F, w9Var);
        H(6, F);
    }

    @Override // o0.h.a.b.f.b.o3
    public final List<r9> q(String str, String str2, String str3, boolean z) {
        Parcel F = F();
        F.writeString(str);
        F.writeString(str2);
        F.writeString(str3);
        ClassLoader classLoader = w.a;
        F.writeInt(z ? 1 : 0);
        Parcel G = G(15, F);
        ArrayList createTypedArrayList = G.createTypedArrayList(r9.CREATOR);
        G.recycle();
        return createTypedArrayList;
    }

    @Override // o0.h.a.b.f.b.o3
    public final String u(w9 w9Var) {
        Parcel F = F();
        w.c(F, w9Var);
        Parcel G = G(11, F);
        String readString = G.readString();
        G.recycle();
        return readString;
    }

    @Override // o0.h.a.b.f.b.o3
    public final void v(Bundle bundle, w9 w9Var) {
        Parcel F = F();
        w.c(F, bundle);
        w.c(F, w9Var);
        H(19, F);
    }

    @Override // o0.h.a.b.f.b.o3
    public final byte[] y(n nVar, String str) {
        Parcel F = F();
        w.c(F, nVar);
        F.writeString(str);
        Parcel G = G(9, F);
        byte[] createByteArray = G.createByteArray();
        G.recycle();
        return createByteArray;
    }
}

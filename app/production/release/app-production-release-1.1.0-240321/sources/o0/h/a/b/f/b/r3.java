package o0.h.a.b.f.b;

import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import o0.g.a.a.c;
import o0.h.a.b.e.e.w;
import o0.h.a.b.e.e.w0;

public abstract class r3 extends w0 implements o3 {
    public r3() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // o0.h.a.b.e.e.w0
    public final boolean F(int i, Parcel parcel, Parcel parcel2, int i2) {
        ArrayList arrayList;
        Object obj;
        boolean z = false;
        switch (i) {
            case 1:
                ((g5) this).l((n) w.a(parcel, n.CREATOR), (w9) w.a(parcel, w9.CREATOR));
                parcel2.writeNoException();
                break;
            case 2:
                r9 r9Var = (r9) w.a(parcel, r9.CREATOR);
                w9 w9Var = (w9) w.a(parcel, w9.CREATOR);
                g5 g5Var = (g5) this;
                Objects.requireNonNull(r9Var, "null reference");
                g5Var.J(w9Var);
                g5Var.H(new s5(g5Var, r9Var, w9Var));
                parcel2.writeNoException();
                break;
            case 3:
            case 8:
            default:
                return false;
            case 4:
                w9 w9Var2 = (w9) w.a(parcel, w9.CREATOR);
                g5 g5Var2 = (g5) this;
                g5Var2.J(w9Var2);
                g5Var2.H(new u5(g5Var2, w9Var2));
                parcel2.writeNoException();
                break;
            case 5:
                n nVar = (n) w.a(parcel, n.CREATOR);
                String readString = parcel.readString();
                parcel.readString();
                g5 g5Var3 = (g5) this;
                Objects.requireNonNull(nVar, "null reference");
                c.e(readString);
                g5Var3.I(readString, true);
                g5Var3.H(new q5(g5Var3, nVar, readString));
                parcel2.writeNoException();
                break;
            case 6:
                w9 w9Var3 = (w9) w.a(parcel, w9.CREATOR);
                g5 g5Var4 = (g5) this;
                g5Var4.J(w9Var3);
                g5Var4.H(new i5(g5Var4, w9Var3));
                parcel2.writeNoException();
                break;
            case 7:
                w9 w9Var4 = (w9) w.a(parcel, w9.CREATOR);
                if (parcel.readInt() != 0) {
                    z = true;
                }
                g5 g5Var5 = (g5) this;
                g5Var5.J(w9Var4);
                try {
                    List<t9> list = (List) ((FutureTask) g5Var5.a.h().t(new r5(g5Var5, w9Var4))).get();
                    arrayList = new ArrayList(list.size());
                    for (t9 t9Var : list) {
                        if (z || !s9.s0(t9Var.c)) {
                            arrayList.add(new r9(t9Var));
                        }
                    }
                } catch (InterruptedException | ExecutionException e) {
                    g5Var5.a.j().f.c("Failed to get user properties. appId", w3.s(w9Var4.f), e);
                    arrayList = null;
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                break;
            case 9:
                byte[] y = ((g5) this).y((n) w.a(parcel, n.CREATOR), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeByteArray(y);
                break;
            case 10:
                ((g5) this).A(parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                break;
            case 11:
                String u = ((g5) this).u((w9) w.a(parcel, w9.CREATOR));
                parcel2.writeNoException();
                parcel2.writeString(u);
                break;
            case 12:
                ((g5) this).h((fa) w.a(parcel, fa.CREATOR), (w9) w.a(parcel, w9.CREATOR));
                parcel2.writeNoException();
                break;
            case 13:
                ((g5) this).G((fa) w.a(parcel, fa.CREATOR));
                parcel2.writeNoException();
                break;
            case 14:
                String readString2 = parcel.readString();
                String readString3 = parcel.readString();
                ClassLoader classLoader = w.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                obj = ((g5) this).g(readString2, readString3, z, (w9) w.a(parcel, w9.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(obj);
                break;
            case 15:
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                String readString6 = parcel.readString();
                ClassLoader classLoader2 = w.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                obj = ((g5) this).q(readString4, readString5, readString6, z);
                parcel2.writeNoException();
                parcel2.writeTypedList(obj);
                break;
            case 16:
                obj = ((g5) this).D(parcel.readString(), parcel.readString(), (w9) w.a(parcel, w9.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(obj);
                break;
            case 17:
                obj = ((g5) this).C(parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeTypedList(obj);
                break;
            case 18:
                w9 w9Var5 = (w9) w.a(parcel, w9.CREATOR);
                g5 g5Var6 = (g5) this;
                g5Var6.I(w9Var5.f, false);
                g5Var6.H(new o5(g5Var6, w9Var5));
                parcel2.writeNoException();
                break;
            case 19:
                ((g5) this).v((Bundle) w.a(parcel, Bundle.CREATOR), (w9) w.a(parcel, w9.CREATOR));
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}

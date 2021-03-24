package o0.g.a.a;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Objects;
import o0.h.a.b.b.m.m.b;
import o0.h.a.b.b.n.a;

public final class c {
    public static a a;

    public static int A(Parcel parcel, int i) {
        N(parcel, i, 4);
        return parcel.readInt();
    }

    public static long B(Parcel parcel, int i) {
        N(parcel, i, 8);
        return parcel.readLong();
    }

    public static int C(Parcel parcel, int i) {
        return (i & -65536) != -65536 ? (i >> 16) & 65535 : parcel.readInt();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [o0.h.a.a.i.e$a] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static <TInput, TResult, TException extends java.lang.Throwable> TResult D(int r5, TInput r6, o0.h.a.a.i.c<TInput, TResult, TException> r7, o0.h.a.a.j.r.a<TInput, TResult> r8) {
        /*
            r8 = 1
            if (r5 >= r8) goto L_0x0008
            java.lang.Object r5 = r7.a(r6)
            return r5
        L_0x0008:
            java.lang.Object r0 = r7.a(r6)
            o0.h.a.a.i.e$a r6 = (o0.h.a.a.i.e.a) r6
            r1 = r0
            o0.h.a.a.i.e$b r1 = (o0.h.a.a.i.e.b) r1
            java.net.URL r2 = r1.b
            if (r2 == 0) goto L_0x0029
            java.lang.String r3 = "CctTransportBackend"
            java.lang.String r4 = "Following redirect to: %s"
            q(r3, r4, r2)
            java.net.URL r1 = r1.b
            o0.h.a.a.i.e$a r2 = new o0.h.a.a.i.e$a
            o0.h.a.a.i.b.j r3 = r6.b
            java.lang.String r6 = r6.c
            r2.<init>(r1, r3, r6)
            r6 = r2
            goto L_0x002a
        L_0x0029:
            r6 = 0
        L_0x002a:
            if (r6 == 0) goto L_0x0030
            int r5 = r5 + -1
            if (r5 >= r8) goto L_0x0008
        L_0x0030:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.g.a.a.c.D(int, java.lang.Object, o0.h.a.a.i.c, o0.h.a.a.j.r.a):java.lang.Object");
    }

    public static void E(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + C(parcel, i));
    }

    public static int F(Parcel parcel) {
        int readInt = parcel.readInt();
        int C = C(parcel, readInt);
        int dataPosition = parcel.dataPosition();
        if ((65535 & readInt) != 20293) {
            String valueOf = String.valueOf(Integer.toHexString(readInt));
            throw new b(valueOf.length() != 0 ? "Expected object header. Got 0x".concat(valueOf) : new String("Expected object header. Got 0x"), parcel);
        }
        int i = C + dataPosition;
        if (i >= dataPosition && i <= parcel.dataSize()) {
            return i;
        }
        StringBuilder sb = new StringBuilder(54);
        sb.append("Size read is invalid start=");
        sb.append(dataPosition);
        sb.append(" end=");
        sb.append(i);
        throw new b(sb.toString(), parcel);
    }

    public static void G(Parcel parcel, int i, Bundle bundle, boolean z) {
        if (bundle != null) {
            int L = L(parcel, i);
            parcel.writeBundle(bundle);
            Q(parcel, L);
        } else if (z) {
            R(parcel, i, 0);
        }
    }

    public static void H(Parcel parcel, int i, IBinder iBinder, boolean z) {
        if (iBinder != null) {
            int L = L(parcel, i);
            parcel.writeStrongBinder(iBinder);
            Q(parcel, L);
        } else if (z) {
            R(parcel, i, 0);
        }
    }

    public static void I(Parcel parcel, int i, Parcelable parcelable, int i2, boolean z) {
        if (parcelable != null) {
            int L = L(parcel, i);
            parcelable.writeToParcel(parcel, i2);
            Q(parcel, L);
        } else if (z) {
            R(parcel, i, 0);
        }
    }

    public static void J(Parcel parcel, int i, String str, boolean z) {
        if (str != null) {
            int L = L(parcel, i);
            parcel.writeString(str);
            Q(parcel, L);
        } else if (z) {
            R(parcel, i, 0);
        }
    }

    public static <T extends Parcelable> void K(Parcel parcel, int i, T[] tArr, int i2, boolean z) {
        if (tArr != null) {
            int L = L(parcel, i);
            int length = tArr.length;
            parcel.writeInt(length);
            for (T t : tArr) {
                if (t == null) {
                    parcel.writeInt(0);
                } else {
                    O(parcel, t, i2);
                }
            }
            Q(parcel, L);
        } else if (z) {
            R(parcel, i, 0);
        }
    }

    public static int L(Parcel parcel, int i) {
        parcel.writeInt(i | -65536);
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static String M(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    public static void N(Parcel parcel, int i, int i2) {
        int C = C(parcel, i);
        if (C != i2) {
            String hexString = Integer.toHexString(C);
            StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 46);
            sb.append("Expected size ");
            sb.append(i2);
            sb.append(" got ");
            sb.append(C);
            sb.append(" (0x");
            sb.append(hexString);
            sb.append(")");
            throw new b(sb.toString(), parcel);
        }
    }

    public static <T extends Parcelable> void O(Parcel parcel, T t, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int dataPosition2 = parcel.dataPosition();
        t.writeToParcel(parcel, i);
        int dataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(dataPosition);
        parcel.writeInt(dataPosition3 - dataPosition2);
        parcel.setDataPosition(dataPosition3);
    }

    public static void P(Parcel parcel, int i, int i2) {
        if (i != i2) {
            String hexString = Integer.toHexString(i);
            StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 46);
            sb.append("Expected size ");
            sb.append(i2);
            sb.append(" got ");
            sb.append(i);
            sb.append(" (0x");
            sb.append(hexString);
            sb.append(")");
            throw new b(sb.toString(), parcel);
        }
    }

    public static void Q(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(dataPosition - i);
        parcel.setDataPosition(dataPosition);
    }

    public static void R(Parcel parcel, int i, int i2) {
        if (i2 >= 65535) {
            parcel.writeInt(i | -65536);
            parcel.writeInt(i2);
            return;
        }
        parcel.writeInt(i | (i2 << 16));
    }

    public static void a(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void b(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void c(Handler handler) {
        if (Looper.myLooper() != handler.getLooper()) {
            throw new IllegalStateException("Must be called on the handler thread");
        }
    }

    public static void d(String str) {
        if (!(Looper.getMainLooper() == Looper.myLooper())) {
            throw new IllegalStateException(str);
        }
    }

    public static String e(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException("Given String is empty or null");
    }

    public static String f(String str, Object obj) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    public static void g(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IllegalStateException(str);
        }
    }

    public static <T> T h(T t) {
        Objects.requireNonNull(t, "null reference");
        return t;
    }

    public static <T> T i(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public static void j(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static void k(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static Bundle l(Parcel parcel, int i) {
        int C = C(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (C == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + C);
        return readBundle;
    }

    public static <T extends Parcelable> T m(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int C = C(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (C == 0) {
            return null;
        }
        T createFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + C);
        return createFromParcel;
    }

    public static String n(Parcel parcel, int i) {
        int C = C(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (C == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + C);
        return readString;
    }

    public static ArrayList<String> o(Parcel parcel, int i) {
        int C = C(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (C == 0) {
            return null;
        }
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(dataPosition + C);
        return createStringArrayList;
    }

    public static <T> T[] p(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int C = C(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (C == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + C);
        return tArr;
    }

    public static void q(String str, String str2, Object obj) {
        Log.d(w(str), String.format(str2, obj));
    }

    public static void r(String str, String str2, Object... objArr) {
        Log.d(w(str), String.format(str2, objArr));
    }

    public static void s(String str, String str2, Throwable th) {
        Log.e(w(str), str2, th);
    }

    public static void t(Parcel parcel, int i) {
        if (parcel.dataPosition() != i) {
            throw new b(o0.b.a.a.a.G(37, "Overread allowed size end=", i), parcel);
        }
    }

    public static boolean u(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static String v(PowerManager.WakeLock wakeLock, String str) {
        String valueOf = String.valueOf(String.valueOf(((long) System.identityHashCode(wakeLock)) | (((long) Process.myPid()) << 32)));
        String str2 = null;
        if (TextUtils.isEmpty(null)) {
            str2 = BuildConfig.FLAVOR;
        }
        String valueOf2 = String.valueOf(str2);
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    public static String w(String str) {
        return o0.b.a.a.a.h("TransportRuntime.", str);
    }

    public static void x(String str, String str2) {
        Log.i(w(str), str2);
    }

    public static boolean y(Parcel parcel, int i) {
        N(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static IBinder z(Parcel parcel, int i) {
        int C = C(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (C == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + C);
        return readStrongBinder;
    }
}

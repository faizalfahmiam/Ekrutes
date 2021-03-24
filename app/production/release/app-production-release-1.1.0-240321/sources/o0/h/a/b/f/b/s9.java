package o0.h.a.b.f.b;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.karumi.dexter.BuildConfig;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import o0.g.a.a.c;
import o0.h.a.b.b.f;
import o0.h.a.b.b.i;
import o0.h.a.b.b.p.d;
import o0.h.a.b.b.q.b;
import o0.h.a.b.e.e.h8;
import o0.h.a.b.e.e.hc;
import o0.h.a.b.e.e.x9;

public final class s9 extends y5 {
    public static final String[] g = {"firebase_", "google_", "ga_"};
    public static final String[] h = {"_err"};
    public SecureRandom c;
    public final AtomicLong d = new AtomicLong(0);
    public int e;
    public Integer f = null;

    public s9(a5 a5Var) {
        super(a5Var);
    }

    public static String D(String str, int i, boolean z) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i) {
            return str;
        }
        if (z) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i))).concat("...");
        }
        return null;
    }

    public static void E(Bundle bundle, int i, String str, Object obj) {
        if (j0(bundle, i)) {
            bundle.putString("_ev", D(str, 40, true));
            if (obj == null) {
                return;
            }
            if ((obj instanceof String) || (obj instanceof CharSequence)) {
                bundle.putLong("_el", (long) String.valueOf(obj).length());
            }
        }
    }

    public static boolean R(Context context) {
        Objects.requireNonNull(context, "null reference");
        return i0(context, Build.VERSION.SDK_INT >= 24 ? "com.google.android.gms.measurement.AppMeasurementJobService" : "com.google.android.gms.measurement.AppMeasurementService");
    }

    public static boolean S(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        return "android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra);
    }

    public static boolean T(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public static boolean U(String str) {
        c.e(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static boolean a0(String str, String str2, String str3, String str4) {
        boolean isEmpty = TextUtils.isEmpty(str);
        boolean isEmpty2 = TextUtils.isEmpty(str2);
        if (!isEmpty && !isEmpty2) {
            return !str.equals(str2);
        }
        if (isEmpty && isEmpty2) {
            return (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) ? !TextUtils.isEmpty(str4) : !str3.equals(str4);
        }
        if (isEmpty || !isEmpty2) {
            return TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
        if (TextUtils.isEmpty(str4)) {
            return false;
        }
        return TextUtils.isEmpty(str3) || !str3.equals(str4);
    }

    public static boolean b0(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (q0(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] d0(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(obtain, 0);
            return obtain.marshall();
        } finally {
            obtain.recycle();
        }
    }

    public static ArrayList<Bundle> h0(List<fa> list) {
        if (list == null) {
            return new ArrayList<>(0);
        }
        ArrayList<Bundle> arrayList = new ArrayList<>(list.size());
        for (fa faVar : list) {
            Bundle bundle = new Bundle();
            bundle.putString("app_id", faVar.f);
            bundle.putString("origin", faVar.g);
            bundle.putLong("creation_timestamp", faVar.i);
            bundle.putString("name", faVar.h.g);
            d.F(bundle, faVar.h.g());
            bundle.putBoolean("active", faVar.j);
            String str = faVar.k;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            n nVar = faVar.l;
            if (nVar != null) {
                bundle.putString("timed_out_event_name", nVar.f);
                m mVar = faVar.l.g;
                if (mVar != null) {
                    bundle.putBundle("timed_out_event_params", mVar.h());
                }
            }
            bundle.putLong("trigger_timeout", faVar.m);
            n nVar2 = faVar.n;
            if (nVar2 != null) {
                bundle.putString("triggered_event_name", nVar2.f);
                m mVar2 = faVar.n.g;
                if (mVar2 != null) {
                    bundle.putBundle("triggered_event_params", mVar2.h());
                }
            }
            bundle.putLong("triggered_timestamp", faVar.h.h);
            bundle.putLong("time_to_live", faVar.o);
            n nVar3 = faVar.p;
            if (nVar3 != null) {
                bundle.putString("expired_event_name", nVar3.f);
                m mVar3 = faVar.p.g;
                if (mVar3 != null) {
                    bundle.putBundle("expired_event_params", mVar3.h());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean i0(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean j0(Bundle bundle, int i) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", (long) i);
        return true;
    }

    public static Bundle[] m0(Object obj) {
        Object[] array;
        if (obj instanceof Bundle) {
            return new Bundle[]{(Bundle) obj};
        }
        if (obj instanceof Parcelable[]) {
            Parcelable[] parcelableArr = (Parcelable[]) obj;
            array = Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
        } else if (!(obj instanceof ArrayList)) {
            return null;
        } else {
            ArrayList arrayList = (ArrayList) obj;
            array = arrayList.toArray(new Bundle[arrayList.size()]);
        }
        return (Bundle[]) array;
    }

    public static boolean q0(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        return str.equals(str2);
    }

    public static boolean s0(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public static long t(long j, long j2) {
        return ((j2 * 60000) + j) / 86400000;
    }

    public static long u(m mVar) {
        long j = 0;
        if (mVar == null) {
            return 0;
        }
        for (String str : mVar.f.keySet()) {
            Object g2 = mVar.g(str);
            if (g2 instanceof Parcelable[]) {
                j += (long) ((Parcelable[]) g2).length;
            }
        }
        return j;
    }

    public static long v(byte[] bArr) {
        Objects.requireNonNull(bArr, "null reference");
        int i = 0;
        c.j(bArr.length > 0);
        long j = 0;
        int length = bArr.length - 1;
        while (length >= 0 && length >= bArr.length - 8) {
            j += (((long) bArr[length]) & 255) << i;
            i += 8;
            length--;
        }
        return j;
    }

    public static MessageDigest y0() {
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest instance = MessageDigest.getInstance("MD5");
                if (instance != null) {
                    return instance;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static Bundle z(List<r9> list) {
        Bundle bundle = new Bundle();
        if (list == null) {
            return bundle;
        }
        for (r9 r9Var : list) {
            String str = r9Var.j;
            if (str != null) {
                bundle.putString(r9Var.g, str);
            } else {
                Long l = r9Var.i;
                if (l != null) {
                    bundle.putLong(r9Var.g, l.longValue());
                } else {
                    Double d2 = r9Var.l;
                    if (d2 != null) {
                        bundle.putDouble(r9Var.g, d2.doubleValue());
                    }
                }
            }
        }
        return bundle;
    }

    public final n A(String str, String str2, Bundle bundle, String str3, long j) {
        Bundle bundle2;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (f0(str2) == 0) {
            if (bundle == null) {
                bundle2 = new Bundle();
            }
            bundle2.putString("_o", str3);
            return new n(str2, new m(x(y(str, str2, bundle2, Collections.singletonList("_o"), false, false))), str3, j);
        }
        j().f.b("Invalid conditional property event name", d().y(str2));
        throw new IllegalArgumentException();
    }

    public final int A0(String str) {
        if ("_ldl".equals(str)) {
            return 2048;
        }
        if ("_id".equals(str)) {
            return 256;
        }
        return (!this.a.g.o(p.l0) || !"_lgclid".equals(str)) ? 36 : 100;
    }

    public final Object B(int i, Object obj, boolean z, boolean z2) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf((long) ((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf((long) ((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf((long) ((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
        } else if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        } else {
            if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
                return D(String.valueOf(obj), i, z);
            }
            if (!h8.b() || !this.a.g.o(p.H0) || !this.a.g.o(p.G0) || !z2 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Parcelable[] parcelableArr = (Parcelable[]) obj;
            for (Parcelable parcelable : parcelableArr) {
                if (parcelable instanceof Bundle) {
                    Bundle x = x((Bundle) parcelable);
                    if (!x.isEmpty()) {
                        arrayList.add(x);
                    }
                }
            }
            return arrayList.toArray(new Bundle[arrayList.size()]);
        }
    }

    public final String B0() {
        byte[] bArr = new byte[16];
        w0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final Object C(String str, Object obj) {
        int i = 256;
        if ("_ev".equals(str)) {
            return B(256, obj, true, true);
        }
        if (!s0(str)) {
            i = 100;
        }
        return B(i, obj, false, true);
    }

    public final void F(Bundle bundle, long j) {
        long j2 = bundle.getLong("_et");
        if (j2 != 0) {
            j().i.b("Params already contained engagement", Long.valueOf(j2));
        }
        bundle.putLong("_et", j + j2);
    }

    public final void G(Bundle bundle, Bundle bundle2) {
        if (bundle2 != null) {
            for (String str : bundle2.keySet()) {
                if (!bundle.containsKey(str)) {
                    e().H(bundle, str, bundle2.get(str));
                }
            }
        }
    }

    public final void H(Bundle bundle, String str, Object obj) {
        if (bundle != null) {
            if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof String) {
                bundle.putString(str, String.valueOf(obj));
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (h8.b() && this.a.g.o(p.H0) && this.a.g.o(p.G0) && (obj instanceof Bundle[])) {
                bundle.putParcelableArray(str, (Bundle[]) obj);
            } else if (str != null) {
                j().k.c("Not putting event parameter. Invalid value type. name, type", d().x(str), obj != null ? obj.getClass().getSimpleName() : null);
            }
        }
    }

    public final void I(hc hcVar, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i);
        try {
            hcVar.f(bundle);
        } catch (RemoteException e2) {
            this.a.j().i.b("Error returning int value to wrapper", e2);
        }
    }

    public final void J(hc hcVar, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j);
        try {
            hcVar.f(bundle);
        } catch (RemoteException e2) {
            this.a.j().i.b("Error returning long value to wrapper", e2);
        }
    }

    public final void K(hc hcVar, Bundle bundle) {
        try {
            hcVar.f(bundle);
        } catch (RemoteException e2) {
            this.a.j().i.b("Error returning bundle value to wrapper", e2);
        }
    }

    public final void L(hc hcVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            hcVar.f(bundle);
        } catch (RemoteException e2) {
            this.a.j().i.b("Error returning string value to wrapper", e2);
        }
    }

    public final void M(hc hcVar, ArrayList<Bundle> arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            hcVar.f(bundle);
        } catch (RemoteException e2) {
            this.a.j().i.b("Error returning bundle list to wrapper", e2);
        }
    }

    public final void N(hc hcVar, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            hcVar.f(bundle);
        } catch (RemoteException e2) {
            this.a.j().i.b("Error returning boolean value to wrapper", e2);
        }
    }

    public final void O(hc hcVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            hcVar.f(bundle);
        } catch (RemoteException e2) {
            this.a.j().i.b("Error returning byte array to wrapper", e2);
        }
    }

    public final void P(a4 a4Var, int i) {
        Iterator it = new TreeSet(a4Var.d.keySet()).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (U(str) && (i2 = i2 + 1) > i) {
                StringBuilder sb = new StringBuilder(48);
                sb.append("Event can't contain more than ");
                sb.append(i);
                sb.append(" params");
                j().h.c(sb.toString(), d().u(a4Var.a), d().s(a4Var.d));
                j0(a4Var.d, 5);
                a4Var.d.remove(str);
            }
        }
    }

    public final void Q(String str, String str2, String str3, Bundle bundle, List<String> list, boolean z) {
        int i;
        int i2;
        String str4;
        int i3;
        String str5;
        if (bundle != null) {
            boolean o = this.a.g.o(p.I0);
            if (o) {
                i = 0;
            } else {
                i = this.a.g.t();
            }
            Iterator it = new TreeSet(bundle.keySet()).iterator();
            int i4 = 0;
            while (it.hasNext()) {
                String str6 = (String) it.next();
                if (list == null || !list.contains(str6)) {
                    i2 = z ? v0(str6) : 0;
                    if (i2 == 0) {
                        i2 = x0(str6);
                    }
                } else {
                    i2 = 0;
                }
                if (i2 != 0) {
                    E(bundle, i2, str6, i2 == 3 ? str6 : null);
                    bundle.remove(str6);
                } else {
                    if (T(bundle.get(str6))) {
                        j().k.d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str6);
                        i3 = 22;
                        str4 = str6;
                    } else {
                        str4 = str6;
                        i3 = s(str, str2, str6, bundle.get(str6), bundle, list, z, false);
                    }
                    if (i3 != 0 && !"_ev".equals(str4)) {
                        E(bundle, i3, str4, bundle.get(str4));
                        bundle.remove(str4);
                    } else if (U(str4) && (!o || !b0(str4, b6.d))) {
                        int i5 = i4 + 1;
                        if (i5 > i) {
                            if (o) {
                                str5 = "Item cannot contain custom parameters";
                            } else {
                                StringBuilder sb = new StringBuilder(63);
                                sb.append("Child bundles can't contain more than ");
                                sb.append(i);
                                sb.append(" custom params");
                                str5 = sb.toString();
                            }
                            j().h.c(str5, d().u(str2), d().s(bundle));
                            j0(bundle, o ? 23 : 5);
                            bundle.remove(str4);
                        }
                        i4 = i5;
                    }
                }
            }
        }
    }

    @SuppressLint({"ApplySharedPref"})
    public final boolean V(String str, double d2) {
        try {
            SharedPreferences.Editor edit = this.a.a.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
            edit.putString("deeplink", str);
            edit.putLong("timestamp", Double.doubleToRawLongBits(d2));
            return edit.commit();
        } catch (Exception e2) {
            j().f.b("Failed to persist Deferred Deep Link. exception", e2);
            return false;
        }
    }

    public final boolean W(String str, int i, String str2) {
        if (str2 == null) {
            j().h.b("Name is required and can't be null. Type", str);
            return false;
        } else if (str2.codePointCount(0, str2.length()) <= i) {
            return true;
        } else {
            j().h.d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i), str2);
            return false;
        }
    }

    public final boolean X(String str, String str2) {
        if (str2 == null) {
            j().h.b("Name is required and can't be null. Type", str);
            return false;
        } else if (str2.length() == 0) {
            j().h.b("Name is required and can't be empty. Type", str);
            return false;
        } else {
            int codePointAt = str2.codePointAt(0);
            if (!Character.isLetter(codePointAt)) {
                j().h.c("Name must start with a letter. Type, name", str, str2);
                return false;
            }
            int length = str2.length();
            int charCount = Character.charCount(codePointAt);
            while (charCount < length) {
                int codePointAt2 = str2.codePointAt(charCount);
                if (codePointAt2 == 95 || Character.isLetterOrDigit(codePointAt2)) {
                    charCount += Character.charCount(codePointAt2);
                } else {
                    j().h.c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                    return false;
                }
            }
            return true;
        }
    }

    public final boolean Y(String str, String str2, int i, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String valueOf = String.valueOf(obj);
            if (valueOf.codePointCount(0, valueOf.length()) > i) {
                j().k.d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(valueOf.length()));
                return false;
            }
        }
        return true;
    }

    public final boolean Z(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str)) {
            Objects.requireNonNull(str, "null reference");
            if (str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                return true;
            }
            if (this.a.v()) {
                j().h.b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", w3.s(str));
            }
            return false;
        } else if (x9.b() && this.a.g.o(p.f17o0) && !TextUtils.isEmpty(str3)) {
            return true;
        } else {
            if (!TextUtils.isEmpty(str2)) {
                Objects.requireNonNull(str2, "null reference");
                if (str2.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                    return true;
                }
                j().h.b("Invalid admob_app_id. Analytics disabled.", w3.s(str2));
                return false;
            }
            if (this.a.v()) {
                j().h.a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
            return false;
        }
    }

    public final boolean c0(String str, String[] strArr, String str2) {
        boolean z;
        if (str2 == null) {
            j().h.b("Name is required and can't be null. Type", str);
            return false;
        }
        String[] strArr2 = g;
        int length = strArr2.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            } else if (str2.startsWith(strArr2[i])) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (z) {
            j().h.c("Name starts with reserved prefix. Type, name", str, str2);
            return false;
        } else if (strArr == null || !b0(str2, strArr)) {
            return true;
        } else {
            j().h.c("Name is reserved. Type, name", str, str2);
            return false;
        }
    }

    public final void e0(int i, String str, String str2, int i2) {
        Bundle bundle = new Bundle();
        j0(bundle, i);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            bundle.putString(str, str2);
        }
        if (i == 6 || i == 7 || i == 2) {
            bundle.putLong("_el", (long) i2);
        }
        a5 a5Var = this.a;
        ga gaVar = a5Var.f;
        a5Var.s().B("auto", "_err", bundle);
    }

    public final int f0(String str) {
        if (!k0("event", str)) {
            return 2;
        }
        if (!c0("event", z5.a, str)) {
            return 13;
        }
        return !W("event", 40, str) ? 2 : 0;
    }

    public final int g0(String str, Object obj) {
        String str2;
        int i;
        if ("_ldl".equals(str)) {
            i = A0(str);
            str2 = "user property referrer";
        } else {
            i = A0(str);
            str2 = "user property";
        }
        return Y(str2, str, i, obj) ? 0 : 7;
    }

    public final boolean k0(String str, String str2) {
        if (str2 == null) {
            j().h.b("Name is required and can't be null. Type", str);
            return false;
        } else if (str2.length() == 0) {
            j().h.b("Name is required and can't be empty. Type", str);
            return false;
        } else {
            int codePointAt = str2.codePointAt(0);
            if (Character.isLetter(codePointAt) || codePointAt == 95) {
                int length = str2.length();
                int charCount = Character.charCount(codePointAt);
                while (charCount < length) {
                    int codePointAt2 = str2.codePointAt(charCount);
                    if (codePointAt2 == 95 || Character.isLetterOrDigit(codePointAt2)) {
                        charCount += Character.charCount(codePointAt2);
                    } else {
                        j().h.c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                        return false;
                    }
                }
                return true;
            }
            j().h.c("Name must start with a letter or _ (underscore). Type, name", str, str2);
            return false;
        }
    }

    public final boolean l0(String str, String str2, int i, Object obj) {
        int i2;
        if (obj instanceof Parcelable[]) {
            i2 = ((Parcelable[]) obj).length;
        } else if (!(obj instanceof ArrayList)) {
            return true;
        } else {
            i2 = ((ArrayList) obj).size();
        }
        if (i2 <= i) {
            return true;
        }
        j().k.d("Parameter array is too long; discarded. Value kind, name, array length", str, str2, Integer.valueOf(i2));
        return false;
    }

    @Override // o0.h.a.b.f.b.y5
    public final void m() {
        b();
        SecureRandom secureRandom = new SecureRandom();
        long nextLong = secureRandom.nextLong();
        if (nextLong == 0) {
            nextLong = secureRandom.nextLong();
            if (nextLong == 0) {
                j().i.a("Utils falling back to Random for random id");
            }
        }
        this.d.set(nextLong);
    }

    public final int n0(String str) {
        if (!k0("user property", str)) {
            return 6;
        }
        if (!c0("user property", a6.a, str)) {
            return 15;
        }
        return !W("user property", 24, str) ? 6 : 0;
    }

    public final Object o0(String str, Object obj) {
        boolean equals = "_ldl".equals(str);
        int A0 = A0(str);
        return equals ? B(A0, obj, true, false) : B(A0, obj, false, false);
    }

    public final boolean p0(Context context, String str) {
        y3 y3Var;
        Object e2;
        String str2;
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfo = b.a(context).a.getPackageManager().getPackageInfo(str, 64);
            if (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (CertificateException e3) {
            e2 = e3;
            y3Var = j().f;
            str2 = "Error obtaining certificate";
            y3Var.b(str2, e2);
            return true;
        } catch (PackageManager.NameNotFoundException e4) {
            e2 = e4;
            y3Var = j().f;
            str2 = "Package name not found";
            y3Var.b(str2, e2);
            return true;
        }
    }

    @Override // o0.h.a.b.f.b.y5
    public final boolean q() {
        return true;
    }

    public final boolean r0(String str) {
        b();
        if (b.a(this.a.a).a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        j().m.b("Permission not granted", str);
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x00ca A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00cb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int s(java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.Object r21, android.os.Bundle r22, java.util.List<java.lang.String> r23, boolean r24, boolean r25) {
        /*
        // Method dump skipped, instructions count: 382
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.s9.s(java.lang.String, java.lang.String, java.lang.String, java.lang.Object, android.os.Bundle, java.util.List, boolean, boolean):int");
    }

    public final boolean t0(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String g2 = this.a.g.g("debug.firebase.analytics.app", BuildConfig.FLAVOR);
        ga gaVar = this.a.f;
        return g2.equals(str);
    }

    public final long u0() {
        int i = (this.d.get() > 0 ? 1 : (this.d.get() == 0 ? 0 : -1));
        synchronized (this.d) {
            if (i == 0) {
                long nanoTime = System.nanoTime();
                Objects.requireNonNull((o0.h.a.b.b.p.c) this.a.n);
                long nextLong = new Random(nanoTime ^ System.currentTimeMillis()).nextLong();
                int i2 = this.e + 1;
                this.e = i2;
                return nextLong + ((long) i2);
            }
            this.d.compareAndSet(-1, 1);
            return this.d.getAndIncrement();
        }
    }

    public final int v0(String str) {
        if (!X("event param", str)) {
            return 3;
        }
        if (!c0("event param", null, str)) {
            return 14;
        }
        return !W("event param", 40, str) ? 3 : 0;
    }

    public final Bundle w(Uri uri) {
        String str;
        String str2;
        String str3;
        String str4;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                str4 = uri.getQueryParameter("utm_campaign");
                str3 = uri.getQueryParameter("utm_source");
                str2 = uri.getQueryParameter("utm_medium");
                str = uri.getQueryParameter("gclid");
            } else {
                str4 = null;
                str3 = null;
                str2 = null;
                str = null;
            }
            if (TextUtils.isEmpty(str4) && TextUtils.isEmpty(str3) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str)) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("campaign", str4);
            }
            if (!TextUtils.isEmpty(str3)) {
                bundle.putString("source", str3);
            }
            if (!TextUtils.isEmpty(str2)) {
                bundle.putString("medium", str2);
            }
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("gclid", str);
            }
            String queryParameter = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter)) {
                bundle.putString("term", queryParameter);
            }
            String queryParameter2 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString("content", queryParameter2);
            }
            String queryParameter3 = uri.getQueryParameter("aclid");
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString("aclid", queryParameter3);
            }
            String queryParameter4 = uri.getQueryParameter("cp1");
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString("cp1", queryParameter4);
            }
            String queryParameter5 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("anid", queryParameter5);
            }
            return bundle;
        } catch (UnsupportedOperationException e2) {
            j().i.b("Install referrer url isn't a hierarchical URI", e2);
            return null;
        }
    }

    public final SecureRandom w0() {
        b();
        if (this.c == null) {
            this.c = new SecureRandom();
        }
        return this.c;
    }

    public final Bundle x(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object C = C(str, bundle.get(str));
                if (C == null) {
                    j().k.b("Param value can't be null", d().x(str));
                } else {
                    H(bundle2, str, C);
                }
            }
        }
        return bundle2;
    }

    public final int x0(String str) {
        if (!k0("event param", str)) {
            return 3;
        }
        if (!c0("event param", null, str)) {
            return 14;
        }
        return !W("event param", 40, str) ? 3 : 0;
    }

    public final Bundle y(String str, String str2, Bundle bundle, List<String> list, boolean z, boolean z2) {
        int i;
        Bundle bundle2;
        int i2;
        s9 s9Var = this;
        List<String> list2 = list;
        boolean z3 = h8.b() && s9Var.a.g.o(p.I0);
        boolean b0 = z3 ? b0(str2, z5.c) : z2;
        if (bundle == null) {
            return null;
        }
        Bundle bundle3 = new Bundle(bundle);
        int t = s9Var.a.g.t();
        int i3 = 0;
        for (String str3 : s9Var.a.g.s(str, p.b0) ? new TreeSet<>(bundle.keySet()) : bundle.keySet()) {
            if (list2 == null || !list2.contains(str3)) {
                i = z ? s9Var.v0(str3) : 0;
                if (i == 0) {
                    i = s9Var.x0(str3);
                }
            } else {
                i = 0;
            }
            if (i != 0) {
                E(bundle3, i, str3, i == 3 ? str3 : null);
                bundle3.remove(str3);
                i2 = t;
                bundle2 = bundle3;
            } else {
                i2 = t;
                bundle2 = bundle3;
                int s = s(str, str2, str3, bundle.get(str3), bundle3, list, z, b0);
                if (z3 && s == 17) {
                    E(bundle2, s, str3, Boolean.FALSE);
                } else if (s != 0 && !"_ev".equals(str3)) {
                    E(bundle2, s, s == 21 ? str2 : str3, bundle.get(str3));
                    bundle2.remove(str3);
                }
                if (U(str3)) {
                    int i4 = i3 + 1;
                    if (i4 > i2) {
                        StringBuilder sb = new StringBuilder(48);
                        sb.append("Event can't contain more than ");
                        sb.append(i2);
                        sb.append(" params");
                        j().h.c(sb.toString(), d().u(str2), d().s(bundle));
                        j0(bundle2, 5);
                        bundle2.remove(str3);
                        i3 = i4;
                        t = i2;
                        bundle3 = bundle2;
                        s9Var = this;
                        list2 = list;
                    } else {
                        i3 = i4;
                    }
                }
            }
            t = i2;
            bundle3 = bundle2;
            s9Var = this;
            list2 = list;
        }
        return bundle3;
    }

    public final int z0() {
        if (this.f == null) {
            f fVar = f.b;
            Context context = this.a.a;
            Objects.requireNonNull(fVar);
            boolean z = i.a;
            int i = 0;
            try {
                i = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            }
            this.f = Integer.valueOf(i / 1000);
        }
        return this.f.intValue();
    }
}

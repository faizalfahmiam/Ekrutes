package m0.h.b.h.e.k;

import android.content.Context;
import android.content.SharedPreferences;
import com.karumi.dexter.BuildConfig;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
import m0.h.b.h.e.b;
import m0.h.b.m.b.a;

public class r0 implements s0 {
    public static final Pattern f = Pattern.compile("[^\\p{Alnum}]");
    public static final String g = Pattern.quote("/");
    public final t0 a;
    public final Context b;
    public final String c;
    public final a d;
    public String e;

    public r0(Context context, String str, a aVar) {
        if (str != null) {
            this.b = context;
            this.c = str;
            this.d = aVar;
            this.a = new t0();
            return;
        }
        throw new IllegalArgumentException("appIdentifier must not be null");
    }

    public final synchronized String a(String str, SharedPreferences sharedPreferences) {
        String lowerCase;
        String uuid = UUID.randomUUID().toString();
        lowerCase = uuid == null ? null : f.matcher(uuid).replaceAll(BuildConfig.FLAVOR).toLowerCase(Locale.US);
        b bVar = b.a;
        bVar.b("Created new Crashlytics IID: " + lowerCase);
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    public synchronized String b() {
        String a2;
        b bVar = b.a;
        synchronized (this) {
            String str = this.e;
            if (str != null) {
                return str;
            }
            SharedPreferences n = g.n(this.b);
            String d2 = this.d.d();
            String string = n.getString("firebase.installation.id", null);
            if (string == null) {
                SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.crashlytics.prefs", 0);
                String string2 = sharedPreferences.getString("crashlytics.installation.id", null);
                bVar.b("No cached FID; legacy id is " + string2);
                if (string2 == null) {
                    this.e = a(d2, n);
                } else {
                    this.e = string2;
                    d(string2, d2, n, sharedPreferences);
                }
                return this.e;
            }
            if (string.equals(d2)) {
                this.e = n.getString("crashlytics.installation.id", null);
                bVar.b("Found matching FID, using Crashlytics IID: " + this.e);
                if (this.e == null) {
                    a2 = a(d2, n);
                }
                return this.e;
            }
            a2 = a(d2, n);
            this.e = a2;
            return this.e;
        }
    }

    public String c() {
        String str;
        t0 t0Var = this.a;
        Context context = this.b;
        synchronized (t0Var) {
            if (t0Var.a == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = BuildConfig.FLAVOR;
                }
                t0Var.a = installerPackageName;
            }
            str = BuildConfig.FLAVOR.equals(t0Var.a) ? null : t0Var.a;
        }
        return str;
    }

    public final synchronized void d(String str, String str2, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) {
        b bVar = b.a;
        bVar.b("Migrating legacy Crashlytics IID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", str).putString("firebase.installation.id", str2).apply();
        sharedPreferences2.edit().remove("crashlytics.installation.id").remove("crashlytics.advertising.id").apply();
    }

    public final String e(String str) {
        return str.replaceAll(g, BuildConfig.FLAVOR);
    }
}

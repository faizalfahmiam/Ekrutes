package o0.h.b.h.e.k;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Debug;
import android.os.StatFs;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.karumi.dexter.BuildConfig;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Pattern;
import o0.h.b.h.e.p.c;

public class g {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static long b = -1;
    public static final Comparator<File> c = new a();

    public class a implements Comparator<File> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public int compare(File file, File file2) {
            return (int) (file.lastModified() - file2.lastModified());
        }
    }

    public enum b {
        X86_32,
        X86_64,
        ARM_UNKNOWN,
        PPC,
        PPC64,
        ARMV6,
        ARMV7,
        UNKNOWN,
        ARMV7S,
        ARM64;
        
        public static final Map<String, b> p;

        /* access modifiers changed from: public */
        static {
            b bVar;
            b bVar2;
            b bVar3;
            b bVar4;
            HashMap hashMap = new HashMap(4);
            p = hashMap;
            hashMap.put("armeabi-v7a", bVar3);
            hashMap.put("armeabi", bVar2);
            hashMap.put("arm64-v8a", bVar4);
            hashMap.put("x86", bVar);
        }
    }

    public static long a(String str) {
        StatFs statFs = new StatFs(str);
        long blockSize = (long) statFs.getBlockSize();
        return (((long) statFs.getBlockCount()) * blockSize) - (blockSize * ((long) statFs.getAvailableBlocks()));
    }

    @SuppressLint({"MissingPermission"})
    public static boolean b(Context context) {
        if (!(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0)) {
            return true;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnectedOrConnecting()) {
            return false;
        }
        return true;
    }

    public static void c(Closeable closeable, String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                if (o0.h.b.h.e.b.a.a(6)) {
                    Log.e("FirebaseCrashlytics", str, e);
                }
            }
        }
    }

    public static long d(String str, String str2, int i) {
        return Long.parseLong(str.split(str2)[0].trim()) * ((long) i);
    }

    public static String e(String... strArr) {
        if (strArr.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                if (str != null) {
                    arrayList.add(str.replace("-", BuildConfig.FLAVOR).toLowerCase(Locale.US));
                }
            }
            Collections.sort(arrayList);
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
            }
            String sb2 = sb.toString();
            if (sb2.length() > 0) {
                return t(sb2);
            }
        }
        return null;
    }

    public static String f(File file, String str) {
        Throwable th;
        BufferedReader bufferedReader;
        Exception e;
        String str2 = null;
        str2 = null;
        BufferedReader bufferedReader2 = null;
        str2 = null;
        if (file.exists()) {
            try {
                bufferedReader = new BufferedReader(new FileReader(file), 1024);
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        String[] split = Pattern.compile("\\s*:\\s*").split(readLine, 2);
                        if (split.length > 1 && split[0].equals(str)) {
                            str2 = split[1];
                            break;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        try {
                            o0.h.b.h.e.b.a.e("Error parsing " + file, e);
                            c(bufferedReader, "Failed to close system file reader.");
                            return str2;
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader2 = bufferedReader;
                            c(bufferedReader2, "Failed to close system file reader.");
                            throw th;
                        }
                    }
                }
            } catch (Exception e3) {
                e = e3;
                bufferedReader = null;
                o0.h.b.h.e.b.a.e("Error parsing " + file, e);
                c(bufferedReader, "Failed to close system file reader.");
                return str2;
            } catch (Throwable th3) {
                th = th3;
                c(bufferedReader2, "Failed to close system file reader.");
                throw th;
            }
            c(bufferedReader, "Failed to close system file reader.");
        }
        return str2;
    }

    public static void g(Flushable flushable, String str) {
        if (flushable != null) {
            try {
                ((c) flushable).flush();
            } catch (IOException e) {
                if (o0.h.b.h.e.b.a.a(6)) {
                    Log.e("FirebaseCrashlytics", str, e);
                }
            }
        }
    }

    public static ActivityManager.RunningAppProcessInfo h(String str, Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.processName.equals(str)) {
                    return runningAppProcessInfo;
                }
            }
        }
        return null;
    }

    public static boolean i(Context context, String str, boolean z) {
        Resources resources;
        if (!(context == null || (resources = context.getResources()) == null)) {
            int m = m(context, str, "bool");
            if (m > 0) {
                return resources.getBoolean(m);
            }
            int m2 = m(context, str, "string");
            if (m2 > 0) {
                return Boolean.parseBoolean(context.getString(m2));
            }
        }
        return z;
    }

    public static int j(Context context) {
        boolean z = true;
        int i = q(context) ? 1 : 0;
        if (s(context)) {
            i |= 2;
        }
        if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger()) {
            z = false;
        }
        return z ? i | 4 : i;
    }

    public static String k(Context context) {
        int m = m(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (m == 0) {
            m = m(context, "com.crashlytics.android.build_id", "string");
        }
        if (m != 0) {
            return context.getResources().getString(m);
        }
        return null;
    }

    public static boolean l(Context context) {
        return !q(context) && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null;
    }

    public static int m(Context context, String str, String str2) {
        String str3;
        Resources resources = context.getResources();
        int i = context.getApplicationContext().getApplicationInfo().icon;
        if (i > 0) {
            try {
                str3 = context.getResources().getResourcePackageName(i);
            } catch (Resources.NotFoundException unused) {
            }
            return resources.getIdentifier(str, str2, str3);
        }
        str3 = context.getPackageName();
        return resources.getIdentifier(str, str2, str3);
    }

    public static SharedPreferences n(Context context) {
        return context.getSharedPreferences("com.google.firebase.crashlytics", 0);
    }

    public static synchronized long o() {
        long j;
        o0.h.b.h.e.b bVar = o0.h.b.h.e.b.a;
        synchronized (g.class) {
            if (b == -1) {
                long j2 = 0;
                String f = f(new File("/proc/meminfo"), "MemTotal");
                if (!TextUtils.isEmpty(f)) {
                    String upperCase = f.toUpperCase(Locale.US);
                    try {
                        if (upperCase.endsWith("KB")) {
                            j2 = d(upperCase, "KB", 1024);
                        } else if (upperCase.endsWith("MB")) {
                            j2 = d(upperCase, "MB", 1048576);
                        } else if (upperCase.endsWith("GB")) {
                            j2 = d(upperCase, "GB", 1073741824);
                        } else {
                            bVar.b("Unexpected meminfo format while computing RAM: " + upperCase);
                        }
                    } catch (NumberFormatException e) {
                        bVar.e("Unexpected meminfo format while computing RAM: " + upperCase, e);
                    }
                }
                b = j2;
            }
            j = b;
        }
        return j;
    }

    public static String p(byte[] bArr) {
        char[] cArr = new char[(bArr.length * 2)];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    public static boolean q(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        String str = Build.PRODUCT;
        return "sdk".equals(str) || "google_sdk".equals(str) || string == null;
    }

    public static boolean r(String str) {
        return str == null || str.length() == 0;
    }

    public static boolean s(Context context) {
        boolean q = q(context);
        String str = Build.TAGS;
        if ((!q && str != null && str.contains("test-keys")) || new File("/system/app/Superuser.apk").exists()) {
            return true;
        }
        return !q && new File("/system/xbin/su").exists();
    }

    public static String t(String str) {
        byte[] bytes = str.getBytes();
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA-1");
            instance.update(bytes);
            return p(instance.digest());
        } catch (NoSuchAlgorithmException e) {
            o0.h.b.h.e.b bVar = o0.h.b.h.e.b.a;
            bVar.e("Could not create hashing algorithm: " + "SHA-1" + ", returning empty string.", e);
            return BuildConfig.FLAVOR;
        }
    }

    public static String u(InputStream inputStream) {
        Scanner useDelimiter = new Scanner(inputStream).useDelimiter("\\A");
        return useDelimiter.hasNext() ? useDelimiter.next() : BuildConfig.FLAVOR;
    }
}

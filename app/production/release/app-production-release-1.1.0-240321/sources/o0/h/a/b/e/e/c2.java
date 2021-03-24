package o0.h.a.b.e.e;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public final /* synthetic */ class c2 implements l2 {
    public static final l2 f = new c2();

    @Override // o0.h.a.b.e.e.l2
    public final Object a() {
        k2 k2Var;
        Context context = z1.g;
        k2 k2Var2 = j2.f;
        String str = Build.TYPE;
        String str2 = Build.TAGS;
        if (!((str.equals("eng") || str.equals("userdebug")) && (str2.contains("dev-keys") || str2.contains("test-keys")))) {
            return k2Var2;
        }
        if (o1.a() && !context.isDeviceProtectedStorage()) {
            context = context.createDeviceProtectedStorageContext();
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            StrictMode.allowThreadDiskWrites();
            try {
                File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
                k2Var = file.exists() ? new m2(file) : k2Var2;
            } catch (RuntimeException e) {
                Log.e("HermeticFileOverrides", "no data dir", e);
                StrictMode.setThreadPolicy(allowThreadDiskReads);
                k2Var = k2Var2;
            }
            if (!k2Var.b()) {
                return k2Var2;
            }
            File file2 = (File) k2Var.c();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                try {
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            String[] split = readLine.split(" ", 3);
                            if (split.length != 3) {
                                Log.e("HermeticFileOverrides", readLine.length() != 0 ? "Invalid: ".concat(readLine) : new String("Invalid: "));
                            } else {
                                String str3 = split[0];
                                String decode = Uri.decode(split[1]);
                                String decode2 = Uri.decode(split[2]);
                                if (!hashMap.containsKey(str3)) {
                                    hashMap.put(str3, new HashMap());
                                }
                                ((Map) hashMap.get(str3)).put(decode, decode2);
                            }
                        } else {
                            String valueOf = String.valueOf(file2);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 7);
                            sb.append("Parsed ");
                            sb.append(valueOf);
                            Log.i("HermeticFileOverrides", sb.toString());
                            w1 w1Var = new w1(hashMap);
                            bufferedReader.close();
                            return new m2(w1Var);
                        }
                    }
                } catch (Throwable th) {
                    r2.a.a(th, th);
                }
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
        throw th;
    }
}

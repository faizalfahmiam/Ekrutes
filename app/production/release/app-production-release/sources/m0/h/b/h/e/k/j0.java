package m0.h.b.h.e.k;

import android.content.Context;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import m0.b.a.a.a;
import m0.h.b.h.e.m.n;
import m0.h.b.h.e.m.p;
import m0.h.b.h.e.m.q;
import m0.h.b.h.e.m.v;
import m0.h.b.h.e.m.w;
import m0.h.b.h.e.t.d;
import m0.h.b.h.e.t.e;

public class j0 {
    public static final String e = String.format(Locale.US, "Crashlytics Android SDK/%s", "17.1.0");
    public static final Map<String, Integer> f;
    public final Context a;
    public final r0 b;
    public final b c;
    public final d d;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        hashMap.put("armeabi", 5);
        hashMap.put("armeabi-v7a", 6);
        hashMap.put("arm64-v8a", 9);
        hashMap.put("x86", 0);
        hashMap.put("x86_64", 1);
    }

    public j0(Context context, r0 r0Var, b bVar, d dVar) {
        this.a = context;
        this.b = r0Var;
        this.c = bVar;
        this.d = dVar;
    }

    public final v.d.AbstractC0079d.a.b.AbstractC0082b a(e eVar, int i, int i2, int i3) {
        String str = eVar.b;
        String str2 = eVar.a;
        StackTraceElement[] stackTraceElementArr = eVar.c;
        int i4 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        e eVar2 = eVar.d;
        if (i3 >= i2) {
            e eVar3 = eVar2;
            while (eVar3 != null) {
                eVar3 = eVar3.d;
                i4++;
            }
        }
        v.d.AbstractC0079d.a.b.AbstractC0082b bVar = null;
        Objects.requireNonNull(str, "Null type");
        w wVar = new w(b(stackTraceElementArr, i));
        Integer valueOf = Integer.valueOf(i4);
        if (eVar2 != null && i4 == 0) {
            bVar = a(eVar2, i, i2, i3 + 1);
        }
        String str3 = valueOf == null ? " overflowCount" : BuildConfig.FLAVOR;
        if (str3.isEmpty()) {
            return new n(str, str2, wVar, bVar, valueOf.intValue(), null);
        }
        throw new IllegalStateException(a.h("Missing required properties:", str3));
    }

    public final w<v.d.AbstractC0079d.a.b.AbstractC0083d.AbstractC0084a> b(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            q.b bVar = new q.b();
            bVar.e = Integer.valueOf(i);
            long j = 0;
            long max = stackTraceElement.isNativeMethod() ? Math.max((long) stackTraceElement.getLineNumber(), 0L) : 0;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j = (long) stackTraceElement.getLineNumber();
            }
            bVar.a = Long.valueOf(max);
            Objects.requireNonNull(str, "Null symbol");
            bVar.b = str;
            bVar.c = fileName;
            bVar.d = Long.valueOf(j);
            arrayList.add(bVar.a());
        }
        return new w<>(arrayList);
    }

    public final v.d.AbstractC0079d.a.b.AbstractC0083d c(Thread thread, StackTraceElement[] stackTraceElementArr, int i) {
        String name = thread.getName();
        Objects.requireNonNull(name, "Null name");
        Integer valueOf = Integer.valueOf(i);
        w wVar = new w(b(stackTraceElementArr, i));
        String str = valueOf == null ? " importance" : BuildConfig.FLAVOR;
        if (str.isEmpty()) {
            return new p(name, valueOf.intValue(), wVar, null);
        }
        throw new IllegalStateException(a.h("Missing required properties:", str));
    }
}

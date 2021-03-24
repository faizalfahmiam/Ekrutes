package m0.h.b.h.e.p;

import android.app.ActivityManager;
import com.karumi.dexter.BuildConfig;
import java.util.List;
import java.util.Map;
import m0.h.b.h.e.t.e;

public class d {
    public static final a a = a.a("0");
    public static final a b = a.a("Unity");

    public static int a(a aVar, a aVar2) {
        int b2 = c.b(3, aVar) + c.j(2, 0) + c.j(1, 0) + 0;
        return aVar2 != null ? b2 + c.b(4, aVar2) : b2;
    }

    public static int b(String str, String str2) {
        int b2 = c.b(1, a.a(str));
        if (str2 == null) {
            str2 = BuildConfig.FLAVOR;
        }
        return c.b(2, a.a(str2)) + b2;
    }

    public static int c(e eVar, int i, int i2) {
        int i3 = 0;
        int b2 = c.b(1, a.a(eVar.b)) + 0;
        String str = eVar.a;
        if (str != null) {
            b2 += c.b(3, a.a(str));
        }
        for (StackTraceElement stackTraceElement : eVar.c) {
            int h = h(stackTraceElement, true);
            b2 += c.g(h) + c.h(4) + h;
        }
        e eVar2 = eVar.d;
        if (eVar2 == null) {
            return b2;
        }
        if (i < i2) {
            int c = c(eVar2, i + 1, i2);
            return b2 + c.g(c) + c.h(6) + c;
        }
        while (eVar2 != null) {
            eVar2 = eVar2.d;
            i3++;
        }
        return b2 + c.i(7, i3);
    }

    public static int d() {
        a aVar = a;
        return c.j(3, 0) + c.b(2, aVar) + c.b(1, aVar) + 0;
    }

    public static int e(e eVar, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, a aVar, a aVar2) {
        int h = c.h(1);
        int i2 = i(thread, stackTraceElementArr, 4, true);
        int g = c.g(i2) + h + i2 + 0;
        int length = threadArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = i(threadArr[i3], list.get(i3), 0, false);
            g += c.g(i4) + h + i4;
        }
        int c = c(eVar, 1, i);
        int g2 = c.g(c) + c.h(2) + c + g;
        int d = d();
        int h2 = c.h(3);
        int a2 = a(aVar, aVar2);
        return c.g(a2) + c.h(3) + a2 + c.g(d) + h2 + d + g2;
    }

    public static int f(e eVar, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, a aVar, a aVar2, Map<String, String> map, ActivityManager.RunningAppProcessInfo runningAppProcessInfo, int i2) {
        int e = e(eVar, thread, stackTraceElementArr, threadArr, list, i, aVar, aVar2);
        boolean z = true;
        int g = c.g(e) + c.h(1) + e + 0;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                int b2 = b(entry.getKey(), entry.getValue());
                g += c.g(b2) + c.h(2) + b2;
            }
        }
        if (runningAppProcessInfo != null) {
            if (runningAppProcessInfo.importance == 100) {
                z = false;
            }
            g += c.a(3, z);
        }
        return c.i(4, i2) + g;
    }

    public static int g(Float f, int i, boolean z, int i2, long j, long j2) {
        int i3 = 0;
        if (f != null) {
            f.floatValue();
            i3 = 0 + c.h(1) + 4;
        }
        int h = c.h(2);
        int i4 = i << 1;
        int a2 = c.a(3, z);
        return c.j(6, j2) + c.j(5, j) + c.i(4, i2) + a2 + i3 + c.g((i >> 31) ^ i4) + h;
    }

    public static int h(StackTraceElement stackTraceElement, boolean z) {
        int i = 0;
        long max = stackTraceElement.isNativeMethod() ? (long) Math.max(stackTraceElement.getLineNumber(), 0) : 0;
        int b2 = c.b(2, a.a(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName())) + c.j(1, max) + 0;
        if (stackTraceElement.getFileName() != null) {
            b2 += c.b(3, a.a(stackTraceElement.getFileName()));
        }
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            b2 += c.j(4, (long) stackTraceElement.getLineNumber());
        }
        if (z) {
            i = 2;
        }
        return c.i(5, i) + b2;
    }

    public static int i(Thread thread, StackTraceElement[] stackTraceElementArr, int i, boolean z) {
        int i2 = c.i(2, i) + c.b(1, a.a(thread.getName()));
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            int h = h(stackTraceElement, z);
            i2 += c.g(h) + c.h(3) + h;
        }
        return i2;
    }

    public static a j(String str) {
        if (str == null) {
            return null;
        }
        return a.a(str);
    }

    public static void k(c cVar, int i, StackTraceElement stackTraceElement, boolean z) {
        cVar.v((i << 3) | 2);
        cVar.v(h(stackTraceElement, z));
        int i2 = 0;
        cVar.A(1, stackTraceElement.isNativeMethod() ? (long) Math.max(stackTraceElement.getLineNumber(), 0) : 0);
        cVar.r(2, a.a(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName()));
        if (stackTraceElement.getFileName() != null) {
            cVar.r(3, a.a(stackTraceElement.getFileName()));
        }
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            cVar.A(4, (long) stackTraceElement.getLineNumber());
        }
        if (z) {
            i2 = 4;
        }
        cVar.z(5, i2);
    }

    public static void l(c cVar, e eVar, int i, int i2, int i3) {
        cVar.v((i3 << 3) | 2);
        cVar.v(c(eVar, 1, i2));
        cVar.r(1, a.a(eVar.b));
        String str = eVar.a;
        if (str != null) {
            cVar.r(3, a.a(str));
        }
        int i4 = 0;
        for (StackTraceElement stackTraceElement : eVar.c) {
            k(cVar, 4, stackTraceElement, true);
        }
        e eVar2 = eVar.d;
        if (eVar2 == null) {
            return;
        }
        if (i < i2) {
            l(cVar, eVar2, i + 1, i2, 6);
            return;
        }
        while (eVar2 != null) {
            eVar2 = eVar2.d;
            i4++;
        }
        cVar.z(7, i4);
    }

    public static void m(c cVar, Thread thread, StackTraceElement[] stackTraceElementArr, int i, boolean z) {
        cVar.x(1, 2);
        cVar.v(i(thread, stackTraceElementArr, i, z));
        cVar.r(1, a.a(thread.getName()));
        cVar.z(2, i);
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            k(cVar, 3, stackTraceElement, z);
        }
    }
}

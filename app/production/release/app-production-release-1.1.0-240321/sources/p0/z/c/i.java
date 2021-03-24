package p0.z.c;

import java.util.Arrays;
import o0.b.a.a.a;
import p0.e;
import p0.s;

public class i {
    public static boolean a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static void b(Object obj, String str) {
        if (obj == null) {
            IllegalStateException illegalStateException = new IllegalStateException(a.h(str, " must not be null"));
            d(illegalStateException, i.class.getName());
            throw illegalStateException;
        }
    }

    public static int c(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public static <T extends Throwable> T d(T t, String str) {
        StackTraceElement[] stackTrace = t.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        t.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
        return t;
    }

    public static void e() {
        e eVar = new e();
        d(eVar, i.class.getName());
        throw eVar;
    }

    public static void f(String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Parameter specified as non-null is null: method " + className + "." + methodName + ", parameter " + str);
        d(illegalArgumentException, i.class.getName());
        throw illegalArgumentException;
    }

    public static void g(String str) {
        s sVar = new s(a.i("lateinit property ", str, " has not been initialized"));
        d(sVar, i.class.getName());
        throw sVar;
    }
}

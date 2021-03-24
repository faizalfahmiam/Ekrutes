package kotlinx.coroutines.android;

import android.os.Build;
import androidx.annotation.Keep;
import java.lang.Thread;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p0.a.j;
import p0.g;
import p0.x.a;
import p0.x.e;
import p0.z.c.i;
import p0.z.c.p;
import p0.z.c.u;

@Keep
public final class AndroidExceptionPreHandler extends a implements CoroutineExceptionHandler, p0.z.b.a<Method> {
    public static final /* synthetic */ j[] $$delegatedProperties = {u.c(new p(u.a(AndroidExceptionPreHandler.class), "preHandler", "getPreHandler()Ljava/lang/reflect/Method;"))};
    private final g preHandler$delegate = o0.k.a.a.Y1(this);

    public AndroidExceptionPreHandler() {
        super(CoroutineExceptionHandler.a.a);
    }

    private final Method getPreHandler() {
        g gVar = this.preHandler$delegate;
        j jVar = $$delegatedProperties[0];
        return (Method) gVar.getValue();
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(e eVar, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = null;
        if (eVar == null) {
            i.f("context");
            throw null;
        } else if (th != null) {
            Thread currentThread = Thread.currentThread();
            if (Build.VERSION.SDK_INT >= 28) {
                i.b(currentThread, "thread");
                uncaughtExceptionHandler = currentThread.getUncaughtExceptionHandler();
            } else {
                Method preHandler = getPreHandler();
                Object invoke = preHandler != null ? preHandler.invoke(null, new Object[0]) : null;
                if (invoke instanceof Thread.UncaughtExceptionHandler) {
                    uncaughtExceptionHandler2 = invoke;
                }
                uncaughtExceptionHandler = uncaughtExceptionHandler2;
                if (uncaughtExceptionHandler == null) {
                    return;
                }
            }
            uncaughtExceptionHandler.uncaughtException(currentThread, th);
        } else {
            i.f("exception");
            throw null;
        }
    }

    @Override // p0.z.b.a
    public Method invoke() {
        boolean z = false;
        try {
            Method declaredMethod = Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler", new Class[0]);
            i.b(declaredMethod, "it");
            if (Modifier.isPublic(declaredMethod.getModifiers()) && Modifier.isStatic(declaredMethod.getModifiers())) {
                z = true;
            }
            if (z) {
                return declaredMethod;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}

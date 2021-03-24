package b1;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import b1.c;
import b1.j;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

public class x {
    public static final x a;

    public static class a extends x {

        /* renamed from: b1.x$a$a  reason: collision with other inner class name */
        public static class ExecutorC0008a implements Executor {
            public final Handler a = new Handler(Looper.getMainLooper());

            public void execute(Runnable runnable) {
                this.a.post(runnable);
            }
        }

        @Override // b1.x
        public List<? extends c.a> a(@Nullable Executor executor) {
            if (executor != null) {
                k kVar = new k(executor);
                if (Build.VERSION.SDK_INT < 24) {
                    return Collections.singletonList(kVar);
                }
                return Arrays.asList(g.a, kVar);
            }
            throw new AssertionError();
        }

        @Override // b1.x
        public Executor b() {
            return new ExecutorC0008a();
        }

        @Override // b1.x
        public List<? extends j.a> c() {
            return Build.VERSION.SDK_INT >= 24 ? Collections.singletonList(t.a) : Collections.emptyList();
        }

        @Override // b1.x
        public int d() {
            return Build.VERSION.SDK_INT >= 24 ? 1 : 0;
        }

        @Override // b1.x
        @IgnoreJRERequirement
        public boolean f(Method method) {
            if (Build.VERSION.SDK_INT < 24) {
                return false;
            }
            return method.isDefault();
        }
    }

    @IgnoreJRERequirement
    public static class b extends x {
        @Override // b1.x
        public List<? extends c.a> a(@Nullable Executor executor) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(g.a);
            arrayList.add(new k(executor));
            return Collections.unmodifiableList(arrayList);
        }

        @Override // b1.x
        public List<? extends j.a> c() {
            return Collections.singletonList(t.a);
        }

        @Override // b1.x
        public int d() {
            return 1;
        }

        @Override // b1.x
        public Object e(Method method, Class<?> cls, Object obj, @Nullable Object... objArr) {
            Constructor declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            return ((MethodHandles.Lookup) declaredConstructor.newInstance(cls, -1)).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
        }

        @Override // b1.x
        public boolean f(Method method) {
            return method.isDefault();
        }
    }

    static {
        x xVar;
        try {
            Class.forName("android.os.Build");
            xVar = new a();
        } catch (ClassNotFoundException unused) {
            try {
                Class.forName("java.util.Optional");
                xVar = new b();
            } catch (ClassNotFoundException unused2) {
                xVar = new x();
            }
        }
        a = xVar;
    }

    public List<? extends c.a> a(@Nullable Executor executor) {
        return Collections.singletonList(new k(executor));
    }

    @Nullable
    public Executor b() {
        return null;
    }

    public List<? extends j.a> c() {
        return Collections.emptyList();
    }

    public int d() {
        return 0;
    }

    @Nullable
    public Object e(Method method, Class<?> cls, Object obj, @Nullable Object... objArr) {
        throw new UnsupportedOperationException();
    }

    public boolean f(Method method) {
        return false;
    }
}

package s0.b.c;

import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import s0.b.h.d;
import s0.b.h.f;
import s0.b.h.g;
import s0.e.h;

public class q {
    public static final Class<?>[] b = {Context.class, AttributeSet.class};
    public static final int[] c = {16843375};
    public static final String[] d = {"android.widget.", "android.view.", "android.webkit."};
    public static final h<String, Constructor<? extends View>> e = new h<>();
    public final Object[] a = new Object[2];

    public static class a implements View.OnClickListener {
        public final View f;
        public final String g;
        public Method h;
        public Context i;

        public a(View view, String str) {
            this.f = view;
            this.g = str;
        }

        public void onClick(View view) {
            String str;
            Method method;
            if (this.h == null) {
                Context context = this.f.getContext();
                while (context != null) {
                    try {
                        if (!context.isRestricted() && (method = context.getClass().getMethod(this.g, View.class)) != null) {
                            this.h = method;
                            this.i = context;
                        }
                    } catch (NoSuchMethodException unused) {
                    }
                    context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
                }
                int id = this.f.getId();
                if (id == -1) {
                    str = BuildConfig.FLAVOR;
                } else {
                    StringBuilder s = m0.b.a.a.a.s(" with id '");
                    s.append(this.f.getContext().getResources().getResourceEntryName(id));
                    s.append("'");
                    str = s.toString();
                }
                StringBuilder s2 = m0.b.a.a.a.s("Could not find method ");
                s2.append(this.g);
                s2.append("(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                s2.append(this.f.getClass());
                s2.append(str);
                throw new IllegalStateException(s2.toString());
            }
            try {
                this.h.invoke(this.i, view);
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
            } catch (InvocationTargetException e2) {
                throw new IllegalStateException("Could not execute method for android:onClick", e2);
            }
        }
    }

    public d a(Context context, AttributeSet attributeSet) {
        return new d(context, attributeSet);
    }

    public f b(Context context, AttributeSet attributeSet) {
        return new f(context, attributeSet);
    }

    public g c(Context context, AttributeSet attributeSet) {
        return new g(context, attributeSet);
    }

    public s0.b.h.q d(Context context, AttributeSet attributeSet) {
        return new s0.b.h.q(context, attributeSet, R.attr.radioButtonStyle);
    }

    public AppCompatTextView e(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    public View f() {
        return null;
    }

    public final View g(Context context, String str, String str2) {
        String str3;
        h<String, Constructor<? extends View>> hVar = e;
        Constructor<? extends View> orDefault = hVar.getOrDefault(str, null);
        if (orDefault == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            orDefault = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(b);
            hVar.put(str, orDefault);
        }
        orDefault.setAccessible(true);
        return (View) orDefault.newInstance(this.a);
    }

    public final void h(View view, String str) {
        if (view == null) {
            throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
        }
    }
}

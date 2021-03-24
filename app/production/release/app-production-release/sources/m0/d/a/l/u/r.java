package m0.d.a.l.u;

import android.util.Log;
import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import m0.d.a.l.m;

public final class r extends Exception {
    public static final StackTraceElement[] k = new StackTraceElement[0];
    public final List<Throwable> f;
    public m g;
    public m0.d.a.l.a h;
    public Class<?> i;
    public String j;

    public static final class a implements Appendable {
        public final Appendable f;
        public boolean g = true;

        public a(Appendable appendable) {
            this.f = appendable;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c) {
            boolean z = false;
            if (this.g) {
                this.g = false;
                this.f.append("  ");
            }
            if (c == '\n') {
                z = true;
            }
            this.g = z;
            this.f.append(c);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) {
            if (charSequence == null) {
                charSequence = BuildConfig.FLAVOR;
            }
            append(charSequence, 0, charSequence.length());
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i, int i2) {
            if (charSequence == null) {
                charSequence = BuildConfig.FLAVOR;
            }
            boolean z = false;
            if (this.g) {
                this.g = false;
                this.f.append("  ");
            }
            if (charSequence.length() > 0 && charSequence.charAt(i2 - 1) == '\n') {
                z = true;
            }
            this.g = z;
            this.f.append(charSequence, i, i2);
            return this;
        }
    }

    public r(String str) {
        List<Throwable> emptyList = Collections.emptyList();
        this.j = str;
        setStackTrace(k);
        this.f = emptyList;
    }

    public r(String str, List<Throwable> list) {
        this.j = str;
        setStackTrace(k);
        this.f = list;
    }

    public static void b(List<Throwable> list, Appendable appendable) {
        try {
            c(list, appendable);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void c(List<Throwable> list, Appendable appendable) {
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            appendable.append("Cause (").append(String.valueOf(i3)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = list.get(i2);
            if (th instanceof r) {
                ((r) th).f(appendable);
            } else {
                d(th, appendable);
            }
            i2 = i3;
        }
    }

    public static void d(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    public final void a(Throwable th, List<Throwable> list) {
        if (th instanceof r) {
            for (Throwable th2 : ((r) th).f) {
                a(th2, list);
            }
            return;
        }
        list.add(th);
    }

    public void e(String str) {
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            StringBuilder s = m0.b.a.a.a.s("Root cause (");
            int i3 = i2 + 1;
            s.append(i3);
            s.append(" of ");
            s.append(size);
            s.append(")");
            Log.i(str, s.toString(), (Throwable) arrayList.get(i2));
            i2 = i3;
        }
    }

    public final void f(Appendable appendable) {
        d(this, appendable);
        b(this.f, new a(appendable));
    }

    public Throwable fillInStackTrace() {
        return this;
    }

    public String getMessage() {
        String str;
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.j);
        Class<?> cls = this.i;
        String str4 = BuildConfig.FLAVOR;
        if (cls != null) {
            StringBuilder s = m0.b.a.a.a.s(", ");
            s.append(this.i);
            str = s.toString();
        } else {
            str = str4;
        }
        sb.append(str);
        if (this.h != null) {
            StringBuilder s2 = m0.b.a.a.a.s(", ");
            s2.append(this.h);
            str2 = s2.toString();
        } else {
            str2 = str4;
        }
        sb.append(str2);
        if (this.g != null) {
            StringBuilder s3 = m0.b.a.a.a.s(", ");
            s3.append(this.g);
            str4 = s3.toString();
        }
        sb.append(str4);
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        if (arrayList.isEmpty()) {
            return sb.toString();
        }
        if (arrayList.size() == 1) {
            str3 = "\nThere was 1 cause:";
        } else {
            sb.append("\nThere were ");
            sb.append(arrayList.size());
            str3 = " causes:";
        }
        sb.append(str3);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Throwable th = (Throwable) it.next();
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    public void printStackTrace() {
        f(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        f(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        f(printWriter);
    }

    public r(String str, Throwable th) {
        List<Throwable> singletonList = Collections.singletonList(th);
        this.j = str;
        setStackTrace(k);
        this.f = singletonList;
    }
}

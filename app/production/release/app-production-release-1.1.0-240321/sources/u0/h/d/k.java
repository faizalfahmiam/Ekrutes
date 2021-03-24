package u0.h.d;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;
import u0.h.c.c.c;
import u0.h.g.e;

public class k {
    public ConcurrentHashMap<Long, c> a = new ConcurrentHashMap<>();

    public interface a<T> {
        int a(T t);

        boolean b(T t);
    }

    public static <T> T e(T[] tArr, int i, a<T> aVar) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        T t = null;
        int i3 = Integer.MAX_VALUE;
        for (T t2 : tArr) {
            int abs = (Math.abs(aVar.a(t2) - i2) * 2) + (aVar.b(t2) == z ? 0 : 1);
            if (t == null || i3 > abs) {
                t = t2;
                i3 = abs;
            }
        }
        return t;
    }

    public Typeface a(Context context, c cVar, Resources resources, int i) {
        throw null;
    }

    public Typeface b(Context context, CancellationSignal cancellationSignal, e.c[] cVarArr, int i) {
        throw null;
    }

    public Typeface c(Context context, InputStream inputStream) {
        File D = u0.h.b.c.D(context);
        if (D == null) {
            return null;
        }
        try {
            if (!u0.h.b.c.o(D, inputStream)) {
                return null;
            }
            Typeface createFromFile = Typeface.createFromFile(D.getPath());
            D.delete();
            return createFromFile;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            D.delete();
        }
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File D = u0.h.b.c.D(context);
        if (D == null) {
            return null;
        }
        try {
            if (!u0.h.b.c.n(D, resources, i)) {
                return null;
            }
            Typeface createFromFile = Typeface.createFromFile(D.getPath());
            D.delete();
            return createFromFile;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            D.delete();
        }
    }
}

package u0.h.g;

import android.content.Context;
import android.graphics.Typeface;
import java.util.concurrent.Callable;
import u0.h.g.e;

public class b implements Callable<e.d> {
    public final /* synthetic */ Context f;
    public final /* synthetic */ a g;
    public final /* synthetic */ int h;
    public final /* synthetic */ String i;

    public b(Context context, a aVar, int i2, String str) {
        this.f = context;
        this.g = aVar;
        this.h = i2;
        this.i = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public e.d call() {
        e.d b = e.b(this.f, this.g, this.h);
        Typeface typeface = b.a;
        if (typeface != null) {
            e.a.b(this.i, typeface);
        }
        return b;
    }
}

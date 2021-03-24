package o0.h.b.m;

import android.util.Pair;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;
import o0.h.a.b.h.h;
import u0.e.a;

public final class w {
    public final Executor a;
    @GuardedBy("this")
    public final Map<Pair<String, String>, h<a>> b = new a();

    public w(Executor executor) {
        this.a = executor;
    }
}

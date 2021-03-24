package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import java.util.Collections;
import java.util.List;
import o0.h.b.g.d;
import o0.h.b.g.g;
import o0.h.b.g.o;
import o0.h.b.i.a;

@Keep
public class TransportRegistrar implements g {
    @Override // o0.h.b.g.g
    public List<d<?>> getComponents() {
        d.b a = d.a(o0.h.a.a.g.class);
        a.a(new o(Context.class, 1, 0));
        a.c(a.a);
        return Collections.singletonList(a.b());
    }
}

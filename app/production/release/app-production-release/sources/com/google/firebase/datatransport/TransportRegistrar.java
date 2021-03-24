package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import java.util.Collections;
import java.util.List;
import m0.h.b.g.d;
import m0.h.b.g.g;
import m0.h.b.g.o;
import m0.h.b.i.a;

@Keep
public class TransportRegistrar implements g {
    @Override // m0.h.b.g.g
    public List<d<?>> getComponents() {
        d.b a = d.a(m0.h.a.a.g.class);
        a.a(new o(Context.class, 1, 0));
        a.c(a.a);
        return Collections.singletonList(a.b());
    }
}

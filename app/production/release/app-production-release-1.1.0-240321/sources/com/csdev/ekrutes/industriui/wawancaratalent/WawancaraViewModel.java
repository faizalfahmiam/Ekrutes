package com.csdev.ekrutes.industriui.wawancaratalent;

import com.csdev.ekrutes.data.model.ListWawancara;
import com.csdev.ekrutes.utils.base.BaseViewModel;
import java.util.List;
import o0.a.a.b.c.a;
import o0.a.a.e.g;
import p0.z.c.i;

public final class WawancaraViewModel extends BaseViewModel {
    public g<a> d;
    public g<String> e;
    public g<List<ListWawancara>> f;
    public final String g;
    public final o0.a.a.b.d.a h;

    public WawancaraViewModel(o0.a.a.b.d.a aVar) {
        if (aVar != null) {
            this.h = aVar;
            this.d = new g<>();
            this.e = new g<>();
            this.f = new g<>();
            this.g = o0.b.a.a.a.J(aVar, o0.b.a.a.a.s("Bearer "));
            return;
        }
        i.f("repository");
        throw null;
    }
}

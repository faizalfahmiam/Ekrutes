package com.csdev.ekrutes.industriui.wawancaratalent;

import com.csdev.ekrutes.data.model.ListWawancara;
import com.csdev.ekrutes.utils.base.BaseViewModel;
import java.util.List;
import m0.a.a.b.c.a;
import m0.a.a.e.g;
import n0.z.c.i;

public final class WawancaraViewModel extends BaseViewModel {
    public g<a> d;
    public g<String> e;
    public g<List<ListWawancara>> f;
    public final String g;
    public final m0.a.a.b.d.a h;

    public WawancaraViewModel(m0.a.a.b.d.a aVar) {
        if (aVar != null) {
            this.h = aVar;
            this.d = new g<>();
            this.e = new g<>();
            this.f = new g<>();
            this.g = m0.b.a.a.a.J(aVar, m0.b.a.a.a.s("Bearer "));
            return;
        }
        i.f("repository");
        throw null;
    }
}

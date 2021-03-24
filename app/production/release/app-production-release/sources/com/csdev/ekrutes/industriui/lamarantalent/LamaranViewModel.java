package com.csdev.ekrutes.industriui.lamarantalent;

import com.csdev.ekrutes.data.model.ListLamaran;
import com.csdev.ekrutes.utils.base.BaseViewModel;
import java.util.List;
import m0.a.a.b.c.a;
import m0.a.a.e.g;
import n0.z.c.i;

public final class LamaranViewModel extends BaseViewModel {
    public g<a> d;
    public g<String> e;
    public g<List<ListLamaran>> f;
    public g<Boolean> g;
    public final String h;
    public final m0.a.a.b.d.a i;

    public LamaranViewModel(m0.a.a.b.d.a aVar) {
        if (aVar != null) {
            this.i = aVar;
            this.d = new g<>();
            this.e = new g<>();
            this.f = new g<>();
            this.g = new g<>();
            this.h = m0.b.a.a.a.J(aVar, m0.b.a.a.a.s("Bearer "));
            this.g.i(Boolean.FALSE);
            return;
        }
        i.f("repository");
        throw null;
    }
}

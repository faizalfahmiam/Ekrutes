package com.csdev.ekrutes.industriui.detaillowongan;

import com.csdev.ekrutes.data.model.Loker;
import com.csdev.ekrutes.utils.base.BaseViewModel;
import m0.a.a.b.c.a;
import m0.a.a.e.g;
import n0.z.c.i;

public final class DetailLowonganViewModel extends BaseViewModel {
    public g<Loker> d;
    public g<Boolean> e;
    public g<a> f;
    public g<String> g;
    public final m0.a.a.b.d.a h;

    public DetailLowonganViewModel(m0.a.a.b.d.a aVar) {
        if (aVar != null) {
            this.h = aVar;
            this.d = new g<>();
            this.e = new g<>();
            this.f = new g<>();
            this.g = new g<>();
            return;
        }
        i.f("repository");
        throw null;
    }
}

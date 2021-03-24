package com.csdev.ekrutes.industriui.kirimlamaran;

import com.csdev.ekrutes.data.model.infoLamaranUser;
import com.csdev.ekrutes.utils.base.BaseViewModel;
import o0.a.a.b.c.a;
import o0.a.a.e.g;
import p0.z.c.i;

public final class KirimLamaranViewModel extends BaseViewModel {
    public g<Boolean> d;
    public g<infoLamaranUser> e;
    public g<a> f;
    public g<String> g;
    public final o0.a.a.b.d.a h;

    public KirimLamaranViewModel(o0.a.a.b.d.a aVar) {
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

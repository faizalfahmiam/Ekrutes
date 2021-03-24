package com.csdev.ekrutes.industriui.hometalent;

import com.csdev.ekrutes.data.model.Home;
import com.csdev.ekrutes.utils.base.BaseViewModel;
import m0.a.a.b.c.a;
import m0.a.a.e.g;
import n0.z.c.i;

public final class HomeTalentViewModel extends BaseViewModel {
    public g<Home> d;
    public g<a> e;
    public g<String> f;
    public g<Boolean> g;
    public final m0.a.a.b.d.a h;

    public HomeTalentViewModel(m0.a.a.b.d.a aVar) {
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

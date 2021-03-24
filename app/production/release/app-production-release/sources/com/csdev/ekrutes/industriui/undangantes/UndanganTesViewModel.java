package com.csdev.ekrutes.industriui.undangantes;

import com.csdev.ekrutes.data.model.UndanganTes;
import com.csdev.ekrutes.utils.base.BaseViewModel;
import java.util.List;
import m0.a.a.b.c.a;
import m0.a.a.e.g;
import n0.z.c.i;

public final class UndanganTesViewModel extends BaseViewModel {
    public g<List<UndanganTes>> d;
    public g<a> e;
    public g<String> f;
    public String g;
    public final m0.a.a.b.d.a h;

    public UndanganTesViewModel(m0.a.a.b.d.a aVar) {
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

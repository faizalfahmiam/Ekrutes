package com.csdev.ekrutes.industriui.listevent;

import com.csdev.ekrutes.data.model.ListEvent;
import com.csdev.ekrutes.utils.base.BaseViewModel;
import java.util.List;
import o0.a.a.b.c.a;
import o0.a.a.e.g;
import p0.z.c.i;

public final class ListEventViewModel extends BaseViewModel {
    public g<List<ListEvent>> d;
    public g<a> e;
    public g<String> f;
    public String g;
    public final o0.a.a.b.d.a h;

    public ListEventViewModel(o0.a.a.b.d.a aVar) {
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

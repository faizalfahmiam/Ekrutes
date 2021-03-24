package com.csdev.ekrutes.industriui.testtalent;

import com.csdev.ekrutes.data.model.HistoryTes;
import com.csdev.ekrutes.data.model.TesTerbuka;
import com.csdev.ekrutes.utils.base.BaseViewModel;
import java.util.List;
import o0.a.a.b.c.a;
import o0.a.a.e.g;
import p0.z.c.i;

public final class TestTalentViewModel extends BaseViewModel {
    public g<a> d;
    public g<a> e;
    public g<String> f;
    public g<TesTerbuka> g;
    public g<List<HistoryTes>> h;
    public final String i;
    public final o0.a.a.b.d.a j;

    public TestTalentViewModel(o0.a.a.b.d.a aVar) {
        if (aVar != null) {
            this.j = aVar;
            this.d = new g<>();
            this.e = new g<>();
            this.f = new g<>();
            this.g = new g<>();
            this.h = new g<>();
            this.i = o0.b.a.a.a.J(aVar, o0.b.a.a.a.s("Bearer "));
            return;
        }
        i.f("repository");
        throw null;
    }
}

package com.csdev.ekrutes.industriui.testtalent;

import com.csdev.ekrutes.data.model.HistoryTes;
import com.csdev.ekrutes.data.model.TesTerbuka;
import com.csdev.ekrutes.utils.base.BaseViewModel;
import java.util.List;
import m0.a.a.b.c.a;
import m0.a.a.e.g;
import n0.z.c.i;

public final class TestTalentViewModel extends BaseViewModel {
    public g<a> d;
    public g<a> e;
    public g<String> f;
    public g<TesTerbuka> g;
    public g<List<HistoryTes>> h;
    public final String i;
    public final m0.a.a.b.d.a j;

    public TestTalentViewModel(m0.a.a.b.d.a aVar) {
        if (aVar != null) {
            this.j = aVar;
            this.d = new g<>();
            this.e = new g<>();
            this.f = new g<>();
            this.g = new g<>();
            this.h = new g<>();
            this.i = m0.b.a.a.a.J(aVar, m0.b.a.a.a.s("Bearer "));
            return;
        }
        i.f("repository");
        throw null;
    }
}

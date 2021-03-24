package com.csdev.ekrutes.industriui.bookmarktalent;

import com.csdev.ekrutes.data.model.Lowongan;
import com.csdev.ekrutes.utils.base.BaseViewModel;
import java.util.List;
import o0.a.a.b.c.a;
import o0.a.a.e.g;
import p0.z.c.i;

public final class BookmarkViewModel extends BaseViewModel {
    public g<List<Lowongan>> d;
    public g<a> e;
    public g<String> f;
    public final o0.a.a.b.d.a g;

    public BookmarkViewModel(o0.a.a.b.d.a aVar) {
        if (aVar != null) {
            this.g = aVar;
            this.d = new g<>();
            this.e = new g<>();
            this.f = new g<>();
            return;
        }
        i.f("repository");
        throw null;
    }
}

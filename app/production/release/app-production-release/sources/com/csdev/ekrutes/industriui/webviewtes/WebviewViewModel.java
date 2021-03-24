package com.csdev.ekrutes.industriui.webviewtes;

import com.csdev.ekrutes.utils.base.BaseViewModel;
import m0.a.a.b.c.a;
import m0.a.a.e.g;
import n0.z.c.i;

public final class WebviewViewModel extends BaseViewModel {
    public g<a> d;
    public g<String> e;
    public final m0.a.a.b.d.a f;

    public WebviewViewModel(m0.a.a.b.d.a aVar) {
        if (aVar != null) {
            this.f = aVar;
            this.d = new g<>();
            this.e = new g<>();
            return;
        }
        i.f("repository");
        throw null;
    }
}

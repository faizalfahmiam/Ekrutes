package com.csdev.ekrutes.industriui.registertalent;

import com.csdev.ekrutes.utils.base.BaseViewModel;
import o0.a.a.b.c.a;
import o0.a.a.e.g;
import p0.z.c.i;

public final class RegisterTalentViewModel extends BaseViewModel {
    public g<a> d;
    public g<String> e;
    public final o0.a.a.b.d.a f;

    public RegisterTalentViewModel(o0.a.a.b.d.a aVar) {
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

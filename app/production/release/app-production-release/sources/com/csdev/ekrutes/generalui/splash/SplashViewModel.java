package com.csdev.ekrutes.generalui.splash;

import com.csdev.ekrutes.utils.base.BaseViewModel;
import m0.a.a.b.d.a;
import m0.a.a.e.g;
import n0.z.c.i;

public final class SplashViewModel extends BaseViewModel {
    public g<String> d;
    public final a e;

    public SplashViewModel(a aVar) {
        if (aVar != null) {
            this.e = aVar;
            this.d = new g<>();
            return;
        }
        i.f("repository");
        throw null;
    }
}

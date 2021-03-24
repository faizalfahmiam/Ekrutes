package com.csdev.ekrutes.industriui.profiletalent;

import com.csdev.ekrutes.data.model.ProfileTalent;
import com.csdev.ekrutes.utils.base.BaseViewModel;
import m0.a.a.b.c.a;
import m0.a.a.e.g;
import n0.z.c.i;

public final class ProfileTalentViewModel extends BaseViewModel {
    public g<ProfileTalent> d;
    public g<a> e;
    public g<String> f;
    public final m0.a.a.b.d.a g;

    public ProfileTalentViewModel(m0.a.a.b.d.a aVar) {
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

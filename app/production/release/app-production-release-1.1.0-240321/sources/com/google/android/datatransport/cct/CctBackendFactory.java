package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import o0.h.a.a.i.e;
import o0.h.a.a.j.q.d;
import o0.h.a.a.j.q.h;
import o0.h.a.a.j.q.m;

@Keep
public class CctBackendFactory implements d {
    @Override // o0.h.a.a.j.q.d
    public m create(h hVar) {
        return new e(hVar.a(), hVar.d(), hVar.c());
    }
}

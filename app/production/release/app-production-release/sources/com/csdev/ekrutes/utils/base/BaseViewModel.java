package com.csdev.ekrutes.utils.base;

import n0.g;
import n0.z.c.j;
import s0.o.i;
import s0.o.v;
import v0.a.j.b;
import v0.a.m.h.d;

public abstract class BaseViewModel extends v implements i {
    public final g c = m0.k.a.a.Y1(a.g);

    public static final class a extends j implements n0.z.b.a<v0.a.j.a> {
        public static final a g = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public v0.a.j.a invoke() {
            return new v0.a.j.a();
        }
    }

    @Override // s0.o.v
    public void g() {
        v0.a.j.a i = i();
        if (!i.g) {
            synchronized (i) {
                if (!i.g) {
                    d<b> dVar = i.f;
                    i.f = null;
                    i.d(dVar);
                }
            }
        }
        i.f();
    }

    public final v0.a.j.a i() {
        return (v0.a.j.a) this.c.getValue();
    }
}

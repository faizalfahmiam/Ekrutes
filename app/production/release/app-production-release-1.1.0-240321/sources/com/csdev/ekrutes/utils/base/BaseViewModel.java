package com.csdev.ekrutes.utils.base;

import p0.g;
import p0.z.c.j;
import u0.o.i;
import u0.o.v;
import x0.a.j.b;
import x0.a.m.h.d;

public abstract class BaseViewModel extends v implements i {
    public final g c = o0.k.a.a.Y1(a.g);

    public static final class a extends j implements p0.z.b.a<x0.a.j.a> {
        public static final a g = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public x0.a.j.a invoke() {
            return new x0.a.j.a();
        }
    }

    @Override // u0.o.v
    public void g() {
        x0.a.j.a i = i();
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

    public final x0.a.j.a i() {
        return (x0.a.j.a) this.c.getValue();
    }
}

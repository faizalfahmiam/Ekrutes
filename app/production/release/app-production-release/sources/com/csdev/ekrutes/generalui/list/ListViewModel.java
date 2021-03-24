package com.csdev.ekrutes.generalui.list;

import com.csdev.ekrutes.data.model.Bahasa;
import com.csdev.ekrutes.data.model.Keahlian;
import com.csdev.ekrutes.data.model.LevelStruktural;
import com.csdev.ekrutes.data.model.Posisi;
import com.csdev.ekrutes.data.model.ProgramStudi;
import com.csdev.ekrutes.data.model.ProvKot;
import com.csdev.ekrutes.utils.base.BaseViewModel;
import java.util.List;
import m0.a.a.b.c.a;
import m0.a.a.e.g;
import n0.z.c.i;
import s0.o.o;

public final class ListViewModel extends BaseViewModel {
    public g<a> d;
    public g<List<ProgramStudi>> e;
    public g<List<LevelStruktural>> f;
    public g<List<Posisi>> g;
    public g<List<ProvKot>> h;
    public g<List<ProvKot>> i;
    public g<List<ProvKot>> j;
    public o<List<Keahlian>> k;
    public o<List<Bahasa>> l;
    public g<String> m;
    public String n;
    public final m0.a.a.b.d.a o;

    public ListViewModel(m0.a.a.b.d.a aVar) {
        if (aVar != null) {
            this.o = aVar;
            this.d = new g<>();
            this.e = new g<>();
            this.f = new g<>();
            this.g = new g<>();
            this.h = new g<>();
            this.i = new g<>();
            this.j = new g<>();
            this.k = new o<>();
            this.l = new o<>();
            this.m = new g<>();
            this.n = m0.b.a.a.a.J(aVar, m0.b.a.a.a.s("Bearer "));
            return;
        }
        i.f("repository");
        throw null;
    }
}

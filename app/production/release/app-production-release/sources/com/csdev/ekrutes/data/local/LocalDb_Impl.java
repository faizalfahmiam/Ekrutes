package com.csdev.ekrutes.data.local;

import android.content.Context;
import java.util.Objects;
import s0.u.d;
import s0.w.a.b;
import s0.w.a.c;

public final class LocalDb_Impl extends LocalDb {
    public volatile m0.a.a.b.a.a i;

    public class a extends d.a {
        public a(int i) {
            super(i);
        }

        @Override // s0.u.d.a
        public void a(b bVar) {
            ((s0.w.a.d.b) bVar).f.execSQL("CREATE TABLE IF NOT EXISTS `test_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `name` TEXT, `username` TEXT, `password` TEXT, `photo` TEXT)");
            s0.w.a.d.b bVar2 = (s0.w.a.d.b) bVar;
            bVar2.f.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            bVar2.f.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \"c7b2df2daad8c0517ac7eadfa9b13742\")");
        }
    }

    @Override // s0.u.c
    public s0.u.b a() {
        return new s0.u.b(this, "test_table");
    }

    @Override // s0.u.c
    public c b(s0.u.a aVar) {
        d dVar = new d(aVar, new a(1), "c7b2df2daad8c0517ac7eadfa9b13742", "4acc6d14645f807bb8cf95cc495a45e2");
        Context context = aVar.b;
        String str = aVar.c;
        if (context != null) {
            Objects.requireNonNull((s0.w.a.d.d) aVar.a);
            return new s0.w.a.d.c(context, str, dVar);
        }
        throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
    }

    @Override // com.csdev.ekrutes.data.local.LocalDb
    public m0.a.a.b.a.a c() {
        m0.a.a.b.a.a aVar;
        if (this.i != null) {
            return this.i;
        }
        synchronized (this) {
            if (this.i == null) {
                this.i = new m0.a.a.b.a.b(this);
            }
            aVar = this.i;
        }
        return aVar;
    }
}

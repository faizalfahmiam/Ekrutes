package com.csdev.ekrutes.data.local;

import android.content.Context;
import java.util.Objects;
import u0.u.d;
import u0.w.a.b;
import u0.w.a.c;

public final class LocalDb_Impl extends LocalDb {
    public volatile o0.a.a.b.a.a i;

    public class a extends d.a {
        public a(int i) {
            super(i);
        }

        @Override // u0.u.d.a
        public void a(b bVar) {
            ((u0.w.a.d.b) bVar).f.execSQL("CREATE TABLE IF NOT EXISTS `test_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `name` TEXT, `username` TEXT, `password` TEXT, `photo` TEXT)");
            u0.w.a.d.b bVar2 = (u0.w.a.d.b) bVar;
            bVar2.f.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            bVar2.f.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \"c7b2df2daad8c0517ac7eadfa9b13742\")");
        }
    }

    @Override // u0.u.c
    public u0.u.b a() {
        return new u0.u.b(this, "test_table");
    }

    @Override // u0.u.c
    public c b(u0.u.a aVar) {
        d dVar = new d(aVar, new a(1), "c7b2df2daad8c0517ac7eadfa9b13742", "4acc6d14645f807bb8cf95cc495a45e2");
        Context context = aVar.b;
        String str = aVar.c;
        if (context != null) {
            Objects.requireNonNull((u0.w.a.d.d) aVar.a);
            return new u0.w.a.d.c(context, str, dVar);
        }
        throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
    }

    @Override // com.csdev.ekrutes.data.local.LocalDb
    public o0.a.a.b.a.a c() {
        o0.a.a.b.a.a aVar;
        if (this.i != null) {
            return this.i;
        }
        synchronized (this) {
            if (this.i == null) {
                this.i = new o0.a.a.b.a.b(this);
            }
            aVar = this.i;
        }
        return aVar;
    }
}

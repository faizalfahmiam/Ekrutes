package m0.h.b.h.e.k;

import java.io.File;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import m0.h.a.b.h.h;
import m0.h.b.h.e.b;
import m0.h.b.h.e.k.t;
import m0.h.b.h.e.q.a;
import m0.h.b.h.e.q.c.c;
import m0.h.b.h.e.q.c.d;

public class c0 implements Callable<h<Void>> {
    public final /* synthetic */ Boolean f;
    public final /* synthetic */ t.e g;

    public c0(t.e eVar, Boolean bool) {
        this.g = eVar;
        this.f = bool;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public h<Void> call() {
        b bVar = b.a;
        a aVar = t.this.m;
        Objects.requireNonNull(aVar);
        bVar.b("Checking for crash reports...");
        File[] p = t.this.p();
        File[] listFiles = t.this.l().listFiles();
        if (listFiles == null) {
            listFiles = new File[0];
        }
        LinkedList<c> linkedList = new LinkedList();
        if (p != null) {
            for (File file : p) {
                StringBuilder s = m0.b.a.a.a.s("Found crash report ");
                s.append(file.getPath());
                bVar.b(s.toString());
                linkedList.add(new d(file, Collections.emptyMap()));
            }
        }
        for (File file2 : listFiles) {
            linkedList.add(new m0.h.b.h.e.q.c.b(file2));
        }
        if (linkedList.isEmpty()) {
            bVar.b("No reports found.");
        }
        if (!this.f.booleanValue()) {
            bVar.b("Reports are being deleted.");
            for (File file3 : t.this.q(l.a)) {
                file3.delete();
            }
            Objects.requireNonNull(t.this.m);
            for (c cVar : linkedList) {
                cVar.remove();
            }
            t.this.s.b.b();
            t.this.w.b(null);
            return m0.h.a.b.b.p.d.d(null);
        }
        bVar.b("Reports are being sent.");
        boolean booleanValue = this.f.booleanValue();
        m0 m0Var = t.this.b;
        Objects.requireNonNull(m0Var);
        if (booleanValue) {
            m0Var.g.b(null);
            t.e eVar = this.g;
            ExecutorService executorService = t.this.e.a;
            return eVar.a.n(executorService, new b0(this, linkedList, booleanValue, executorService));
        }
        throw new IllegalStateException("An invalid data collection token was used.");
    }
}

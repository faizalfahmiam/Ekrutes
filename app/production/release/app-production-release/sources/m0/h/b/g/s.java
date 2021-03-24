package m0.h.b.g;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import m0.h.b.k.a;
import m0.h.b.k.b;
import m0.h.b.k.c;
import m0.h.b.k.d;

public class s implements d, c {
    public final Map<Class<?>, ConcurrentHashMap<b<Object>, Executor>> a = new HashMap();
    public Queue<a<?>> b = new ArrayDeque();
    public final Executor c;

    public s(Executor executor) {
        this.c = executor;
    }

    @Override // m0.h.b.k.d
    public <T> void a(Class<T> cls, b<? super T> bVar) {
        b(cls, this.c, bVar);
    }

    @Override // m0.h.b.k.d
    public synchronized <T> void b(Class<T> cls, Executor executor, b<? super T> bVar) {
        Objects.requireNonNull(cls);
        Objects.requireNonNull(bVar);
        Objects.requireNonNull(executor);
        if (!this.a.containsKey(cls)) {
            this.a.put(cls, new ConcurrentHashMap<>());
        }
        this.a.get(cls).put(bVar, executor);
    }
}

package b1;

import b1.c;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import y0.d0;

public final class k extends c.a {
    @Nullable
    public final Executor a;

    public class a implements c<Object, b<?>> {
        public final /* synthetic */ Type a;
        public final /* synthetic */ Executor b;

        public a(k kVar, Type type, Executor executor) {
            this.a = type;
            this.b = executor;
        }

        @Override // b1.c
        public Type a() {
            return this.a;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [b1.b] */
        @Override // b1.c
        public b<?> b(b<Object> bVar) {
            Executor executor = this.b;
            return executor == null ? bVar : new b(executor, bVar);
        }
    }

    public static final class b<T> implements b<T> {
        public final Executor f;
        public final b<T> g;

        public class a implements d<T> {
            public final /* synthetic */ d a;

            /* renamed from: b1.k$b$a$a  reason: collision with other inner class name */
            public class RunnableC0006a implements Runnable {
                public final /* synthetic */ a0 f;

                public RunnableC0006a(a0 a0Var) {
                    this.f = a0Var;
                }

                public void run() {
                    if (b.this.g.i()) {
                        a aVar = a.this;
                        aVar.a.b(b.this, new IOException("Canceled"));
                        return;
                    }
                    a aVar2 = a.this;
                    aVar2.a.a(b.this, this.f);
                }
            }

            /* renamed from: b1.k$b$a$b  reason: collision with other inner class name */
            public class RunnableC0007b implements Runnable {
                public final /* synthetic */ Throwable f;

                public RunnableC0007b(Throwable th) {
                    this.f = th;
                }

                public void run() {
                    a aVar = a.this;
                    aVar.a.b(b.this, this.f);
                }
            }

            public a(d dVar) {
                this.a = dVar;
            }

            @Override // b1.d
            public void a(b<T> bVar, a0<T> a0Var) {
                b.this.f.execute(new RunnableC0006a(a0Var));
            }

            @Override // b1.d
            public void b(b<T> bVar, Throwable th) {
                b.this.f.execute(new RunnableC0007b(th));
            }
        }

        public b(Executor executor, b<T> bVar) {
            this.f = executor;
            this.g = bVar;
        }

        @Override // b1.b
        public void N(d<T> dVar) {
            this.g.N(new a(dVar));
        }

        @Override // b1.b
        public void cancel() {
            this.g.cancel();
        }

        @Override // b1.b
        public a0<T> f() {
            return this.g.f();
        }

        @Override // b1.b
        public d0 h() {
            return this.g.h();
        }

        @Override // b1.b
        public boolean i() {
            return this.g.i();
        }

        @Override // b1.b
        /* renamed from: l */
        public b<T> clone() {
            return new b(this.f, this.g.l());
        }
    }

    public k(@Nullable Executor executor) {
        this.a = executor;
    }

    @Override // b1.c.a
    @Nullable
    public c<?, ?> a(Type type, Annotation[] annotationArr, c0 c0Var) {
        Executor executor = null;
        if (g0.f(type) != b.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type e = g0.e(0, (ParameterizedType) type);
            if (!g0.i(annotationArr, e0.class)) {
                executor = this.a;
            }
            return new a(this, e, executor);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}

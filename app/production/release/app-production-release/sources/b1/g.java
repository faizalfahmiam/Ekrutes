package b1;

import b1.c;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

@IgnoreJRERequirement
public final class g extends c.a {
    public static final c.a a = new g();

    @IgnoreJRERequirement
    public static final class a<R> implements c<R, CompletableFuture<R>> {
        public final Type a;

        public a(Type type) {
            this.a = type;
        }

        @Override // b1.c
        public Type a() {
            return this.a;
        }

        @Override // b1.c
        public Object b(b bVar) {
            e eVar = new e(this, bVar);
            bVar.N(new f(this, eVar));
            return eVar;
        }
    }

    @IgnoreJRERequirement
    public static final class b<R> implements c<R, CompletableFuture<a0<R>>> {
        public final Type a;

        public b(Type type) {
            this.a = type;
        }

        @Override // b1.c
        public Type a() {
            return this.a;
        }

        @Override // b1.c
        public Object b(b bVar) {
            h hVar = new h(this, bVar);
            bVar.N(new i(this, hVar));
            return hVar;
        }
    }

    @Override // b1.c.a
    @Nullable
    public c<?, ?> a(Type type, Annotation[] annotationArr, c0 c0Var) {
        if (g0.f(type) != CompletableFuture.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type e = g0.e(0, (ParameterizedType) type);
            if (g0.f(e) != a0.class) {
                return new a(e);
            }
            if (e instanceof ParameterizedType) {
                return new b(g0.e(0, (ParameterizedType) e));
            }
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
    }
}

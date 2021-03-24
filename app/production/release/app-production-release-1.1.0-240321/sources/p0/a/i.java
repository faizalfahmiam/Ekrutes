package p0.a;

import p0.z.b.l;

public interface i<T, R> extends j<R>, l<T, R> {

    public interface a<T, R> extends Object<R>, l<T, R> {
    }

    R get(T t);

    a<T, R> q();
}

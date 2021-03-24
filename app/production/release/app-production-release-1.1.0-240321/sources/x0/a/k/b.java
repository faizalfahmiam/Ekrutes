package x0.a.k;

public final class b extends RuntimeException {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(Throwable th) {
        super("The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | " + th, th == null ? new NullPointerException() : th);
    }
}

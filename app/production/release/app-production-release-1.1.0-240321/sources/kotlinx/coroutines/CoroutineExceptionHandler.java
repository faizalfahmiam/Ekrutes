package kotlinx.coroutines;

import p0.x.e;

public interface CoroutineExceptionHandler extends e.a {
    public static final /* synthetic */ int d = 0;

    public static final class a implements e.b<CoroutineExceptionHandler> {
        public static final /* synthetic */ a a = new a();
    }

    void handleException(e eVar, Throwable th);
}

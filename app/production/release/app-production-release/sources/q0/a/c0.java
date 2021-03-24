package q0.a;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineExceptionHandler;
import n0.t;
import n0.x.e;
import n0.z.b.l;

public interface c0 extends e.a {
    public static final a e = a.a;

    public static final class a implements e.b<c0> {
        public static final /* synthetic */ a a = new a();

        static {
            int i = CoroutineExceptionHandler.d;
        }
    }

    boolean a();

    v d(boolean z, boolean z2, l<? super Throwable, t> lVar);

    CancellationException e();

    boolean start();
}

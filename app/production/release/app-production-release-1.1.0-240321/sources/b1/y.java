package b1;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p0.a.a.a.u0.m.o1.c;

public final class y extends b {
    public final Logger l = Logger.getLogger("okio.Okio");
    public final Socket m;

    public y(Socket socket) {
        this.m = socket;
    }

    @Override // b1.b
    public IOException l(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: java.lang.AssertionError */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // b1.b
    public void m() {
        StringBuilder sb;
        Level level;
        Logger logger;
        Exception exc;
        try {
            this.m.close();
            return;
        } catch (Exception e) {
            Logger logger2 = this.l;
            level = Level.WARNING;
            sb = new StringBuilder();
            exc = e;
            logger = logger2;
        } catch (AssertionError e2) {
            if (c.O(e2)) {
                Logger logger3 = this.l;
                level = Level.WARNING;
                sb = new StringBuilder();
                exc = e2;
                logger = logger3;
            } else {
                throw e2;
            }
        }
        sb.append("Failed to close timed out socket ");
        sb.append(this.m);
        logger.log(level, sb.toString(), (Throwable) exc);
    }
}

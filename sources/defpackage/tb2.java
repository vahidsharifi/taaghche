package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class tb2 extends ud {
    public final /* synthetic */ Socket k;

    public tb2(Socket socket) {
        this.k = socket;
    }

    @Override // defpackage.ud
    public final IOException m(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // defpackage.ud
    public final void n() {
        try {
            this.k.close();
        } catch (AssertionError e) {
            if (!sb2.b(e)) {
                throw e;
            }
            Logger logger = sb2.a;
            Level level = Level.WARNING;
            StringBuilder sbA = p12.a("Failed to close timed out socket ");
            sbA.append(this.k);
            logger.log(level, sbA.toString(), (Throwable) e);
        } catch (Exception e2) {
            Logger logger2 = sb2.a;
            Level level2 = Level.WARNING;
            StringBuilder sbA2 = p12.a("Failed to close timed out socket ");
            sbA2.append(this.k);
            logger2.log(level2, sbA2.toString(), (Throwable) e2);
        }
    }
}

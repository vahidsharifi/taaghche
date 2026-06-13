package okhttp3.internal.connection;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class RouteException extends RuntimeException {
    public IOException a;
    public IOException b;

    public RouteException(IOException iOException) {
        super(iOException);
        this.a = iOException;
        this.b = iOException;
    }
}

package okhttp3.internal.http2;

import defpackage.b;
import defpackage.p12;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class StreamResetException extends IOException {
    public final int a;

    /* JADX WARN: Illegal instructions before constructor call */
    public StreamResetException(int i) {
        StringBuilder sbA = p12.a("stream was reset: ");
        sbA.append(b.e(i));
        super(sbA.toString());
        this.a = i;
    }
}

package com.squareup.okhttp.internal.spdy;

import com.squareup.okhttp.internal.NamedRunnable;
import com.squareup.okhttp.internal.spdy.SpdyConnection;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends NamedRunnable {
    public final /* synthetic */ Settings a;
    public final /* synthetic */ SpdyConnection.h b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(SpdyConnection.h hVar, Object[] objArr, Settings settings) {
        super("OkHttp %s ACK Settings", objArr);
        this.b = hVar;
        this.a = settings;
    }

    @Override // com.squareup.okhttp.internal.NamedRunnable
    public final void execute() {
        try {
            SpdyConnection.this.frameWriter.ackSettings(this.a);
        } catch (IOException unused) {
        }
    }
}

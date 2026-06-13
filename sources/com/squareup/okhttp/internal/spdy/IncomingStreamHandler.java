package com.squareup.okhttp.internal.spdy;

/* JADX INFO: loaded from: classes2.dex */
public interface IncomingStreamHandler {
    public static final IncomingStreamHandler REFUSE_INCOMING_STREAMS = new a();

    public static class a implements IncomingStreamHandler {
        @Override // com.squareup.okhttp.internal.spdy.IncomingStreamHandler
        public final void receive(SpdyStream spdyStream) {
            spdyStream.close(ErrorCode.REFUSED_STREAM);
        }
    }

    void receive(SpdyStream spdyStream);
}

package com.squareup.okhttp.internal.spdy;

import defpackage.js;
import defpackage.kt;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface FrameReader extends Closeable {

    public interface Handler {
        void ackSettings();

        void alternateService(int i, String str, kt ktVar, String str2, int i2, long j);

        void data(boolean z, int i, js jsVar, int i2);

        void goAway(int i, ErrorCode errorCode, kt ktVar);

        void headers(boolean z, boolean z2, int i, int i2, List<Header> list, HeadersMode headersMode);

        void ping(boolean z, int i, int i2);

        void priority(int i, int i2, int i3, boolean z);

        void pushPromise(int i, int i2, List<Header> list);

        void rstStream(int i, ErrorCode errorCode);

        void settings(boolean z, Settings settings);

        void windowUpdate(int i, long j);
    }

    boolean nextFrame(Handler handler);

    void readConnectionPreface();
}

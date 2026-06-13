package com.squareup.okhttp.internal.spdy;

import defpackage.js;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface PushObserver {
    public static final PushObserver CANCEL = new a();

    public static class a implements PushObserver {
        @Override // com.squareup.okhttp.internal.spdy.PushObserver
        public final boolean onData(int i, js jsVar, int i2, boolean z) {
            jsVar.skip(i2);
            return true;
        }

        @Override // com.squareup.okhttp.internal.spdy.PushObserver
        public final boolean onHeaders(int i, List<Header> list, boolean z) {
            return true;
        }

        @Override // com.squareup.okhttp.internal.spdy.PushObserver
        public final boolean onRequest(int i, List<Header> list) {
            return true;
        }

        @Override // com.squareup.okhttp.internal.spdy.PushObserver
        public final void onReset(int i, ErrorCode errorCode) {
        }
    }

    boolean onData(int i, js jsVar, int i2, boolean z);

    boolean onHeaders(int i, List<Header> list, boolean z);

    boolean onRequest(int i, List<Header> list);

    void onReset(int i, ErrorCode errorCode);
}

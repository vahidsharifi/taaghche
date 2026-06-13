package com.google.firebase.perf.transport;

import com.google.firebase.perf.v1.PerfMetric;
import defpackage.eo3;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class FlgTransport$$Lambda$1 implements eo3 {
    private static final FlgTransport$$Lambda$1 instance = new FlgTransport$$Lambda$1();

    private FlgTransport$$Lambda$1() {
    }

    @Override // defpackage.eo3
    public Object apply(Object obj) {
        return ((PerfMetric) obj).toByteArray();
    }
}

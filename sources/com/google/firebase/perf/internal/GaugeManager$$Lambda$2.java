package com.google.firebase.perf.internal;

import com.google.firebase.perf.v1.ApplicationProcessState;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class GaugeManager$$Lambda$2 implements Runnable {
    private final GaugeManager arg$1;
    private final String arg$2;
    private final ApplicationProcessState arg$3;

    private GaugeManager$$Lambda$2(GaugeManager gaugeManager, String str, ApplicationProcessState applicationProcessState) {
        this.arg$1 = gaugeManager;
        this.arg$2 = str;
        this.arg$3 = applicationProcessState;
    }

    public static Runnable lambdaFactory$(GaugeManager gaugeManager, String str, ApplicationProcessState applicationProcessState) {
        return new GaugeManager$$Lambda$2(gaugeManager, str, applicationProcessState);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.arg$1.syncFlush(this.arg$2, this.arg$3);
    }
}

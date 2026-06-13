package com.google.firebase.perf.transport;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class TransportManager$$Lambda$2 implements Runnable {
    private final TransportManager arg$1;
    private final PendingPerfEvent arg$2;

    private TransportManager$$Lambda$2(TransportManager transportManager, PendingPerfEvent pendingPerfEvent) {
        this.arg$1 = transportManager;
        this.arg$2 = pendingPerfEvent;
    }

    public static Runnable lambdaFactory$(TransportManager transportManager, PendingPerfEvent pendingPerfEvent) {
        return new TransportManager$$Lambda$2(transportManager, pendingPerfEvent);
    }

    @Override // java.lang.Runnable
    public void run() {
        TransportManager.lambda$finishInitialization$0(this.arg$1, this.arg$2);
    }
}

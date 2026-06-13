package com.google.firebase.perf.transport;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.firebase.inject.Provider;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.v1.PerfMetric;
import defpackage.ko3;
import defpackage.no3;
import defpackage.nq0;
import defpackage.ug;
import defpackage.uk2;

/* JADX INFO: loaded from: classes2.dex */
final class FlgTransport {
    private static final AndroidLogger logger = AndroidLogger.getInstance();
    private ko3<PerfMetric> flgTransport;
    private final Provider<no3> flgTransportFactoryProvider;
    private final String logSourceName;

    public FlgTransport(Provider<no3> provider, String str) {
        this.logSourceName = str;
        this.flgTransportFactoryProvider = provider;
    }

    private boolean initializeFlgTransportClient() {
        if (this.flgTransport == null) {
            no3 no3Var = this.flgTransportFactoryProvider.get();
            if (no3Var != null) {
                this.flgTransport = no3Var.getTransport(this.logSourceName, PerfMetric.class, new nq0("proto"), FlgTransport$$Lambda$1.instance);
            } else {
                logger.warn("Flg TransportFactory is not available at the moment", new Object[0]);
            }
        }
        return this.flgTransport != null;
    }

    @WorkerThread
    public void log(@NonNull PerfMetric perfMetric) {
        if (!initializeFlgTransportClient()) {
            logger.warn("Unable to dispatch event because Flg Transport is not available", new Object[0]);
        } else {
            this.flgTransport.send(new ug(perfMetric, uk2.DEFAULT));
            logger.info("Event is dispatched via Flg Transport", new Object[0]);
        }
    }
}

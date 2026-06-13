package com.google.firebase.perf.network;

import com.google.firebase.perf.impl.NetworkRequestMetricBuilder;
import com.google.firebase.perf.transport.TransportManager;
import com.google.firebase.perf.util.Timer;
import defpackage.bu;
import defpackage.iu;
import defpackage.nx2;
import defpackage.tf1;
import defpackage.uq2;
import defpackage.yv2;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class InstrumentOkHttpEnqueueCallback implements iu {
    private final NetworkRequestMetricBuilder mBuilder;
    private final iu mCallback;
    private final long mStartTimeMicros;
    private final Timer mTimer;

    public InstrumentOkHttpEnqueueCallback(iu iuVar, TransportManager transportManager, Timer timer, long j) {
        this.mCallback = iuVar;
        this.mBuilder = NetworkRequestMetricBuilder.builder(transportManager);
        this.mStartTimeMicros = j;
        this.mTimer = timer;
    }

    @Override // defpackage.iu
    public void onFailure(bu buVar, IOException iOException) {
        yv2 yv2Var = ((uq2) buVar).e;
        if (yv2Var != null) {
            tf1 tf1Var = yv2Var.a;
            if (tf1Var != null) {
                this.mBuilder.setUrl(tf1Var.u().toString());
            }
            String str = yv2Var.b;
            if (str != null) {
                this.mBuilder.setHttpMethod(str);
            }
        }
        this.mBuilder.setRequestStartTimeMicros(this.mStartTimeMicros);
        this.mBuilder.setTimeToResponseCompletedMicros(this.mTimer.getDurationMicros());
        NetworkRequestMetricBuilderUtil.logError(this.mBuilder);
        this.mCallback.onFailure(buVar, iOException);
    }

    @Override // defpackage.iu
    public void onResponse(bu buVar, nx2 nx2Var) {
        FirebasePerfOkHttpClient.sendNetworkMetric(nx2Var, this.mBuilder, this.mStartTimeMicros, this.mTimer.getDurationMicros());
        this.mCallback.onResponse(buVar, nx2Var);
    }
}

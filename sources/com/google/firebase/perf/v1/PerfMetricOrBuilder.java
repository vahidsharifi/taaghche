package com.google.firebase.perf.v1;

import com.google.protobuf.b0;
import defpackage.v22;

/* JADX INFO: loaded from: classes2.dex */
public interface PerfMetricOrBuilder extends v22 {
    ApplicationInfo getApplicationInfo();

    @Override // defpackage.v22
    /* synthetic */ b0 getDefaultInstanceForType();

    GaugeMetric getGaugeMetric();

    NetworkRequestMetric getNetworkRequestMetric();

    TraceMetric getTraceMetric();

    TransportInfo getTransportInfo();

    boolean hasApplicationInfo();

    boolean hasGaugeMetric();

    boolean hasNetworkRequestMetric();

    boolean hasTraceMetric();

    boolean hasTransportInfo();

    @Override // defpackage.v22
    /* synthetic */ boolean isInitialized();
}

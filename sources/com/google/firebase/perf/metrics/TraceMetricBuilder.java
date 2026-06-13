package com.google.firebase.perf.metrics;

import androidx.annotation.NonNull;
import com.google.firebase.perf.v1.PerfSession;
import com.google.firebase.perf.v1.TraceMetric;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class TraceMetricBuilder {
    private final Trace mTrace;

    public TraceMetricBuilder(@NonNull Trace trace) {
        this.mTrace = trace;
    }

    public TraceMetric build() {
        TraceMetric.Builder durationUs = TraceMetric.newBuilder().setName(this.mTrace.getName()).setClientStartTimeUs(this.mTrace.getStartTime().getMicros()).setDurationUs(this.mTrace.getStartTime().getDurationMicros(this.mTrace.getEndTime()));
        for (Counter counter : this.mTrace.getCounters().values()) {
            durationUs.putCounters(counter.getName(), counter.getCount());
        }
        List<Trace> subtraces = this.mTrace.getSubtraces();
        if (!subtraces.isEmpty()) {
            Iterator<Trace> it = subtraces.iterator();
            while (it.hasNext()) {
                durationUs.addSubtraces(new TraceMetricBuilder(it.next()).build());
            }
        }
        durationUs.putAllCustomAttributes(this.mTrace.getAttributes());
        PerfSession[] perfSessionArrBuildAndSort = com.google.firebase.perf.internal.PerfSession.buildAndSort(this.mTrace.getSessions());
        if (perfSessionArrBuildAndSort != null) {
            durationUs.addAllPerfSessions(Arrays.asList(perfSessionArrBuildAndSort));
        }
        return durationUs.build();
    }
}

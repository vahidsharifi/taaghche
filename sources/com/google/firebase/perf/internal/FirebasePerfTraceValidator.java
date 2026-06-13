package com.google.firebase.perf.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.v1.TraceMetric;
import defpackage.p12;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class FirebasePerfTraceValidator extends PerfMetricValidator {
    private static final AndroidLogger logger = AndroidLogger.getInstance();
    private TraceMetric mTraceMetric;

    public FirebasePerfTraceValidator(@NonNull TraceMetric traceMetric) {
        this.mTraceMetric = traceMetric;
    }

    private boolean areCountersValid(@NonNull TraceMetric traceMetric) {
        return areCountersValid(traceMetric, 0);
    }

    private boolean hasCounters(@NonNull TraceMetric traceMetric) {
        if (traceMetric.getCountersCount() > 0) {
            return true;
        }
        Iterator<TraceMetric> it = traceMetric.getSubtracesList().iterator();
        while (it.hasNext()) {
            if (it.next().getCountersCount() > 0) {
                return true;
            }
        }
        return false;
    }

    private boolean hasValidAttibutes(Map<String, String> map) {
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            String strValidateAttribute = PerfMetricValidator.validateAttribute(it.next());
            if (strValidateAttribute != null) {
                logger.warn(strValidateAttribute, new Object[0]);
                return false;
            }
        }
        return true;
    }

    private boolean isValidCounterId(@Nullable String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            logger.warn("counterId is empty", new Object[0]);
            return false;
        }
        if (strTrim.length() <= 100) {
            return true;
        }
        logger.warn("counterId exceeded max length 100", new Object[0]);
        return false;
    }

    private boolean isValidCounterValue(@Nullable Long l) {
        return l != null;
    }

    private boolean isValidTrace(@Nullable TraceMetric traceMetric, int i) {
        if (traceMetric == null) {
            logger.warn("TraceMetric is null", new Object[0]);
            return false;
        }
        if (i > 1) {
            logger.warn("Exceed MAX_SUBTRACE_DEEP:1", new Object[0]);
            return false;
        }
        if (!isValidTraceId(traceMetric.getName())) {
            AndroidLogger androidLogger = logger;
            StringBuilder sbA = p12.a("invalid TraceId:");
            sbA.append(traceMetric.getName());
            androidLogger.warn(sbA.toString(), new Object[0]);
            return false;
        }
        if (!isValidTraceDuration(traceMetric)) {
            AndroidLogger androidLogger2 = logger;
            StringBuilder sbA2 = p12.a("invalid TraceDuration:");
            sbA2.append(traceMetric.getDurationUs());
            androidLogger2.warn(sbA2.toString(), new Object[0]);
            return false;
        }
        if (!traceMetric.hasClientStartTimeUs()) {
            logger.warn("clientStartTimeUs is null.", new Object[0]);
            return false;
        }
        Iterator<TraceMetric> it = traceMetric.getSubtracesList().iterator();
        while (it.hasNext()) {
            if (!isValidTrace(it.next(), i + 1)) {
                return false;
            }
        }
        return hasValidAttibutes(traceMetric.getCustomAttributesMap());
    }

    private boolean isValidTraceDuration(@Nullable TraceMetric traceMetric) {
        return traceMetric != null && traceMetric.getDurationUs() > 0;
    }

    private boolean isValidTraceId(@Nullable String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        return !strTrim.isEmpty() && strTrim.length() <= 100;
    }

    @Override // com.google.firebase.perf.internal.PerfMetricValidator
    public boolean isValidPerfMetric() {
        if (!isValidTrace(this.mTraceMetric, 0)) {
            AndroidLogger androidLogger = logger;
            StringBuilder sbA = p12.a("Invalid Trace:");
            sbA.append(this.mTraceMetric.getName());
            androidLogger.warn(sbA.toString(), new Object[0]);
            return false;
        }
        if (!hasCounters(this.mTraceMetric) || areCountersValid(this.mTraceMetric)) {
            return true;
        }
        AndroidLogger androidLogger2 = logger;
        StringBuilder sbA2 = p12.a("Invalid Counters for Trace:");
        sbA2.append(this.mTraceMetric.getName());
        androidLogger2.warn(sbA2.toString(), new Object[0]);
        return false;
    }

    private boolean areCountersValid(@Nullable TraceMetric traceMetric, int i) {
        if (traceMetric == null) {
            return false;
        }
        if (i > 1) {
            logger.warn("Exceed MAX_SUBTRACE_DEEP:1", new Object[0]);
            return false;
        }
        for (Map.Entry<String, Long> entry : traceMetric.getCountersMap().entrySet()) {
            if (!isValidCounterId(entry.getKey())) {
                AndroidLogger androidLogger = logger;
                StringBuilder sbA = p12.a("invalid CounterId:");
                sbA.append(entry.getKey());
                androidLogger.warn(sbA.toString(), new Object[0]);
                return false;
            }
            if (!isValidCounterValue(entry.getValue())) {
                AndroidLogger androidLogger2 = logger;
                StringBuilder sbA2 = p12.a("invalid CounterValue:");
                sbA2.append(entry.getValue());
                androidLogger2.warn(sbA2.toString(), new Object[0]);
                return false;
            }
        }
        Iterator<TraceMetric> it = traceMetric.getSubtracesList().iterator();
        while (it.hasNext()) {
            if (!areCountersValid(it.next(), i + 1)) {
                return false;
            }
        }
        return true;
    }
}

package com.google.firebase.perf.transport;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.firebase.perf.config.ConfigResolver;
import com.google.firebase.perf.internal.ResourceType;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.util.Clock;
import com.google.firebase.perf.util.Constants;
import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.util.Utils;
import com.google.firebase.perf.v1.PerfMetric;
import com.google.firebase.perf.v1.PerfSession;
import com.google.firebase.perf.v1.SessionVerbosity;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class RateLimiter {
    private final ConfigResolver configResolver;
    private boolean isLogcatEnabled;
    private RateLimiterImpl mNetworkLimiter;
    private RateLimiterImpl mTraceLimiter;
    private final float samplingBucketId;

    public static class RateLimiterImpl {
        private final boolean isLogcatEnabled;
        private long mBackgroundCapacity;
        private double mBackgroundRate;
        private long mCapacity;
        private final Clock mClock;
        private long mForegroundCapacity;
        private double mForegroundRate;
        private Timer mLastTimeTokenConsumed;
        private double mRate;
        private long mTokenCount;
        private static final AndroidLogger logger = AndroidLogger.getInstance();
        private static final long MICROS_IN_A_SECOND = TimeUnit.SECONDS.toMicros(1);

        public RateLimiterImpl(double d, long j, Clock clock, ConfigResolver configResolver, @ResourceType String str, boolean z) {
            this.mClock = clock;
            this.mCapacity = j;
            this.mRate = d;
            this.mTokenCount = j;
            this.mLastTimeTokenConsumed = clock.getTime();
            setRateByReadingRemoteConfigValues(configResolver, str, z);
            this.isLogcatEnabled = z;
        }

        private static long getBlimitEvents(ConfigResolver configResolver, @ResourceType String str) {
            return str == "Trace" ? configResolver.getTraceEventCountBackground() : configResolver.getNetworkEventCountBackground();
        }

        private static long getBlimitSec(ConfigResolver configResolver, @ResourceType String str) {
            return str == "Trace" ? configResolver.getRateLimitSec() : configResolver.getRateLimitSec();
        }

        private static long getFlimitEvents(ConfigResolver configResolver, @ResourceType String str) {
            return str == "Trace" ? configResolver.getTraceEventCountForeground() : configResolver.getNetworkEventCountForeground();
        }

        private static long getFlimitSec(ConfigResolver configResolver, @ResourceType String str) {
            return str == "Trace" ? configResolver.getRateLimitSec() : configResolver.getRateLimitSec();
        }

        private void setRateByReadingRemoteConfigValues(ConfigResolver configResolver, @ResourceType String str, boolean z) {
            long flimitSec = getFlimitSec(configResolver, str);
            long flimitEvents = getFlimitEvents(configResolver, str);
            double d = flimitEvents;
            double d2 = flimitSec;
            Double.isNaN(d);
            Double.isNaN(d2);
            double d3 = d / d2;
            this.mForegroundRate = d3;
            this.mForegroundCapacity = flimitEvents;
            if (z) {
                logger.debug(String.format(Locale.ENGLISH, "Foreground %s logging rate:%f, burst capacity:%d", str, Double.valueOf(d3), Long.valueOf(this.mForegroundCapacity)), new Object[0]);
            }
            long blimitSec = getBlimitSec(configResolver, str);
            long blimitEvents = getBlimitEvents(configResolver, str);
            double d4 = blimitEvents;
            double d5 = blimitSec;
            Double.isNaN(d4);
            Double.isNaN(d5);
            double d6 = d4 / d5;
            this.mBackgroundRate = d6;
            this.mBackgroundCapacity = blimitEvents;
            if (z) {
                logger.debug(String.format(Locale.ENGLISH, "Background %s logging rate:%f, capacity:%d", str, Double.valueOf(d6), Long.valueOf(this.mBackgroundCapacity)), new Object[0]);
            }
        }

        public synchronized void changeRate(boolean z) {
            this.mRate = z ? this.mForegroundRate : this.mBackgroundRate;
            this.mCapacity = z ? this.mForegroundCapacity : this.mBackgroundCapacity;
        }

        public synchronized boolean check(@NonNull PerfMetric perfMetric) {
            Timer time = this.mClock.getTime();
            double durationMicros = this.mLastTimeTokenConsumed.getDurationMicros(time);
            double d = this.mRate;
            Double.isNaN(durationMicros);
            double d2 = durationMicros * d;
            double d3 = MICROS_IN_A_SECOND;
            Double.isNaN(d3);
            long jMin = Math.min(this.mTokenCount + Math.max(0L, (long) (d2 / d3)), this.mCapacity);
            this.mTokenCount = jMin;
            if (jMin > 0) {
                this.mTokenCount = jMin - 1;
                this.mLastTimeTokenConsumed = time;
                return true;
            }
            if (this.isLogcatEnabled) {
                logger.warn("Exceeded log rate limit, dropping the log.", new Object[0]);
            }
            return false;
        }

        @VisibleForTesting
        public long getBackgroundCapacity() {
            return this.mBackgroundCapacity;
        }

        @VisibleForTesting
        public double getBackgroundRate() {
            return this.mBackgroundRate;
        }

        @VisibleForTesting
        public long getForegroundCapacity() {
            return this.mForegroundCapacity;
        }

        @VisibleForTesting
        public double getForegroundRate() {
            return this.mForegroundRate;
        }

        @VisibleForTesting
        public double getRate() {
            return this.mRate;
        }

        @VisibleForTesting
        public void setRate(double d) {
            this.mRate = d;
        }
    }

    public RateLimiter(@NonNull Context context, double d, long j) {
        this(d, j, new Clock(), getSamplingBucketId(), ConfigResolver.getInstance());
        this.isLogcatEnabled = Utils.isDebugLoggingEnabled(context);
    }

    @VisibleForTesting
    public static float getSamplingBucketId() {
        return new Random().nextFloat();
    }

    private boolean hasVerboseSessions(List<PerfSession> list) {
        return list.size() > 0 && list.get(0).getSessionVerbosityCount() > 0 && list.get(0).getSessionVerbosity(0) == SessionVerbosity.GAUGES_AND_SYSTEM_EVENTS;
    }

    private boolean isDeviceAllowedToSendNetworkEvents() {
        return this.samplingBucketId < this.configResolver.getNetworkRequestSamplingRate();
    }

    private boolean isDeviceAllowedToSendTraces() {
        return this.samplingBucketId < this.configResolver.getTraceSamplingRate();
    }

    public void changeRate(boolean z) {
        this.mTraceLimiter.changeRate(z);
        this.mNetworkLimiter.changeRate(z);
    }

    public boolean check(PerfMetric perfMetric) {
        if (perfMetric.hasTraceMetric() && !isDeviceAllowedToSendTraces() && !hasVerboseSessions(perfMetric.getTraceMetric().getPerfSessionsList())) {
            return false;
        }
        if (perfMetric.hasNetworkRequestMetric() && !isDeviceAllowedToSendNetworkEvents() && !hasVerboseSessions(perfMetric.getNetworkRequestMetric().getPerfSessionsList())) {
            return false;
        }
        if (!isRateLimited(perfMetric)) {
            return true;
        }
        if (perfMetric.hasNetworkRequestMetric()) {
            return this.mNetworkLimiter.check(perfMetric);
        }
        if (perfMetric.hasTraceMetric()) {
            return this.mTraceLimiter.check(perfMetric);
        }
        return false;
    }

    @VisibleForTesting
    public boolean getIsDeviceAllowedToSendNetworkEvents() {
        return isDeviceAllowedToSendNetworkEvents();
    }

    @VisibleForTesting
    public boolean getIsDeviceAllowedToSendTraces() {
        return isDeviceAllowedToSendTraces();
    }

    public boolean isRateLimited(@NonNull PerfMetric perfMetric) {
        return (!perfMetric.hasTraceMetric() || (!(perfMetric.getTraceMetric().getName().equals(Constants.TraceNames.FOREGROUND_TRACE_NAME.toString()) || perfMetric.getTraceMetric().getName().equals(Constants.TraceNames.BACKGROUND_TRACE_NAME.toString())) || perfMetric.getTraceMetric().getCountersCount() <= 0)) && !perfMetric.hasGaugeMetric();
    }

    public RateLimiter(double d, long j, Clock clock, float f, ConfigResolver configResolver) {
        boolean z = false;
        this.isLogcatEnabled = false;
        this.mTraceLimiter = null;
        this.mNetworkLimiter = null;
        if (0.0f <= f && f < 1.0f) {
            z = true;
        }
        Utils.checkArgument(z, "Sampling bucket ID should be in range [0.0f, 1.0f).");
        this.samplingBucketId = f;
        this.configResolver = configResolver;
        this.mTraceLimiter = new RateLimiterImpl(d, j, clock, configResolver, "Trace", this.isLogcatEnabled);
        this.mNetworkLimiter = new RateLimiterImpl(d, j, clock, configResolver, ResourceType.NETWORK, this.isLogcatEnabled);
    }
}

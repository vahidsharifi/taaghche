package com.google.firebase.perf.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.core.app.FrameMetricsAggregator;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.firebase.perf.config.ConfigResolver;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.transport.TransportManager;
import com.google.firebase.perf.util.Clock;
import com.google.firebase.perf.util.Constants;
import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.util.Utils;
import com.google.firebase.perf.v1.ApplicationProcessState;
import com.google.firebase.perf.v1.TraceMetric;
import defpackage.p12;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class AppStateMonitor implements Application.ActivityLifecycleCallbacks {
    private static final String FRAME_METRICS_AGGREGATOR_CLASSNAME = "androidx.core.app.FrameMetricsAggregator";
    private static final AndroidLogger logger = AndroidLogger.getInstance();
    private static volatile AppStateMonitor sInstance;
    private boolean hasFrameMetricsAggregator;
    private final Clock mClock;
    private FrameMetricsAggregator mFrameMetricsAggregator;
    private Timer mResumeTime;
    private Timer mStopTime;
    private final TransportManager transportManager;
    private boolean mRegistered = false;
    private boolean mIsColdStart = true;
    private final WeakHashMap<Activity, Boolean> mResumed = new WeakHashMap<>();
    private final Map<String, Long> mMetrics = new HashMap();
    private AtomicInteger mTsnsCount = new AtomicInteger(0);
    private ApplicationProcessState mCurrentState = ApplicationProcessState.BACKGROUND;
    private Set<WeakReference<AppStateCallback>> mClients = new HashSet();
    private final WeakHashMap<Activity, Trace> mActivity2ScreenTrace = new WeakHashMap<>();
    private ConfigResolver mConfigResolver = ConfigResolver.getInstance();

    public interface AppStateCallback {
        void onUpdateAppState(ApplicationProcessState applicationProcessState);
    }

    public AppStateMonitor(TransportManager transportManager, Clock clock) {
        this.hasFrameMetricsAggregator = false;
        this.transportManager = transportManager;
        this.mClock = clock;
        boolean zHasFrameMetricsAggregatorClass = hasFrameMetricsAggregatorClass();
        this.hasFrameMetricsAggregator = zHasFrameMetricsAggregatorClass;
        if (zHasFrameMetricsAggregatorClass) {
            this.mFrameMetricsAggregator = new FrameMetricsAggregator();
        }
    }

    public static AppStateMonitor getInstance() {
        if (sInstance == null) {
            synchronized (AppStateMonitor.class) {
                if (sInstance == null) {
                    sInstance = new AppStateMonitor(TransportManager.getInstance(), new Clock());
                }
            }
        }
        return sInstance;
    }

    public static String getScreenTraceName(Activity activity) {
        StringBuilder sbA = p12.a(Constants.SCREEN_TRACE_PREFIX);
        sbA.append(activity.getClass().getSimpleName());
        return sbA.toString();
    }

    private boolean hasFrameMetricsAggregatorClass() {
        return true;
    }

    private boolean isScreenTraceSupported(Activity activity) {
        return (!this.hasFrameMetricsAggregator || activity.getWindow() == null || (activity.getWindow().getAttributes().flags & 16777216) == 0) ? false : true;
    }

    private void sendScreenTrace(Activity activity) {
        Trace trace;
        int i;
        int i2;
        int i3;
        SparseIntArray sparseIntArray;
        if (this.mActivity2ScreenTrace.containsKey(activity) && (trace = this.mActivity2ScreenTrace.get(activity)) != null) {
            this.mActivity2ScreenTrace.remove(activity);
            SparseIntArray[] sparseIntArrayArrRemove = this.mFrameMetricsAggregator.remove(activity);
            if (sparseIntArrayArrRemove == null || (sparseIntArray = sparseIntArrayArrRemove[0]) == null) {
                i = 0;
                i2 = 0;
                i3 = 0;
            } else {
                i = 0;
                i2 = 0;
                i3 = 0;
                for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                    int iKeyAt = sparseIntArray.keyAt(i4);
                    int iValueAt = sparseIntArray.valueAt(i4);
                    i += iValueAt;
                    if (iKeyAt > 700) {
                        i3 += iValueAt;
                    }
                    if (iKeyAt > 16) {
                        i2 += iValueAt;
                    }
                }
            }
            if (i > 0) {
                trace.putMetric(Constants.CounterNames.FRAMES_TOTAL.toString(), i);
            }
            if (i2 > 0) {
                trace.putMetric(Constants.CounterNames.FRAMES_SLOW.toString(), i2);
            }
            if (i3 > 0) {
                trace.putMetric(Constants.CounterNames.FRAMES_FROZEN.toString(), i3);
            }
            if (Utils.isDebugLoggingEnabled(activity.getApplicationContext())) {
                AndroidLogger androidLogger = logger;
                StringBuilder sbA = p12.a("sendScreenTrace name:");
                sbA.append(getScreenTraceName(activity));
                sbA.append(" _fr_tot:");
                sbA.append(i);
                sbA.append(" _fr_slo:");
                sbA.append(i2);
                sbA.append(" _fr_fzn:");
                sbA.append(i3);
                androidLogger.debug(sbA.toString(), new Object[0]);
            }
            trace.stop();
        }
    }

    private void sendSessionLog(String str, Timer timer, Timer timer2) {
        if (this.mConfigResolver.isPerformanceMonitoringEnabled()) {
            TraceMetric.Builder builderAddPerfSessions = TraceMetric.newBuilder().setName(str).setClientStartTimeUs(timer.getMicros()).setDurationUs(timer.getDurationMicros(timer2)).addPerfSessions(SessionManager.getInstance().perfSession().build());
            int andSet = this.mTsnsCount.getAndSet(0);
            synchronized (this.mMetrics) {
                builderAddPerfSessions.putAllCounters(this.mMetrics);
                if (andSet != 0) {
                    builderAddPerfSessions.putCounters(Constants.CounterNames.TRACE_STARTED_NOT_STOPPED.toString(), andSet);
                }
                this.mMetrics.clear();
            }
            this.transportManager.log(builderAddPerfSessions.build(), ApplicationProcessState.FOREGROUND_BACKGROUND);
        }
    }

    private void updateAppState(ApplicationProcessState applicationProcessState) {
        this.mCurrentState = applicationProcessState;
        synchronized (this.mClients) {
            Iterator<WeakReference<AppStateCallback>> it = this.mClients.iterator();
            while (it.hasNext()) {
                AppStateCallback appStateCallback = it.next().get();
                if (appStateCallback != null) {
                    appStateCallback.onUpdateAppState(this.mCurrentState);
                } else {
                    it.remove();
                }
            }
        }
    }

    @VisibleForTesting
    public WeakHashMap<Activity, Trace> getActivity2ScreenTrace() {
        return this.mActivity2ScreenTrace;
    }

    public ApplicationProcessState getAppState() {
        return this.mCurrentState;
    }

    @VisibleForTesting
    public Timer getPauseTime() {
        return this.mStopTime;
    }

    @VisibleForTesting
    public Timer getResumeTime() {
        return this.mResumeTime;
    }

    @VisibleForTesting
    public WeakHashMap<Activity, Boolean> getResumed() {
        return this.mResumed;
    }

    public void incrementCount(@NonNull String str, long j) {
        synchronized (this.mMetrics) {
            Long l = this.mMetrics.get(str);
            if (l == null) {
                this.mMetrics.put(str, Long.valueOf(j));
            } else {
                this.mMetrics.put(str, Long.valueOf(l.longValue() + j));
            }
        }
    }

    public void incrementTsnsCount(int i) {
        this.mTsnsCount.addAndGet(i);
    }

    public boolean isColdStart() {
        return this.mIsColdStart;
    }

    public boolean isForeground() {
        return this.mCurrentState == ApplicationProcessState.FOREGROUND;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        if (this.mResumed.isEmpty()) {
            this.mResumeTime = this.mClock.getTime();
            this.mResumed.put(activity, Boolean.TRUE);
            updateAppState(ApplicationProcessState.FOREGROUND);
            if (this.mIsColdStart) {
                this.mIsColdStart = false;
            } else {
                sendSessionLog(Constants.TraceNames.BACKGROUND_TRACE_NAME.toString(), this.mStopTime, this.mResumeTime);
            }
        } else {
            this.mResumed.put(activity, Boolean.TRUE);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        if (isScreenTraceSupported(activity) && this.mConfigResolver.isPerformanceMonitoringEnabled()) {
            this.mFrameMetricsAggregator.add(activity);
            Trace trace = new Trace(getScreenTraceName(activity), this.transportManager, this.mClock, this);
            trace.start();
            this.mActivity2ScreenTrace.put(activity, trace);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(Activity activity) {
        if (isScreenTraceSupported(activity)) {
            sendScreenTrace(activity);
        }
        if (this.mResumed.containsKey(activity)) {
            this.mResumed.remove(activity);
            if (this.mResumed.isEmpty()) {
                this.mStopTime = this.mClock.getTime();
                updateAppState(ApplicationProcessState.BACKGROUND);
                sendSessionLog(Constants.TraceNames.FOREGROUND_TRACE_NAME.toString(), this.mResumeTime, this.mStopTime);
            }
        }
    }

    public synchronized void registerActivityLifecycleCallbacks(Context context) {
        if (this.mRegistered) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
            this.mRegistered = true;
        }
    }

    public void registerForAppState(WeakReference<AppStateCallback> weakReference) {
        synchronized (this.mClients) {
            this.mClients.add(weakReference);
        }
    }

    @VisibleForTesting
    public void setIsColdStart(boolean z) {
        this.mIsColdStart = z;
    }

    public synchronized void unregisterActivityLifecycleCallbacks(Context context) {
        if (this.mRegistered) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof Application) {
                ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this);
                this.mRegistered = false;
            }
        }
    }

    public void unregisterForAppState(WeakReference<AppStateCallback> weakReference) {
        synchronized (this.mClients) {
            this.mClients.remove(weakReference);
        }
    }
}

package com.google.firebase.perf.metrics;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.firebase.perf.internal.SessionManager;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.provider.FirebasePerfProvider;
import com.google.firebase.perf.transport.TransportManager;
import com.google.firebase.perf.util.Clock;
import com.google.firebase.perf.util.Constants;
import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.v1.ApplicationProcessState;
import com.google.firebase.perf.v1.TraceMetric;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class AppStartTrace implements Application.ActivityLifecycleCallbacks {
    private static final long MAX_LATENCY_BEFORE_UI_INIT = TimeUnit.MINUTES.toMicros(1);
    private static volatile AppStartTrace sInstance;
    private Context mAppContext;
    private WeakReference<Activity> mAppStartActivity;
    private final Clock mClock;
    private WeakReference<Activity> mLaunchActivity;
    private final TransportManager transportManager;
    private boolean mRegistered = false;
    private boolean mTooLateToInitUI = false;
    private Timer mOnCreateTime = null;
    private Timer mOnStartTime = null;
    private Timer mOnResumeTime = null;
    private boolean mIsStartFromBackground = false;

    public static class StartFromBackgroundRunnable implements Runnable {
        private final AppStartTrace mTrace;

        public StartFromBackgroundRunnable(AppStartTrace appStartTrace) {
            this.mTrace = appStartTrace;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.mTrace.mOnCreateTime == null) {
                this.mTrace.mIsStartFromBackground = true;
            }
        }
    }

    public AppStartTrace(@NonNull TransportManager transportManager, @NonNull Clock clock) {
        this.transportManager = transportManager;
        this.mClock = clock;
    }

    public static AppStartTrace getInstance() {
        return sInstance != null ? sInstance : getInstance(TransportManager.getInstance(), new Clock());
    }

    @Keep
    public static void setLauncherActivityOnCreateTime(String str) {
    }

    @Keep
    public static void setLauncherActivityOnResumeTime(String str) {
    }

    @Keep
    public static void setLauncherActivityOnStartTime(String str) {
    }

    @Nullable
    @VisibleForTesting
    public Activity getAppStartActivity() {
        return this.mAppStartActivity.get();
    }

    @Nullable
    @VisibleForTesting
    public Activity getLaunchActivity() {
        return this.mLaunchActivity.get();
    }

    @VisibleForTesting
    public Timer getOnCreateTime() {
        return this.mOnCreateTime;
    }

    @VisibleForTesting
    public Timer getOnResumeTime() {
        return this.mOnResumeTime;
    }

    @VisibleForTesting
    public Timer getOnStartTime() {
        return this.mOnStartTime;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        if (!this.mIsStartFromBackground && this.mOnCreateTime == null) {
            this.mLaunchActivity = new WeakReference<>(activity);
            this.mOnCreateTime = this.mClock.getTime();
            if (FirebasePerfProvider.getAppStartTime().getDurationMicros(this.mOnCreateTime) > MAX_LATENCY_BEFORE_UI_INIT) {
                this.mTooLateToInitUI = true;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        if (!this.mIsStartFromBackground && this.mOnResumeTime == null && !this.mTooLateToInitUI) {
            this.mAppStartActivity = new WeakReference<>(activity);
            this.mOnResumeTime = this.mClock.getTime();
            Timer appStartTime = FirebasePerfProvider.getAppStartTime();
            AndroidLogger.getInstance().debug("onResume(): " + activity.getClass().getName() + ": " + appStartTime.getDurationMicros(this.mOnResumeTime) + " microseconds", new Object[0]);
            TraceMetric.Builder durationUs = TraceMetric.newBuilder().setName(Constants.TraceNames.APP_START_TRACE_NAME.toString()).setClientStartTimeUs(appStartTime.getMicros()).setDurationUs(appStartTime.getDurationMicros(this.mOnResumeTime));
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(TraceMetric.newBuilder().setName(Constants.TraceNames.ON_CREATE_TRACE_NAME.toString()).setClientStartTimeUs(appStartTime.getMicros()).setDurationUs(appStartTime.getDurationMicros(this.mOnCreateTime)).build());
            TraceMetric.Builder builderNewBuilder = TraceMetric.newBuilder();
            builderNewBuilder.setName(Constants.TraceNames.ON_START_TRACE_NAME.toString()).setClientStartTimeUs(this.mOnCreateTime.getMicros()).setDurationUs(this.mOnCreateTime.getDurationMicros(this.mOnStartTime));
            arrayList.add(builderNewBuilder.build());
            TraceMetric.Builder builderNewBuilder2 = TraceMetric.newBuilder();
            builderNewBuilder2.setName(Constants.TraceNames.ON_RESUME_TRACE_NAME.toString()).setClientStartTimeUs(this.mOnStartTime.getMicros()).setDurationUs(this.mOnStartTime.getDurationMicros(this.mOnResumeTime));
            arrayList.add(builderNewBuilder2.build());
            durationUs.addAllSubtraces(arrayList).addPerfSessions(SessionManager.getInstance().perfSession().build());
            this.transportManager.log((TraceMetric) durationUs.build(), ApplicationProcessState.FOREGROUND_BACKGROUND);
            if (this.mRegistered) {
                unregisterActivityLifecycleCallbacks();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        if (!this.mIsStartFromBackground && this.mOnStartTime == null && !this.mTooLateToInitUI) {
            this.mOnStartTime = this.mClock.getTime();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(Activity activity) {
    }

    public synchronized void registerActivityLifecycleCallbacks(@NonNull Context context) {
        if (this.mRegistered) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
            this.mRegistered = true;
            this.mAppContext = applicationContext;
        }
    }

    @VisibleForTesting
    public void setIsStartFromBackground() {
        this.mIsStartFromBackground = true;
    }

    public synchronized void unregisterActivityLifecycleCallbacks() {
        if (this.mRegistered) {
            ((Application) this.mAppContext).unregisterActivityLifecycleCallbacks(this);
            this.mRegistered = false;
        }
    }

    public static AppStartTrace getInstance(TransportManager transportManager, Clock clock) {
        if (sInstance == null) {
            synchronized (AppStartTrace.class) {
                if (sInstance == null) {
                    sInstance = new AppStartTrace(transportManager, clock);
                }
            }
        }
        return sInstance;
    }
}

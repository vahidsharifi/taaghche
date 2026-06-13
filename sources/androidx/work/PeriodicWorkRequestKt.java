package androidx.work;

import androidx.annotation.RequiresApi;
import androidx.work.PeriodicWorkRequest;
import defpackage.kb;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class PeriodicWorkRequestKt {
    public static final /* synthetic */ <W extends ListenableWorker> PeriodicWorkRequest.Builder PeriodicWorkRequestBuilder(long j, TimeUnit timeUnit) {
        kb.f(timeUnit, "repeatIntervalTimeUnit");
        kb.j();
        throw null;
    }

    @RequiresApi(26)
    public static final /* synthetic */ <W extends ListenableWorker> PeriodicWorkRequest.Builder PeriodicWorkRequestBuilder(Duration duration) {
        kb.f(duration, "repeatInterval");
        kb.j();
        throw null;
    }

    public static final /* synthetic */ <W extends ListenableWorker> PeriodicWorkRequest.Builder PeriodicWorkRequestBuilder(long j, TimeUnit timeUnit, long j2, TimeUnit timeUnit2) {
        kb.f(timeUnit, "repeatIntervalTimeUnit");
        kb.f(timeUnit2, "flexTimeIntervalUnit");
        kb.j();
        throw null;
    }

    @RequiresApi(26)
    public static final /* synthetic */ <W extends ListenableWorker> PeriodicWorkRequest.Builder PeriodicWorkRequestBuilder(Duration duration, Duration duration2) {
        kb.f(duration, "repeatInterval");
        kb.f(duration2, "flexTimeInterval");
        kb.j();
        throw null;
    }
}

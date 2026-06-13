package defpackage;

import android.app.PendingIntent;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.internal.location.zzam;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.location.ActivityRecognitionClient;
import com.google.android.gms.location.SleepSegmentRequest;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
public final class vt4 implements RemoteCall {
    public final Object a;
    public final Object b;
    public final Object c;

    public /* synthetic */ vt4(ActivityRecognitionClient activityRecognitionClient, PendingIntent pendingIntent, SleepSegmentRequest sleepSegmentRequest) {
        this.a = activityRecognitionClient;
        this.b = pendingIntent;
        this.c = sleepSegmentRequest;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        ((zzam) ((zzaz) obj).getService()).zzv((PendingIntent) this.b, (SleepSegmentRequest) this.c, new jl4((TaskCompletionSource) obj2));
    }
}

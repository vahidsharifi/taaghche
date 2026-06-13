package defpackage;

import android.app.PendingIntent;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class bn1 implements RemoteCall {
    public Object a;
    public Object b;

    public bn1(int i) {
        if (i != 1) {
            this.a = new HashMap();
            this.b = new HashMap();
        }
    }

    public /* synthetic */ bn1(ActivityTransitionRequest activityTransitionRequest, PendingIntent pendingIntent) {
        this.a = activityTransitionRequest;
        this.b = pendingIntent;
    }

    public final Map a(boolean z) {
        return (Map) (z ? this.b : this.a);
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        ((zzaz) obj).zzr((ActivityTransitionRequest) this.a, (PendingIntent) this.b, new um4((TaskCompletionSource) obj2));
    }
}

package defpackage;

import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultCallerKt;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;
import defpackage.dg1;
import io.realm.l;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k2 implements ActivityResultCallback, ListenerSet.Event, dg1.d, l.a, l.a.InterfaceC0144a {
    public final /* synthetic */ Object a;

    public /* synthetic */ k2(Object obj) {
        this.a = obj;
    }

    @Override // dg1.d
    public final void c(int i) {
        ((es1) this.a).t0.c(i);
    }

    @Override // io.realm.l.a
    public final void e(l lVar) {
        qs1 qs1Var = (qs1) this.a;
        int i = he0.f;
        lVar.k0(qs1Var);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onDrmKeysRemoved((AnalyticsListener.EventTime) this.a);
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public final void onActivityResult(Object obj) {
        ActivityResultCallerKt.m1registerForActivityResult$lambda0((y31) this.a, obj);
    }

    @Override // io.realm.l.a.InterfaceC0144a
    public final void onError(Throwable th) {
        l lVar = (l) this.a;
        int i = he0.f;
        lVar.close();
    }
}

package defpackage;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;
import defpackage.lm3;
import io.realm.l;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vf0 implements ListenerSet.Event, lm3.a, l.a.InterfaceC0144a {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vf0(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onVideoCodecError((AnalyticsListener.EventTime) this.a, (Exception) this.b);
    }

    @Override // io.realm.l.a.InterfaceC0144a
    public final void onError(Throwable th) {
        l lVar = (l) this.a;
        Runnable runnable = (Runnable) this.b;
        int i = he0.f;
        lVar.close();
        if (runnable != null) {
            runnable.run();
        }
    }
}

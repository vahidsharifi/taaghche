package defpackage;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;
import io.realm.l;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bg0 implements ListenerSet.Event, l.a.b {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bg0(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onAudioDecoderReleased((AnalyticsListener.EventTime) this.a, (String) this.b);
    }

    @Override // io.realm.l.a.b
    public final void m() {
        l lVar = (l) this.a;
        Runnable runnable = (Runnable) this.b;
        int i = he0.f;
        lVar.close();
        if (runnable != null) {
            runnable.run();
        }
    }
}

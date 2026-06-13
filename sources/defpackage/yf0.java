package defpackage;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.util.ListenerSet;
import io.realm.l;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yf0 implements ListenerSet.Event, l.a.InterfaceC0144a {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yf0(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                DefaultAnalyticsCollector.lambda$onVideoEnabled$13((AnalyticsListener.EventTime) this.b, (DecoderCounters) this.c, (AnalyticsListener) obj);
                break;
            default:
                ((AnalyticsListener) obj).onDrmSessionManagerError((AnalyticsListener.EventTime) this.b, (Exception) this.c);
                break;
        }
    }

    @Override // io.realm.l.a.InterfaceC0144a
    public final void onError(Throwable th) {
        l lVar = (l) this.b;
        Runnable runnable = (Runnable) this.c;
        int i = he0.f;
        lVar.close();
        if (runnable != null) {
            runnable.run();
        }
    }
}

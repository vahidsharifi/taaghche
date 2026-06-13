package defpackage;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ig0 implements ListenerSet.Event {
    public final /* synthetic */ int a;
    public final /* synthetic */ AnalyticsListener.EventTime b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ ig0(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        this.a = i;
        this.b = eventTime;
        this.c = z;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                ((AnalyticsListener) obj).onShuffleModeChanged(this.b, this.c);
                break;
            default:
                DefaultAnalyticsCollector.lambda$onIsLoadingChanged$33(this.b, this.c, (AnalyticsListener) obj);
                break;
        }
    }
}

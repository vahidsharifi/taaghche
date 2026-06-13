package defpackage;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uf0 implements ListenerSet.Event {
    public final /* synthetic */ int a;
    public final /* synthetic */ AnalyticsListener.EventTime b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uf0(AnalyticsListener.EventTime eventTime, Object obj, int i) {
        this.a = i;
        this.b = eventTime;
        this.c = obj;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                ((AnalyticsListener) obj).onMetadata(this.b, (Metadata) this.c);
                break;
            default:
                ((AnalyticsListener) obj).onUpstreamDiscarded(this.b, (MediaLoadData) this.c);
                break;
        }
    }
}

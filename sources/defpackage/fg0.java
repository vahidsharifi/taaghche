package defpackage;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fg0 implements ListenerSet.Event {
    public final /* synthetic */ int a;
    public final /* synthetic */ AnalyticsListener.EventTime b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fg0(AnalyticsListener.EventTime eventTime, Object obj, Object obj2, int i) {
        this.a = i;
        this.b = eventTime;
        this.c = obj;
        this.d = obj2;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                ((AnalyticsListener) obj).onTracksChanged(this.b, (TrackGroupArray) this.c, (TrackSelectionArray) this.d);
                break;
            default:
                DefaultAnalyticsCollector.lambda$onVideoInputFormatChanged$15(this.b, (Format) this.c, (DecoderReuseEvaluation) this.d, (AnalyticsListener) obj);
                break;
        }
    }
}

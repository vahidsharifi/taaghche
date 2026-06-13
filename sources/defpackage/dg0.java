package defpackage;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.exoplayer2.video.VideoSize;
import io.realm.l;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dg0 implements ListenerSet.Event, l.a {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dg0(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // io.realm.l.a
    public final void e(l lVar) {
        d92 d92Var = (d92) this.b;
        boolean[] zArr = (boolean[]) this.c;
        int i = he0.f;
        if (d92Var.getId() <= 0) {
            zArr[0] = true;
            d92Var.setId(as2.increment(lVar.m0(d92.class).u()));
        }
        lVar.k0(d92Var);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                ((AnalyticsListener) obj).onTrackSelectionParametersChanged((AnalyticsListener.EventTime) this.b, (TrackSelectionParameters) this.c);
                break;
            case 1:
                DefaultAnalyticsCollector.lambda$onVideoSizeChanged$57((AnalyticsListener.EventTime) this.b, (VideoSize) this.c, (AnalyticsListener) obj);
                break;
            default:
                DefaultAnalyticsCollector.lambda$onAudioDisabled$9((AnalyticsListener.EventTime) this.b, (DecoderCounters) this.c, (AnalyticsListener) obj);
                break;
        }
    }
}

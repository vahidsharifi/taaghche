package defpackage;

import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.util.ListenerSet;
import io.realm.l;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xf0 implements ListenerSet.Event, DefaultTrackSelector.TrackInfo.Factory, l.a.InterfaceC0144a {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xf0(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TrackInfo.Factory
    public final List create(int i, TrackGroup trackGroup, int[] iArr) {
        return DefaultTrackSelector.lambda$selectVideoTrack$2((DefaultTrackSelector.Parameters) this.b, (int[]) this.c, i, trackGroup, iArr);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                ((AnalyticsListener) obj).onPlayerError((AnalyticsListener.EventTime) this.b, (PlaybackException) this.c);
                break;
            case 1:
                DefaultAnalyticsCollector.lambda$onVideoDisabled$18((AnalyticsListener.EventTime) this.b, (DecoderCounters) this.c, (AnalyticsListener) obj);
                break;
            default:
                ((AnalyticsListener) obj).onCues((AnalyticsListener.EventTime) this.b, (List) this.c);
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

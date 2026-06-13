package defpackage;

import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ye0 implements ListenerSet.Event {
    public final /* synthetic */ int a;
    public final /* synthetic */ AnalyticsListener.EventTime b;
    public final /* synthetic */ MediaMetadata c;

    public /* synthetic */ ye0(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata, int i) {
        this.a = i;
        this.b = eventTime;
        this.c = mediaMetadata;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                ((AnalyticsListener) obj).onMediaMetadataChanged(this.b, this.c);
                break;
            default:
                ((AnalyticsListener) obj).onPlaylistMetadataChanged(this.b, this.c);
                break;
        }
    }
}

package defpackage;

import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jf0 implements ListenerSet.Event {
    public final /* synthetic */ int a;
    public final /* synthetic */ AnalyticsListener.EventTime b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jf0(AnalyticsListener.EventTime eventTime, Object obj, int i) {
        this.a = i;
        this.b = eventTime;
        this.c = obj;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                ((AnalyticsListener) obj).onDeviceInfoChanged(this.b, (DeviceInfo) this.c);
                break;
            default:
                DefaultAnalyticsCollector.lambda$onAudioEnabled$3(this.b, (DecoderCounters) this.c, (AnalyticsListener) obj);
                break;
        }
    }
}

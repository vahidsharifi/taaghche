package defpackage;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j6 implements dc2, ListenerSet.Event {
    public final /* synthetic */ Object a;

    public /* synthetic */ j6(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.dc2
    public final void c() {
        vt3 vt3Var = (vt3) this.a;
        float alpha = vt3Var.a.getAlpha();
        vt3Var.setFloatValues(alpha, 0.0f);
        vt3Var.setDuration((long) (alpha * 200.0f));
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onDrmKeysRestored((AnalyticsListener.EventTime) this.a);
    }
}

package defpackage;

import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.util.Clock;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nv0 implements v41, r80 {
    public static final /* synthetic */ nv0 a = new nv0();
    public static final /* synthetic */ nv0 b = new nv0();

    @Override // defpackage.r80
    public void accept(Object obj) {
        ((Throwable) obj).printStackTrace();
    }

    @Override // defpackage.v41
    public Object apply(Object obj) {
        return new DefaultAnalyticsCollector((Clock) obj);
    }
}

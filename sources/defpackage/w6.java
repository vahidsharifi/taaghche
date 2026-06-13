package defpackage;

import android.animation.Animator;
import android.content.Context;
import android.os.Bundle;
import android.view.animation.DecelerateInterpolator;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.FlagSet;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import defpackage.q6;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w6 implements q6.e, ListenerSet.IterationFinishedEvent, Bundleable.Creator, LibraryVersionComponent.VersionExtractor {
    public static final /* synthetic */ w6 b = new w6(0);
    public static final /* synthetic */ w6 c = new w6(1);
    public static final /* synthetic */ w6 d = new w6(2);
    public static final /* synthetic */ w6 e = new w6(3);
    public static final /* synthetic */ w6 f = new w6(4);
    public final /* synthetic */ int a;

    public /* synthetic */ w6(int i) {
        this.a = i;
    }

    @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
    public final String extract(Object obj) {
        return FirebaseCommonRegistrar.lambda$getComponents$3((Context) obj);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.a) {
            case 2:
                return Cue.fromBundle(bundle);
            default:
                return VideoSize.lambda$static$0(bundle);
        }
    }

    @Override // q6.e
    public final Animator getAnimator() {
        final vt3 vt3Var = new vt3();
        vt3Var.setInterpolator(new DecelerateInterpolator());
        vt3Var.b = new dc2() { // from class: x5
            @Override // defpackage.dc2
            public final void c() {
                vt3 vt3Var2 = vt3Var;
                float alpha = vt3Var2.a.getAlpha();
                vt3Var2.setFloatValues(alpha, 0.0f);
                vt3Var2.setDuration((long) (alpha * 200.0f));
            }
        };
        vt3Var.addUpdateListener(new y5(vt3Var, 0));
        return vt3Var;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.IterationFinishedEvent
    public final void invoke(Object obj, FlagSet flagSet) {
        DefaultAnalyticsCollector.lambda$new$0((AnalyticsListener) obj, flagSet);
    }
}

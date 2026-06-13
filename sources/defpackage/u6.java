package defpackage;

import android.animation.Animator;
import android.net.Uri;
import android.os.Bundle;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.amr.AmrExtractor;
import com.google.android.exoplayer2.trackselection.TrackSelectionOverrides;
import defpackage.or2;
import defpackage.q6;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u6 implements q6.e, Bundleable.Creator, ExtractorsFactory, or2.c, r80 {
    public static final /* synthetic */ u6 b = new u6(0);
    public static final /* synthetic */ u6 c = new u6(1);
    public static final /* synthetic */ u6 d = new u6(2);
    public static final /* synthetic */ u6 e = new u6(3);
    public static final /* synthetic */ u6 f = new u6(4);
    public static final /* synthetic */ u6 g = new u6(0);
    public static final /* synthetic */ u6 h = new u6(1);
    public final /* synthetic */ int a;

    public /* synthetic */ u6(int i) {
        this.a = i;
    }

    @Override // or2.c
    public void a(yo0 yo0Var) {
        yo0Var.y(jp.COL_DOWNLOAD_DATE, yo0Var.g());
    }

    @Override // defpackage.r80
    public void accept(Object obj) {
        switch (this.a) {
            case 0:
                Throwable th = (Throwable) obj;
                pa.d(th);
                pa.i(th);
                break;
            default:
                break;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public Extractor[] createExtractors() {
        return AmrExtractor.lambda$static$0();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        return tw0.a(this, uri, map);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        switch (this.a) {
            case 1:
                return PlaybackParameters.lambda$static$0(bundle);
            default:
                return TrackSelectionOverrides.lambda$static$0(bundle);
        }
    }

    @Override // q6.e
    public Animator getAnimator() {
        vt3 vt3Var = new vt3();
        vt3Var.setInterpolator(new LinearOutSlowInInterpolator());
        vt3Var.b = new hu1(vt3Var);
        vt3Var.addUpdateListener(new n6(vt3Var, 0));
        return vt3Var;
    }
}

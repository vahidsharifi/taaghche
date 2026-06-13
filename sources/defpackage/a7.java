package defpackage;

import android.animation.Animator;
import android.net.Uri;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.ts.Ac3Extractor;
import defpackage.q6;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a7 implements q6.e, s80, ExtractorsFactory {
    public static final /* synthetic */ a7 b = new a7(0);
    public static final /* synthetic */ a7 c = new a7(3);
    public final /* synthetic */ int a;

    public /* synthetic */ a7(int i) {
        this.a = i;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return Ac3Extractor.lambda$static$0();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        return tw0.a(this, uri, map);
    }

    @Override // q6.e
    public final Animator getAnimator() {
        vt3 vt3Var = new vt3();
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        vt3Var.setInterpolator(accelerateDecelerateInterpolator);
        vt3Var.b = new g6(vt3Var);
        vt3Var.addUpdateListener(new o6(vt3Var, accelerateDecelerateInterpolator));
        return vt3Var;
    }
}

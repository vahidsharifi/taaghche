package defpackage;

import android.animation.Animator;
import android.net.Uri;
import android.os.Bundle;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.Track;
import defpackage.q6;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t6 implements q6.e, Bundleable.Creator, ExtractorsFactory, v41, r80 {
    public static final /* synthetic */ t6 a = new t6();
    public static final /* synthetic */ t6 b = new t6();
    public static final /* synthetic */ t6 c = new t6();
    public static final /* synthetic */ int[] d = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18};
    public static final /* synthetic */ t6 e = new t6();
    public static final /* synthetic */ t6 f = new t6();

    public static /* synthetic */ boolean a(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    public static /* synthetic */ int b(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] c(int i) {
        int[] iArr = new int[i];
        System.arraycopy(d, 0, iArr, 0, i);
        return iArr;
    }

    @Override // defpackage.r80
    public void accept(Object obj) {
        ((Throwable) obj).printStackTrace();
    }

    @Override // defpackage.v41
    public Object apply(Object obj) {
        return Mp4Extractor.lambda$processMoovAtom$1((Track) obj);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public Extractor[] createExtractors() {
        return tw0.b();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        return tw0.a(this, uri, map);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        return new PlaybackException(bundle);
    }

    @Override // q6.e
    public Animator getAnimator() {
        vt3 vt3Var = new vt3();
        vt3Var.setInterpolator(new FastOutLinearInInterpolator());
        vt3Var.b = new j6(vt3Var);
        vt3Var.addUpdateListener(new a6(vt3Var, 0));
        return vt3Var;
    }
}

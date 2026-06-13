package defpackage;

import android.animation.Animator;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import carbon.widget.a;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import defpackage.q6;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c7 implements q6.e, dm1, sz2, s80, Bundleable.Creator, ExtractorsFactory {
    public static final /* synthetic */ c7 b = new c7(0);
    public static final /* synthetic */ c7 c = new c7(1);
    public static final /* synthetic */ c7 d = new c7(2);
    public static final /* synthetic */ c7 e = new c7(4);
    public static final /* synthetic */ c7 f = new c7(5);
    public static final /* synthetic */ c7 g = new c7(6);
    public final /* synthetic */ int a;

    public /* synthetic */ c7(int i) {
        this.a = i;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return TsExtractor.lambda$static$0();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        return tw0.a(this, uri, map);
    }

    @Override // defpackage.sz2
    public final a70 d(ViewGroup viewGroup) {
        return new a.C0058a(viewGroup);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.a) {
            case 4:
                return ExoPlaybackException.a(bundle);
            default:
                return MediaItem.ClippingConfiguration.lambda$static$0(bundle);
        }
    }

    @Override // q6.e
    public final Animator getAnimator() {
        q6.f[] fVarArr = q6.f.c;
        return null;
    }
}

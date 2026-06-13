package defpackage;

import android.animation.Animator;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.TracksInfo;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.ogg.OggExtractor;
import defpackage.q6;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x6 implements q6.e, s80, sz2, Bundleable.Creator, ExtractorsFactory {
    public static final /* synthetic */ x6 b = new x6(0);
    public static final /* synthetic */ x6 c = new x6(2);
    public static final /* synthetic */ x6 d = new x6(5);
    public static final /* synthetic */ x6 e = new x6(6);
    public final /* synthetic */ int a;

    public /* synthetic */ x6(int i) {
        this.a = i;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return OggExtractor.lambda$static$0();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        return tw0.a(this, uri, map);
    }

    @Override // defpackage.sz2
    public final a70 d(ViewGroup viewGroup) {
        return new sz0(viewGroup);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        return TracksInfo.TrackGroupInfo.lambda$static$0(bundle);
    }

    @Override // q6.e
    public final Animator getAnimator() {
        q6.f[] fVarArr = q6.f.c;
        return null;
    }
}

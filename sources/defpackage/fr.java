package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.StarRating;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.util.Consumer;
import defpackage.or2;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fr implements sz2, Bundleable.Creator, Consumer, ExtractorsFactory, or2.c {
    public static final /* synthetic */ fr b = new fr(0);
    public static final /* synthetic */ fr c = new fr(1);
    public static final /* synthetic */ fr d = new fr(2);
    public static final /* synthetic */ fr e = new fr(3);
    public static final /* synthetic */ fr f = new fr(4);
    public static final /* synthetic */ fr g = new fr(5);
    public final /* synthetic */ int a;

    public /* synthetic */ fr(int i) {
        this.a = i;
    }

    @Override // or2.c
    public final void a(yo0 yo0Var) {
        yo0Var.I("state", 2L);
    }

    @Override // com.google.android.exoplayer2.util.Consumer
    public final void accept(Object obj) {
        ((DrmSessionEventListener.EventDispatcher) obj).drmKeysLoaded();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return MatroskaExtractor.lambda$static$0();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        return tw0.a(this, uri, map);
    }

    @Override // defpackage.sz2
    public final a70 d(ViewGroup viewGroup) {
        return new jr(viewGroup);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.a) {
            case 1:
                return StarRating.fromBundle(bundle);
            default:
                return TrackGroupArray.lambda$static$0(bundle);
        }
    }
}

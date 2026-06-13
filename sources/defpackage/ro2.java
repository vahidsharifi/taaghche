package defpackage;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Rating;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.flv.FlvExtractor;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.util.Consumer;
import defpackage.or2;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ro2 implements Bundleable.Creator, Consumer, ExtractorsFactory, or2.c {
    public static final /* synthetic */ ro2 b = new ro2(0);
    public static final /* synthetic */ ro2 c = new ro2(1);
    public static final /* synthetic */ ro2 d = new ro2(2);
    public static final /* synthetic */ ro2 e = new ro2(3);
    public static final /* synthetic */ ro2 f = new ro2(4);
    public final /* synthetic */ int a;

    public /* synthetic */ ro2(int i) {
        this.a = i;
    }

    @Override // or2.c
    public final void a(yo0 yo0Var) {
        yo0Var.I(zn.COL_DURATION, 0L);
        yo0Var.E(zn.COL_SEQUENCE_NO, 0);
        yo0Var.N("title", "");
        yo0Var.N(zn.COL_LINK, "");
    }

    @Override // com.google.android.exoplayer2.util.Consumer
    public final void accept(Object obj) {
        ((DrmSessionEventListener.EventDispatcher) obj).drmKeysRemoved();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return FlvExtractor.lambda$static$0();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        return tw0.a(this, uri, map);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.a) {
            case 0:
                return Rating.fromBundle(bundle);
            default:
                return TrackGroup.lambda$static$0(bundle);
        }
    }
}

package defpackage;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.flac.FlacExtractor;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.CacheKeyFactory;
import defpackage.or2;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xg2 implements Bundleable.Creator, ExtractorsFactory, CacheKeyFactory, or2.c {
    public static final /* synthetic */ xg2 b = new xg2(0);
    public static final /* synthetic */ xg2 c = new xg2(1);
    public static final /* synthetic */ xg2 d = new xg2(2);
    public static final /* synthetic */ xg2 e = new xg2(3);
    public static final /* synthetic */ xg2 f = new xg2(4);
    public final /* synthetic */ int a;

    public /* synthetic */ xg2(int i) {
        this.a = i;
    }

    @Override // or2.c
    public final void a(yo0 yo0Var) {
        yo0Var.N("type", "Text");
        yo0Var.E(jp.COL_LAST_AUDIO_FILE_INDEX, 0);
        yo0Var.E(jp.COL_LAST_AUDIO_FILE_POSITION, 0);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.CacheKeyFactory
    public final String buildCacheKey(DataSpec dataSpec) {
        return tt.a(dataSpec);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return FlacExtractor.lambda$static$0();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        return tw0.a(this, uri, map);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.a) {
            case 0:
                return Player.PositionInfo.fromBundle(bundle);
            default:
                return TrackSelectionParameters.lambda$static$0(bundle);
        }
    }
}

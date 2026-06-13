package defpackage;

import android.animation.Animator;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import carbon.widget.DropDown;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.HeartRating;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.ts.AdtsExtractor;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.exoplayer2.source.chunk.MediaParserChunkExtractor;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import defpackage.q6;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e7 implements q6.e, DropDown.f, s80, sz2, Bundleable.Creator, ExtractorsFactory, ChunkExtractor.Factory {
    public static final /* synthetic */ e7 b = new e7(0);
    public static final /* synthetic */ e7 c = new e7(1);
    public static final /* synthetic */ e7 d = new e7(3);
    public static final /* synthetic */ e7 e = new e7(5);
    public static final /* synthetic */ e7 f = new e7(6);
    public static final /* synthetic */ e7 g = new e7(7);
    public static final /* synthetic */ e7 h = new e7(8);
    public static final /* synthetic */ e7 i = new e7(9);
    public final /* synthetic */ int a;

    public /* synthetic */ e7(int i2) {
        this.a = i2;
    }

    @Override // carbon.widget.DropDown.f
    public final Object a(String str) {
        int i2 = DropDown.H0;
        return str;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return AdtsExtractor.lambda$static$0();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        return tw0.a(this, uri, map);
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor.Factory
    public final ChunkExtractor createProgressiveMediaExtractor(int i2, Format format, boolean z, List list, TrackOutput trackOutput, PlayerId playerId) {
        return MediaParserChunkExtractor.lambda$static$0(i2, format, z, list, trackOutput, playerId);
    }

    @Override // defpackage.sz2
    public final a70 d(ViewGroup viewGroup) {
        return new xd2(viewGroup);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.a) {
            case 5:
                return HeartRating.fromBundle(bundle);
            case 6:
                return AudioAttributes.lambda$static$0(bundle);
            default:
                return DefaultTrackSelector.Parameters.lambda$static$0(bundle);
        }
    }

    @Override // q6.e
    public final Animator getAnimator() {
        vt3 vt3Var = new vt3();
        vt3Var.setInterpolator(new LinearOutSlowInInterpolator());
        vt3Var.b = new k6(vt3Var);
        vt3Var.addUpdateListener(new dv(vt3Var, 1));
        return vt3Var;
    }
}

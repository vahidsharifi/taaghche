package defpackage;

import android.animation.Animator;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import carbon.widget.RecyclerView;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.ts.Ac4Extractor;
import com.google.android.exoplayer2.source.MediaParserExtractorAdapter;
import com.google.android.exoplayer2.source.ProgressiveMediaExtractor;
import com.google.android.exoplayer2.source.chunk.BundledChunkExtractor;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.measurement.internal.zzfs;
import defpackage.cm0;
import defpackage.q6;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s6 implements q6.e, s80, sz2, cm0.a, Bundleable.Creator, ExtractorsFactory, ProgressiveMediaExtractor.Factory, ChunkExtractor.Factory, r80 {
    public static final /* synthetic */ s6 a = new s6();
    public static final /* synthetic */ s6 b = new s6();
    public static final /* synthetic */ s6 c = new s6();
    public static final /* synthetic */ s6 d = new s6();
    public static final /* synthetic */ s6 e = new s6();
    public static final /* synthetic */ s6 f = new s6();
    public static final /* synthetic */ s6 g = new s6();
    public static final /* synthetic */ s6 h = new s6();

    public static IObjectWrapper a(Parcel parcel) {
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
        parcel.recycle();
        return iObjectWrapperAsInterface;
    }

    public static /* synthetic */ void c(int i, String str) {
        if (i != 0) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(kb.i(str));
        kb.k(nullPointerException, kb.class.getName());
        throw nullPointerException;
    }

    public static void e(zzfs zzfsVar, String str) {
        zzfsVar.zzay().zzd().zza(str);
    }

    public static /* synthetic */ String f(int i) {
        return i == 1 ? "ARRAY" : i == 2 ? "LIST" : "null";
    }

    @Override // defpackage.r80
    public void accept(Object obj) {
        Throwable th = (Throwable) obj;
        pa.d(th);
        pa.i(th);
    }

    @Override // cm0.a
    public boolean b(int i) {
        int[] iArr = RecyclerView.W;
        return i > 0;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public Extractor[] createExtractors() {
        return Ac4Extractor.lambda$static$0();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        return tw0.a(this, uri, map);
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor.Factory
    public ProgressiveMediaExtractor createProgressiveMediaExtractor(PlayerId playerId) {
        return new MediaParserExtractorAdapter(playerId);
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor.Factory
    public ChunkExtractor createProgressiveMediaExtractor(int i, Format format, boolean z, List list, TrackOutput trackOutput, PlayerId playerId) {
        return BundledChunkExtractor.lambda$static$0(i, format, z, list, trackOutput, playerId);
    }

    @Override // defpackage.sz2
    public a70 d(ViewGroup viewGroup) {
        return new z72(viewGroup);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        return Format.fromBundle(bundle);
    }

    @Override // q6.e
    public Animator getAnimator() {
        vt3 vt3Var = new vt3();
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        vt3Var.setInterpolator(accelerateDecelerateInterpolator);
        vt3Var.b = new h6(vt3Var);
        vt3Var.addUpdateListener(new p6(vt3Var, accelerateDecelerateInterpolator));
        return vt3Var;
    }
}

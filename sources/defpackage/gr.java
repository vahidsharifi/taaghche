package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import defpackage.hy2;
import defpackage.or2;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gr implements sz2, ExtractorsFactory, Id3Decoder.FramePredicate, Bundleable.Creator, or2.c {
    public static final /* synthetic */ gr a = new gr();
    public static final /* synthetic */ gr b = new gr();
    public static final /* synthetic */ gr c = new gr();
    public static final /* synthetic */ gr d = new gr();
    public static final /* synthetic */ gr e = new gr();

    public static hy2 b(hy2.b bVar, a81 a81Var, qb2 qb2Var) {
        bVar.b(a81Var);
        bVar.e(qb2Var);
        return bVar.d();
    }

    public static /* synthetic */ String c(int i) {
        return i == 1 ? "MAIN" : i == 2 ? "CATEGORY" : i == 3 ? "PROFILE" : i == 4 ? "STORE" : i == 5 ? "LOGIN" : i == 6 ? "LOGOUT" : i == 7 ? "SMART_LOGIN" : i == 8 ? "UPDATE_READING_DESK" : "null";
    }

    @Override // or2.c
    public void a(yo0 yo0Var) {
        yo0Var.E("accountId", yo0Var.j(Cdo.COL_ACCOUNT).h("id"));
        yo0Var.E("bookId", yo0Var.j("book").h("id"));
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public Extractor[] createExtractors() {
        return Mp3Extractor.lambda$static$0();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        return tw0.a(this, uri, map);
    }

    @Override // defpackage.sz2
    public a70 d(ViewGroup viewGroup) {
        return new ar(viewGroup);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate
    public boolean evaluate(int i, int i2, int i3, int i4, int i5) {
        return Id3Decoder.lambda$static$0(i, i2, i3, i4, i5);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        return AdPlaybackState.fromBundle(bundle);
    }
}

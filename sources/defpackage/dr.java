package defpackage;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.ThumbRating;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dr implements sz2, Bundleable.Creator, Id3Decoder.FramePredicate, i41 {
    public static final /* synthetic */ dr b = new dr(0);
    public static final /* synthetic */ dr c = new dr(1);
    public static final /* synthetic */ dr d = new dr(2);
    public static final /* synthetic */ dr e = new dr(3);
    public static final /* synthetic */ dr f = new dr(4);
    public final /* synthetic */ int a;

    public /* synthetic */ dr(int i) {
        this.a = i;
    }

    @Override // defpackage.i41
    public final Object apply(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        int i = o33.B;
        kb.f(charSequence, IconCompat.EXTRA_OBJ);
        return charSequence.toString();
    }

    @Override // defpackage.sz2
    public final a70 d(ViewGroup viewGroup) {
        return new xd2(viewGroup);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate
    public final boolean evaluate(int i, int i2, int i3, int i4, int i5) {
        return Mp3Extractor.lambda$static$1(i, i2, i3, i4, i5);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.a) {
            case 1:
                return ThumbRating.fromBundle(bundle);
            default:
                return AdPlaybackState.AdGroup.fromBundle(bundle);
        }
    }
}

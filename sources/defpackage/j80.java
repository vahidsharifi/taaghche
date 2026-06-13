package defpackage;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j80 implements s80, Bundleable.Creator, ExtractorsFactory {
    public static final /* synthetic */ j80 b = new j80(0);
    public static final /* synthetic */ j80 c = new j80(1);
    public static final /* synthetic */ j80 d = new j80(2);
    public static final /* synthetic */ j80 e = new j80(3);
    public static final /* synthetic */ j80 f = new j80(4);
    public final /* synthetic */ int a;

    public /* synthetic */ j80(int i) {
        this.a = i;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
    public final void a(Object obj) {
        switch (this.a) {
        }
        ((dl) obj).getClass();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return Mp4Extractor.lambda$static$0();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        return tw0.a(this, uri, map);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        return Timeline.Window.fromBundle(bundle);
    }
}

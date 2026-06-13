package defpackage;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import defpackage.ug0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x12 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ x12(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((MediaSourceEventListener.EventDispatcher) this.b).lambda$downstreamFormatChanged$5((MediaSourceEventListener) this.c, (MediaLoadData) this.d);
                break;
            case 1:
                ((VideoRendererEventListener.EventDispatcher) this.b).lambda$inputFormatChanged$2((Format) this.c, (DecoderReuseEvaluation) this.d);
                break;
            default:
                ug0.a.C0192a c0192a = (ug0.a.C0192a) this.b;
                hu huVar = (hu) this.c;
                ox2 ox2Var = (ox2) this.d;
                if (!ug0.a.this.b.g()) {
                    huVar.a(ug0.a.this, ox2Var);
                } else {
                    huVar.b(ug0.a.this, new IOException("Canceled"));
                }
                break;
        }
    }
}

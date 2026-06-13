package defpackage;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import defpackage.ug0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class sf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sf(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((AudioRendererEventListener.EventDispatcher) this.b).lambda$inputFormatChanged$2((Format) this.c, (DecoderReuseEvaluation) this.d);
                break;
            default:
                ug0.a.C0192a c0192a = (ug0.a.C0192a) this.b;
                ((hu) this.c).b(ug0.a.this, (Throwable) this.d);
                break;
        }
    }
}

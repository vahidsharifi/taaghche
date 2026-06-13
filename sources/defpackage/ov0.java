package defpackage;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.RenderersFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ov0 implements sh3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ov0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.sh3
    public final Object get() {
        switch (this.a) {
            case 0:
                return ExoPlayer.Builder.lambda$new$8((RenderersFactory) this.b);
            default:
                return Boolean.valueOf(((AtomicBoolean) this.b).get());
        }
    }
}

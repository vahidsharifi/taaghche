package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import defpackage.sh3;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i0 implements sh3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.sh3
    public final Object get() {
        switch (this.a) {
            case 0:
                return ((ExoPlayerImplInternal) this.b).lambda$release$0();
            default:
                return ExoPlayer.Builder.lambda$new$2((RenderersFactory) this.b);
        }
    }
}

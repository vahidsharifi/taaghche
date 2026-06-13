package com.google.android.exoplayer2.ui;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((StyledPlayerControlViewLayoutManager) this.b).hideMainBar();
                break;
            default:
                ((PlayerControlView) this.b).updateProgress();
                break;
        }
    }
}

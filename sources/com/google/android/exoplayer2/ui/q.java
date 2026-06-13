package com.google.android.exoplayer2.ui;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((StyledPlayerControlViewLayoutManager) this.b).hideAllBars();
                break;
            default:
                ((DefaultTimeBar) this.b).lambda$new$0();
                break;
        }
    }
}

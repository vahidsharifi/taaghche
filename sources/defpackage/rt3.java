package defpackage;

import ir.mservices.mybook.fragments.VideoViewFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class rt3 implements Runnable {
    public final /* synthetic */ VideoViewFragment a;

    public rt3(VideoViewFragment videoViewFragment) {
        this.a = videoViewFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.u2();
    }
}

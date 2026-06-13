package defpackage;

import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ly1 implements w31 {
    public final /* synthetic */ MainActivity a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ ly1(MainActivity mainActivity, Runnable runnable) {
        this.a = mainActivity;
        this.b = runnable;
    }

    @Override // defpackage.w31
    public final Object invoke() {
        MainActivity mainActivity = this.a;
        Runnable runnable = this.b;
        int i = MainActivity.s0;
        mainActivity.f.e(2);
        runnable.run();
        return null;
    }
}

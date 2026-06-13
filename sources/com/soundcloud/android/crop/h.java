package com.soundcloud.android.crop;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements Runnable {
    public final /* synthetic */ float a = 300.0f;
    public final /* synthetic */ long b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;
    public final /* synthetic */ g g;

    public h(g gVar, long j, float f, float f2, float f3, float f4) {
        this.g = gVar;
        this.b = j;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float fMin = Math.min(this.a, System.currentTimeMillis() - this.b);
        this.g.f((this.d * fMin) + this.c, this.e, this.f);
        if (fMin < this.a) {
            this.g.j.post(this);
        }
    }
}

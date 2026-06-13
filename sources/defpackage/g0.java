package defpackage;

import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g0 extends ko2 {
    @Override // defpackage.ko2
    public final int a() {
        return c().nextInt();
    }

    @Override // defpackage.ko2
    public final int b(int i) {
        return c().nextInt(i);
    }

    public abstract Random c();
}

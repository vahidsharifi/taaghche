package defpackage;

import defpackage.v13;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class i92 extends v13 {
    public static final l03 b = new l03("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())), false);
    public final ThreadFactory a = b;

    @Override // defpackage.v13
    public final v13.c createWorker() {
        return new j92(this.a);
    }
}

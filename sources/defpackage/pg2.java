package defpackage;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: loaded from: classes3.dex */
public final class pg2 extends g0 {
    @Override // defpackage.g0
    public final Random c() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        kb.e(threadLocalRandomCurrent, "current()");
        return threadLocalRandomCurrent;
    }
}

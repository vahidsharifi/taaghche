package defpackage;

import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public final class gx0 extends g0 {
    public final a c = new a();

    public static final class a extends ThreadLocal<Random> {
        @Override // java.lang.ThreadLocal
        public final Random initialValue() {
            return new Random();
        }
    }

    @Override // defpackage.g0
    public final Random c() {
        Random random = this.c.get();
        kb.e(random, "implStorage.get()");
        return random;
    }
}

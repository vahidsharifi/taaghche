package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class w71 extends hp3<AtomicLong> {
    public final /* synthetic */ hp3 a;

    public w71(hp3 hp3Var) {
        this.a = hp3Var;
    }

    @Override // defpackage.hp3
    public final AtomicLong a(ln1 ln1Var) {
        return new AtomicLong(((Number) this.a.a(ln1Var)).longValue());
    }

    @Override // defpackage.hp3
    public final void b(rn1 rn1Var, AtomicLong atomicLong) {
        this.a.b(rn1Var, Long.valueOf(atomicLong.get()));
    }
}

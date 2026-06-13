package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes2.dex */
public final class x71 extends hp3<AtomicLongArray> {
    public final /* synthetic */ hp3 a;

    public x71(hp3 hp3Var) {
        this.a = hp3Var;
    }

    @Override // defpackage.hp3
    public final AtomicLongArray a(ln1 ln1Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        ln1Var.a();
        while (ln1Var.N()) {
            arrayList.add(Long.valueOf(((Number) this.a.a(ln1Var)).longValue()));
        }
        ln1Var.y();
        int size = arrayList.size();
        AtomicLongArray atomicLongArray = new AtomicLongArray(size);
        for (int i = 0; i < size; i++) {
            atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
        }
        return atomicLongArray;
    }

    @Override // defpackage.hp3
    public final void b(rn1 rn1Var, AtomicLongArray atomicLongArray) throws IOException {
        AtomicLongArray atomicLongArray2 = atomicLongArray;
        rn1Var.b();
        int length = atomicLongArray2.length();
        for (int i = 0; i < length; i++) {
            this.a.b(rn1Var, Long.valueOf(atomicLongArray2.get(i)));
        }
        rn1Var.y();
    }
}

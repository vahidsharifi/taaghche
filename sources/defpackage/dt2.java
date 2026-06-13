package defpackage;

import defpackage.et2;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class dt2 extends et2.b {
    public final /* synthetic */ Field d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ hp3 f;
    public final /* synthetic */ y71 g;
    public final /* synthetic */ rp3 h;
    public final /* synthetic */ boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt2(String str, boolean z, boolean z2, Field field, boolean z3, hp3 hp3Var, y71 y71Var, rp3 rp3Var, boolean z4) {
        super(str, z, z2);
        this.d = field;
        this.e = z3;
        this.f = hp3Var;
        this.g = y71Var;
        this.h = rp3Var;
        this.i = z4;
    }

    @Override // et2.b
    public final void a(ln1 ln1Var, Object obj) throws IllegalAccessException {
        Object objA = this.f.a(ln1Var);
        if (objA == null && this.i) {
            return;
        }
        this.d.set(obj, objA);
    }

    @Override // et2.b
    public final void b(rn1 rn1Var, Object obj) throws IllegalAccessException {
        (this.e ? this.f : new jp3(this.g, this.f, this.h.b)).b(rn1Var, this.d.get(obj));
    }

    @Override // et2.b
    public final boolean c(Object obj) {
        return this.b && this.d.get(obj) != obj;
    }
}

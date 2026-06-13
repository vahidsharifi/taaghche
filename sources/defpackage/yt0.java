package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class yt0 extends ta0 {
    public static final /* synthetic */ int d = 0;
    public long a;
    public boolean b;
    public ld<ml0<?>> c;

    public final void N(boolean z) {
        long jZ = this.a - Z(z);
        this.a = jZ;
        if (jZ <= 0 && this.b) {
            shutdown();
        }
    }

    public final long Z(boolean z) {
        return z ? 4294967296L : 1L;
    }

    public final void b0(ml0<?> ml0Var) {
        ld<ml0<?>> ldVar = this.c;
        if (ldVar == null) {
            ldVar = new ld<>();
            this.c = ldVar;
        }
        Object[] objArr = ldVar.a;
        int i = ldVar.c;
        objArr[i] = ml0Var;
        int length = (objArr.length - 1) & (i + 1);
        ldVar.c = length;
        int i2 = ldVar.b;
        if (length == i2) {
            int length2 = objArr.length;
            Object[] objArr2 = new Object[length2 << 1];
            nd.w(objArr, objArr2, 0, i2, 0, 10);
            Object[] objArr3 = ldVar.a;
            int length3 = objArr3.length;
            int i3 = ldVar.b;
            nd.w(objArr3, objArr2, length3 - i3, 0, i3, 4);
            ldVar.a = objArr2;
            ldVar.b = 0;
            ldVar.c = length2;
        }
    }

    public final void c0(boolean z) {
        this.a = Z(z) + this.a;
        if (z) {
            return;
        }
        this.b = true;
    }

    public final boolean d0() {
        return this.a >= Z(true);
    }

    public long e0() {
        return !f0() ? Long.MAX_VALUE : 0L;
    }

    public final boolean f0() {
        ld<ml0<?>> ldVar = this.c;
        if (ldVar == null) {
            return false;
        }
        int i = ldVar.b;
        Object obj = null;
        if (i != ldVar.c) {
            Object[] objArr = ldVar.a;
            Object obj2 = objArr[i];
            objArr[i] = null;
            ldVar.b = (i + 1) & (objArr.length - 1);
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type T of kotlinx.coroutines.internal.ArrayQueue");
            }
            obj = obj2;
        }
        ml0 ml0Var = (ml0) obj;
        if (ml0Var == null) {
            return false;
        }
        ml0Var.run();
        return true;
    }

    @Override // defpackage.ta0
    public final ta0 limitedParallelism(int i) {
        oa0.c(i);
        return this;
    }

    public void shutdown() {
    }
}

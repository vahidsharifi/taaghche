package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class jz1 extends ta0 {
    public abstract jz1 N();

    public final String Z() {
        jz1 jz1VarN;
        fi0 fi0Var = ql0.a;
        jz1 jz1Var = lz1.a;
        if (this == jz1Var) {
            return "Dispatchers.Main";
        }
        try {
            jz1VarN = jz1Var.N();
        } catch (UnsupportedOperationException unused) {
            jz1VarN = null;
        }
        if (this == jz1VarN) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // defpackage.ta0
    public ta0 limitedParallelism(int i) {
        oa0.c(i);
        return this;
    }

    @Override // defpackage.ta0
    public String toString() {
        String strZ = Z();
        if (strZ != null) {
            return strZ;
        }
        return getClass().getSimpleName() + '@' + je0.s(this);
    }
}

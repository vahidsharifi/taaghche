package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hc4 implements dd4 {
    public dd4[] a;

    public hc4(dd4... dd4VarArr) {
        this.a = dd4VarArr;
    }

    @Override // defpackage.dd4
    public final boolean zza(Class<?> cls) {
        for (dd4 dd4Var : this.a) {
            if (dd4Var.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.dd4
    public final cd4 zzb(Class<?> cls) {
        for (dd4 dd4Var : this.a) {
            if (dd4Var.zza(cls)) {
                return dd4Var.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}

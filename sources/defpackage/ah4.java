package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ah4 implements kh4 {
    public final kh4[] a;

    public ah4(kh4... kh4VarArr) {
        this.a = kh4VarArr;
    }

    @Override // defpackage.kh4
    public final hh4 zzb(Class<?> cls) {
        kh4[] kh4VarArr = this.a;
        for (int i = 0; i < 2; i++) {
            kh4 kh4Var = kh4VarArr[i];
            if (kh4Var.zzc(cls)) {
                return kh4Var.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }

    @Override // defpackage.kh4
    public final boolean zzc(Class<?> cls) {
        kh4[] kh4VarArr = this.a;
        for (int i = 0; i < 2; i++) {
            if (kh4VarArr[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}

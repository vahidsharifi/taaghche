package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uo4 implements ip4 {
    public final ip4[] a;

    public uo4(ip4... ip4VarArr) {
        this.a = ip4VarArr;
    }

    @Override // defpackage.ip4
    public final hp4 zzb(Class<?> cls) {
        ip4[] ip4VarArr = this.a;
        for (int i = 0; i < 2; i++) {
            ip4 ip4Var = ip4VarArr[i];
            if (ip4Var.zzc(cls)) {
                return ip4Var.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }

    @Override // defpackage.ip4
    public final boolean zzc(Class<?> cls) {
        ip4[] ip4VarArr = this.a;
        for (int i = 0; i < 2; i++) {
            if (ip4VarArr[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}

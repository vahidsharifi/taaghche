package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f94 implements ba4 {
    public ba4[] a;

    public f94(ba4... ba4VarArr) {
        this.a = ba4VarArr;
    }

    @Override // defpackage.ba4
    public final boolean zzb(Class<?> cls) {
        for (ba4 ba4Var : this.a) {
            if (ba4Var.zzb(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ba4
    public final da4 zzc(Class<?> cls) {
        for (ba4 ba4Var : this.a) {
            if (ba4Var.zzb(cls)) {
                return ba4Var.zzc(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}

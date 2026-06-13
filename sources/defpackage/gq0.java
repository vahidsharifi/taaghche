package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class gq0 implements cn2<Object> {
    public static final gq0 a;
    public static final /* synthetic */ gq0[] b;

    static {
        gq0 gq0Var = new gq0();
        a = gq0Var;
        b = new gq0[]{gq0Var};
    }

    public static gq0 valueOf(String str) {
        return (gq0) Enum.valueOf(gq0.class, str);
    }

    public static gq0[] values() {
        return (gq0[]) b.clone();
    }

    @Override // defpackage.yg3
    public final void c(long j) {
        eh3.a(j);
    }

    @Override // defpackage.yg3
    public final void cancel() {
    }

    @Override // defpackage.mb3
    public final void clear() {
    }

    @Override // defpackage.mb3
    public final Object d() {
        return null;
    }

    @Override // defpackage.mb3
    public final boolean isEmpty() {
        return true;
    }

    @Override // defpackage.mb3
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "EmptySubscription";
    }
}

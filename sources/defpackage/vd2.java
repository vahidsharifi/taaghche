package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class vd2 implements b40 {
    public final Class<?> a;

    public vd2(Class cls) {
        kb.f(cls, "jClass");
        this.a = cls;
    }

    @Override // defpackage.b40
    public final Class<?> a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof vd2) && kb.a(this.a, ((vd2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString() + " (Kotlin reflection is not available)";
    }
}

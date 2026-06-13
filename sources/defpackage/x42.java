package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class x42 {
    public final Object a;
    public final int b;

    public x42(Object obj, int i) {
        kb.f(obj, "data");
        this.a = obj;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kb.a(x42.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kb.d(obj, "null cannot be cast to non-null type ir.mservices.presentation.recyclerview.base.multiview.MultiItemData");
        return kb.a(this.a, ((x42) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

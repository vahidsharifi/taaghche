package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class vp0 implements rh1 {
    public final boolean a;

    public vp0(boolean z) {
        this.a = z;
    }

    @Override // defpackage.rh1
    public final s92 d() {
        return null;
    }

    @Override // defpackage.rh1
    public final boolean isActive() {
        return this.a;
    }

    public final String toString() {
        return b7.a(p12.a("Empty{"), this.a ? "Active" : "New", '}');
    }
}

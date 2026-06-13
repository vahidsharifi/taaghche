package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class wl0 extends pu {
    public final ul0 a;

    public wl0(ul0 ul0Var) {
        this.a = ul0Var;
    }

    @Override // defpackage.qu
    public final void a(Throwable th) {
        this.a.dispose();
    }

    @Override // defpackage.y31
    public final jq3 invoke(Throwable th) {
        this.a.dispose();
        return jq3.a;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("DisposeOnCancel[");
        sbA.append(this.a);
        sbA.append(']');
        return sbA.toString();
    }
}

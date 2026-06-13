package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class so1 extends fp1 implements y31<Throwable, jq3> {
    public final /* synthetic */ cu a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so1(cu cuVar) {
        super(1);
        this.a = cuVar;
    }

    @Override // defpackage.y31
    public final jq3 invoke(Throwable th) {
        this.a.cancel();
        return jq3.a;
    }
}

package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class tt0 extends fp1 implements y31<Exception, jq3> {
    public static final tt0 a = new tt0();

    public tt0() {
        super(1);
    }

    @Override // defpackage.y31
    public final jq3 invoke(Exception exc) {
        Exception exc2 = exc;
        kb.f(exc2, "e");
        exc2.printStackTrace();
        return jq3.a;
    }
}

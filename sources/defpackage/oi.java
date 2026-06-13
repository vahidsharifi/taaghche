package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class oi extends fp1 implements y31<f51, jq3> {
    public static final oi a = new oi();

    public oi() {
        super(1);
    }

    @Override // defpackage.y31
    public final jq3 invoke(f51 f51Var) {
        f51 f51Var2 = f51Var;
        kb.f(f51Var2, "it");
        e51 e51Var = f51Var2.a;
        if (e51Var.c) {
            int i = e51Var.a;
            String str = e51Var.b;
            g51 g51Var = l.g;
            if (g51Var != null) {
                g51Var.c("tg_register", ze.c("accountId", i, "type", str));
            }
        } else {
            int i2 = e51Var.a;
            String str2 = e51Var.b;
            g51 g51Var2 = l.g;
            if (g51Var2 != null) {
                g51Var2.c("tg_login", ze.c("accountId", i2, "type", str2));
            }
        }
        return jq3.a;
    }
}

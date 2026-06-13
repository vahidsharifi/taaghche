package defpackage;

import android.graphics.drawable.Drawable;
import defpackage.zx2;
import ir.taaghche.register.pass.PasswordFragment;

/* JADX INFO: loaded from: classes3.dex */
public final class ff2 extends fp1 implements y31<zx2<? extends c92>, jq3> {
    public final /* synthetic */ PasswordFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff2(PasswordFragment passwordFragment) {
        super(1);
        this.a = passwordFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.y31
    public final jq3 invoke(zx2<? extends c92> zx2Var) {
        zx2<? extends c92> zx2Var2 = zx2Var;
        kb.f(zx2Var2, "result");
        if (zx2Var2 instanceof zx2.c) {
            this.a.C2(((c92) ((zx2.c) zx2Var2).a).getMessage());
            PasswordFragment passwordFragment = this.a;
            if (passwordFragment.o) {
                passwordFragment.y2().P();
            } else {
                passwordFragment.I2().m.e(new ht2(5));
                this.a.y2().finish();
            }
        } else if (zx2Var2 instanceof zx2.b) {
            PasswordFragment passwordFragment2 = this.a;
            String str = ((zx2.b) zx2Var2).a;
            passwordFragment2.G2().txtPasswordInputLayout.setErrorIconDrawable((Drawable) null);
            passwordFragment2.G2().txtPasswordInputLayout.setError(str);
        } else if (zx2Var2 instanceof zx2.a) {
            if (((zx2.a) zx2Var2).a) {
                this.a.G2().btnPass.c();
            } else {
                this.a.G2().btnPass.a();
            }
        }
        return jq3.a;
    }
}

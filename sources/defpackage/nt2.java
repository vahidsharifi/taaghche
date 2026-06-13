package defpackage;

import android.content.Intent;
import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.register.base.BaseRegisterActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class nt2 implements fk {
    @Override // defpackage.fk
    public final void X0(BaseRegisterActivity baseRegisterActivity) {
        kb.f(baseRegisterActivity, "activity");
        Intent intent = new Intent(baseRegisterActivity, (Class<?>) MainActivity.class);
        intent.setFlags(268468224);
        baseRegisterActivity.startActivity(intent);
        baseRegisterActivity.finish();
    }
}

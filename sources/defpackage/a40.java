package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class a40 extends yi {
    public final hn1 a;

    public a40(@NonNull hn1 hn1Var) {
        this.a = hn1Var;
    }

    @Override // defpackage.yi, defpackage.z30
    @Nullable
    public final String asString() {
        hn1 hn1Var = this.a;
        hn1Var.getClass();
        if (hn1Var instanceof kn1) {
            return this.a.e();
        }
        return null;
    }
}

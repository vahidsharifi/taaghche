package defpackage;

import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class sw2 extends gk<sw2> {

    @Nullable
    public static sw2 F;

    @NonNull
    @CheckResult
    public static sw2 w() {
        if (F == null) {
            sw2 sw2VarS = new sw2().s(in0.b, new b30());
            sw2VarS.c();
            F = sw2VarS;
        }
        return F;
    }

    @NonNull
    @CheckResult
    public static sw2 x(@NonNull el0 el0Var) {
        return new sw2().f(el0Var);
    }
}

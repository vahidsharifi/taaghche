package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class u71 extends hp3<Number> {
    @Override // defpackage.hp3
    public final Number a(ln1 ln1Var) throws IOException {
        if (ln1Var.i0() != 9) {
            return Float.valueOf((float) ln1Var.Z());
        }
        ln1Var.e0();
        return null;
    }

    @Override // defpackage.hp3
    public final void b(rn1 rn1Var, Number number) throws IOException {
        Number number2 = number;
        if (number2 == null) {
            rn1Var.R();
        } else {
            y71.a(number2.floatValue());
            rn1Var.d0(number2);
        }
    }
}

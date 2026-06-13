package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.X3;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0519l5 extends AbstractC0420h5 {
    private final M2 b;

    @NonNull
    private final Gd c;

    public C0519l5(@NonNull Z3 z3, @NonNull M2 m2, @NonNull Gd gd) {
        super(z3);
        this.b = m2;
        this.c = gd;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0420h5
    public boolean a(@NonNull C0489k0 c0489k0, @NonNull H4 h4) {
        X3.a aVarA = h4.b().a();
        this.b.a(aVarA.l);
        Boolean bool = aVarA.e;
        Boolean bool2 = aVarA.p;
        Boolean bool3 = Boolean.TRUE;
        if (bool3.equals(bool) || (bool == null && bool3.equals(bool2))) {
            this.c.a(true);
        } else if (Boolean.FALSE.equals(bool)) {
            this.c.a(false);
        }
        return false;
    }
}

package defpackage;

import android.view.View;
import defpackage.dk;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class h32 implements dk.a {
    public final /* synthetic */ i32 a;
    public final /* synthetic */ ArrayList<ab3> b;

    public h32(i32 i32Var, ArrayList<ab3> arrayList) {
        this.a = i32Var;
        this.b = arrayList;
    }

    @Override // dk.a
    public final void i1(int i, View view) {
        this.a.c.l0(this.b.get(i).getDestination(), view, false);
    }
}

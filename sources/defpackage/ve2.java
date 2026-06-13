package defpackage;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes3.dex */
public final class ve2 extends we2<Object> {
    public final /* synthetic */ we2 a;

    public ve2(we2 we2Var) {
        this.a = we2Var;
    }

    @Override // defpackage.we2
    public final void a(fw2 fw2Var, Object obj) {
        if (obj == null) {
            return;
        }
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.a.a(fw2Var, Array.get(obj, i));
        }
    }
}

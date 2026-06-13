package defpackage;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class z22 implements rh {
    public final a a;
    public final vb0 b;
    public final Map<String, lo3> c;

    public static class a {
        public final Context a;
        public Map<String, String> b = null;

        public a(Context context) {
            this.a = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
        @androidx.annotation.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final defpackage.qh a(java.lang.String r14) {
            /*
                Method dump skipped, instruction units count: 207
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: z22.a.a(java.lang.String):qh");
        }
    }

    public z22(Context context, vb0 vb0Var) {
        a aVar = new a(context);
        this.c = new HashMap();
        this.a = aVar;
        this.b = vb0Var;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, lo3>] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.HashMap, java.util.Map<java.lang.String, lo3>] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.HashMap, java.util.Map<java.lang.String, lo3>] */
    @Override // defpackage.rh
    @Nullable
    public final synchronized lo3 get(String str) {
        if (this.c.containsKey(str)) {
            return (lo3) this.c.get(str);
        }
        qh qhVarA = this.a.a(str);
        if (qhVarA == null) {
            return null;
        }
        vb0 vb0Var = this.b;
        lo3 lo3VarCreate = qhVarA.create(new tg(vb0Var.a, vb0Var.b, vb0Var.c, str));
        this.c.put(str, lo3VarCreate);
        return lo3VarCreate;
    }
}

package defpackage;

import com.google.android.gms.internal.clearcut.zzca;
import com.google.android.gms.internal.clearcut.zzdo;
import com.google.android.gms.internal.clearcut.zzfq;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class sd4<T> implements te4<T> {
    public final zzdo a;
    public final dg4<?, ?> b;
    public final boolean c;
    public final v84<?> d;

    public sd4(dg4<?, ?> dg4Var, v84<?> v84Var, zzdo zzdoVar) {
        this.b = dg4Var;
        this.c = v84Var.f(zzdoVar);
        this.d = v84Var;
        this.a = zzdoVar;
    }

    @Override // defpackage.te4
    public final boolean a(T t, T t2) {
        if (!this.b.i(t).equals(this.b.i(t2))) {
            return false;
        }
        if (this.c) {
            return this.d.a(t).equals(this.d.a(t2));
        }
        return true;
    }

    @Override // defpackage.te4
    public final T b() {
        return (T) this.a.zzbd().zzbi();
    }

    @Override // defpackage.te4
    public final int c(T t) {
        int iHashCode = this.b.i(t).hashCode();
        return this.c ? (iHashCode * 53) + this.d.a(t).hashCode() : iHashCode;
    }

    @Override // defpackage.te4
    public final void d(T t, T t2) {
        dg4<?, ?> dg4Var = this.b;
        Class<?> cls = xe4.a;
        dg4Var.f(t, dg4Var.g(dg4Var.i(t), dg4Var.i(t2)));
        if (this.c) {
            xe4.e(this.d, t, t2);
        }
    }

    @Override // defpackage.te4
    public final void e(T t) {
        this.b.c(t);
        this.d.e(t);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.te4
    public final int f(T t) {
        dg4<?, ?> dg4Var = this.b;
        int iJ = dg4Var.j(dg4Var.i(t)) + 0;
        if (!this.c) {
            return iJ;
        }
        e94<T> e94VarA = this.d.a(t);
        int iK = 0;
        for (int i = 0; i < e94VarA.a.e(); i++) {
            iK += e94.k(e94VarA.a.c(i));
        }
        Iterator<T> it = e94VarA.a.f().iterator();
        while (it.hasNext()) {
            iK += e94.k((Map.Entry) it.next());
        }
        return iJ + iK;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0062 A[EDGE_INSN: B:51:0x0062->B:27:0x0062 BREAK  A[LOOP:1: B:13:0x0032->B:54:0x0032], SYNTHETIC] */
    @Override // defpackage.te4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(T r8, byte[] r9, int r10, int r11, defpackage.i74 r12) throws com.google.android.gms.internal.clearcut.zzco {
        /*
            r7 = this;
            com.google.android.gms.internal.clearcut.zzcg r8 = (com.google.android.gms.internal.clearcut.zzcg) r8
            com.google.android.gms.internal.clearcut.zzey r0 = r8.zzjp
            com.google.android.gms.internal.clearcut.zzey r1 = com.google.android.gms.internal.clearcut.zzey.zzea()
            if (r0 != r1) goto L11
            com.google.android.gms.internal.clearcut.zzey r0 = new com.google.android.gms.internal.clearcut.zzey
            r0.<init>()
            r8.zzjp = r0
        L11:
            if (r10 >= r11) goto L6c
            int r3 = defpackage.je0.X(r9, r10, r12)
            int r1 = r12.a
            r8 = 11
            r10 = 2
            if (r1 == r8) goto L30
            r8 = r1 & 7
            if (r8 != r10) goto L2b
            r2 = r9
            r4 = r11
            r5 = r0
            r6 = r12
            int r10 = defpackage.je0.T(r1, r2, r3, r4, r5, r6)
            goto L11
        L2b:
            int r10 = defpackage.je0.U(r1, r9, r3, r11, r12)
            goto L11
        L30:
            r8 = 0
            r1 = 0
        L32:
            if (r3 >= r11) goto L61
            int r2 = defpackage.je0.X(r9, r3, r12)
            int r3 = r12.a
            int r4 = r3 >>> 3
            r5 = r3 & 7
            if (r4 == r10) goto L4f
            r6 = 3
            if (r4 == r6) goto L44
            goto L58
        L44:
            if (r5 != r10) goto L58
            int r3 = defpackage.je0.i0(r9, r2, r12)
            java.lang.Object r1 = r12.c
            com.google.android.gms.internal.clearcut.zzbb r1 = (com.google.android.gms.internal.clearcut.zzbb) r1
            goto L32
        L4f:
            if (r5 != 0) goto L58
            int r3 = defpackage.je0.X(r9, r2, r12)
            int r8 = r12.a
            goto L32
        L58:
            r4 = 12
            if (r3 == r4) goto L62
            int r3 = defpackage.je0.U(r3, r9, r2, r11, r12)
            goto L32
        L61:
            r2 = r3
        L62:
            if (r1 == 0) goto L6a
            int r8 = r8 << 3
            r8 = r8 | r10
            r0.a(r8, r1)
        L6a:
            r10 = r2
            goto L11
        L6c:
            if (r10 != r11) goto L6f
            return
        L6f:
            com.google.android.gms.internal.clearcut.zzco r8 = com.google.android.gms.internal.clearcut.zzco.c()
            goto L75
        L74:
            throw r8
        L75:
            goto L74
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd4.g(java.lang.Object, byte[], int, int, i74):void");
    }

    @Override // defpackage.te4
    public final void h(T t, nh4 nh4Var) {
        Iterator itC = this.d.a(t).c();
        while (itC.hasNext()) {
            Map.Entry entry = (Map.Entry) itC.next();
            zzca zzcaVar = (zzca) entry.getKey();
            if (zzcaVar.zzav() != zzfq.MESSAGE || zzcaVar.zzaw() || zzcaVar.zzax()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            ((k84) nh4Var).e(zzcaVar.zzc(), entry instanceof pa4 ? ((pa4) entry).a.getValue().zzr() : entry.getValue());
        }
        dg4<?, ?> dg4Var = this.b;
        dg4Var.d(dg4Var.i(t), nh4Var);
    }

    @Override // defpackage.te4
    public final boolean i(T t) {
        return this.d.a(t).b();
    }
}

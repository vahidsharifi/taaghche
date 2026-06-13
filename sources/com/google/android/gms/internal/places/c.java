package com.google.android.gms.internal.places;

import defpackage.i84;
import defpackage.k64;
import defpackage.lf4;
import defpackage.md4;
import defpackage.sb4;
import defpackage.w54;
import defpackage.y64;
import defpackage.zb4;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class c<T> implements sb4<T> {
    public final zzck a;
    public final md4<?, ?> b;
    public final boolean c;
    public final k64<?> d;

    public c(md4<?, ?> md4Var, k64<?> k64Var, zzck zzckVar) {
        this.b = md4Var;
        this.c = k64Var.g(zzckVar);
        this.d = k64Var;
        this.a = zzckVar;
    }

    @Override // defpackage.sb4
    public final boolean a(T t, T t2) {
        if (!this.b.i(t).equals(this.b.i(t2))) {
            return false;
        }
        if (this.c) {
            return this.d.c(t).equals(this.d.c(t2));
        }
        return true;
    }

    @Override // defpackage.sb4
    public final T b() {
        return (T) this.a.zzbl().zzbe();
    }

    @Override // defpackage.sb4
    public final int c(T t) {
        int iHashCode = this.b.i(t).hashCode();
        return this.c ? (iHashCode * 53) + this.d.c(t).hashCode() : iHashCode;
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
    @Override // defpackage.sb4
    public final int d(T t) {
        md4<?, ?> md4Var = this.b;
        int iJ = md4Var.j(md4Var.i(t)) + 0;
        if (!this.c) {
            return iJ;
        }
        y64<T> y64VarC = this.d.c(t);
        int iJ2 = 0;
        for (int i = 0; i < y64VarC.a.f(); i++) {
            iJ2 += y64.j(y64VarC.a.b(i));
        }
        Iterator<T> it = y64VarC.a.g().iterator();
        while (it.hasNext()) {
            iJ2 += y64.j((Map.Entry) it.next());
        }
        return iJ + iJ2;
    }

    @Override // defpackage.sb4
    public final void e(T t, T t2) {
        md4<?, ?> md4Var = this.b;
        Class<?> cls = zb4.a;
        md4Var.f(t, md4Var.g(md4Var.i(t), md4Var.i(t2)));
        if (this.c) {
            zb4.d(this.d, t, t2);
        }
    }

    @Override // defpackage.sb4
    public final void f(T t) {
        this.b.c(t);
        this.d.f(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098 A[EDGE_INSN: B:57:0x0098->B:34:0x0098 BREAK  A[LOOP:1: B:18:0x0053->B:62:0x0053], SYNTHETIC] */
    @Override // defpackage.sb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(T r10, byte[] r11, int r12, int r13, defpackage.es4 r14) throws com.google.android.gms.internal.places.zzbk {
        /*
            r9 = this;
            r0 = r10
            com.google.android.gms.internal.places.zzbc r0 = (com.google.android.gms.internal.places.zzbc) r0
            com.google.android.gms.internal.places.zzdr r1 = r0.zzih
            com.google.android.gms.internal.places.zzdr r2 = com.google.android.gms.internal.places.zzdr.zzdh()
            if (r1 != r2) goto L12
            com.google.android.gms.internal.places.zzdr r1 = new com.google.android.gms.internal.places.zzdr
            r1.<init>()
            r0.zzih = r1
        L12:
            com.google.android.gms.internal.places.zzbc$zzc r10 = (com.google.android.gms.internal.places.zzbc.zzc) r10
            r10.h()
            r10 = 0
            r0 = r10
        L19:
            if (r12 >= r13) goto La3
            int r4 = com.google.android.gms.internal.places.i.j(r11, r12, r14)
            int r2 = r14.a
            r12 = 11
            r3 = 2
            if (r2 == r12) goto L51
            r12 = r2 & 7
            if (r12 != r3) goto L4c
            k64<?> r12 = r9.d
            com.google.android.gms.internal.places.zzap r0 = r14.d
            com.google.android.gms.internal.places.zzck r3 = r9.a
            int r5 = r2 >>> 3
            java.lang.Object r12 = r12.b(r0, r3, r5)
            r0 = r12
            com.google.android.gms.internal.places.zzbc$zzf r0 = (com.google.android.gms.internal.places.zzbc.zzf) r0
            if (r0 != 0) goto L44
            r3 = r11
            r5 = r13
            r6 = r1
            r7 = r14
            int r12 = com.google.android.gms.internal.places.i.b(r2, r3, r4, r5, r6, r7)
            goto L19
        L44:
            xa4 r10 = defpackage.xa4.c
            java.lang.NoSuchMethodError r10 = new java.lang.NoSuchMethodError
            r10.<init>()
            throw r10
        L4c:
            int r12 = com.google.android.gms.internal.places.i.c(r2, r11, r4, r13, r14)
            goto L19
        L51:
            r12 = 0
            r2 = r10
        L53:
            if (r4 >= r13) goto L98
            int r4 = com.google.android.gms.internal.places.i.j(r11, r4, r14)
            int r5 = r14.a
            int r6 = r5 >>> 3
            r7 = r5 & 7
            if (r6 == r3) goto L7a
            r8 = 3
            if (r6 == r8) goto L65
            goto L8f
        L65:
            if (r0 != 0) goto L72
            if (r7 != r3) goto L8f
            int r4 = com.google.android.gms.internal.places.i.o(r11, r4, r14)
            java.lang.Object r2 = r14.c
            com.google.android.gms.internal.places.zzw r2 = (com.google.android.gms.internal.places.zzw) r2
            goto L53
        L72:
            xa4 r10 = defpackage.xa4.c
            java.lang.NoSuchMethodError r10 = new java.lang.NoSuchMethodError
            r10.<init>()
            throw r10
        L7a:
            if (r7 != 0) goto L8f
            int r4 = com.google.android.gms.internal.places.i.j(r11, r4, r14)
            int r12 = r14.a
            k64<?> r0 = r9.d
            com.google.android.gms.internal.places.zzap r5 = r14.d
            com.google.android.gms.internal.places.zzck r6 = r9.a
            java.lang.Object r0 = r0.b(r5, r6, r12)
            com.google.android.gms.internal.places.zzbc$zzf r0 = (com.google.android.gms.internal.places.zzbc.zzf) r0
            goto L53
        L8f:
            r6 = 12
            if (r5 == r6) goto L98
            int r4 = com.google.android.gms.internal.places.i.c(r5, r11, r4, r13, r14)
            goto L53
        L98:
            if (r2 == 0) goto La0
            int r12 = r12 << 3
            r12 = r12 | r3
            r1.a(r12, r2)
        La0:
            r12 = r4
            goto L19
        La3:
            if (r12 != r13) goto La6
            return
        La6:
            com.google.android.gms.internal.places.zzbk r10 = com.google.android.gms.internal.places.zzbk.d()
            goto Lac
        Lab:
            throw r10
        Lac:
            goto Lab
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.places.c.g(java.lang.Object, byte[], int, int, es4):void");
    }

    @Override // defpackage.sb4
    public final boolean h(T t) {
        return this.d.c(t).a();
    }

    @Override // defpackage.sb4
    public final void i(T t, lf4 lf4Var) {
        Iterator itB = this.d.c(t).b();
        while (itB.hasNext()) {
            Map.Entry entry = (Map.Entry) itB.next();
            zzax zzaxVar = (zzax) entry.getKey();
            if (zzaxVar.zzay() != zzem.MESSAGE || zzaxVar.zzaz() || zzaxVar.zzba()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof i84) {
                ((w54) lf4Var).e(zzaxVar.zzaw(), ((i84) entry).a.getValue().zzv());
            } else {
                ((w54) lf4Var).e(zzaxVar.zzaw(), entry.getValue());
            }
        }
        md4<?, ?> md4Var = this.b;
        md4Var.d(md4Var.i(t), lf4Var);
    }
}

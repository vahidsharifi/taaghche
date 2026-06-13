package defpackage;

import android.util.Log;
import defpackage.cl0;
import defpackage.fl0;
import defpackage.gl0;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class il0 implements cl0 {
    public final File b;
    public final long c;
    public gl0 e;
    public final fl0 d = new fl0();
    public final d13 a = new d13();

    @Deprecated
    public il0(File file, long j) {
        this.b = file;
        this.c = j;
    }

    @Override // defpackage.cl0
    public final File a(fo1 fo1Var) {
        String strA = this.a.a(fo1Var);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            l2.c(fo1Var);
        }
        try {
            gl0.e eVarI = c().I(strA);
            if (eVarI != null) {
                return eVarI.a[0];
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.HashMap, java.util.Map<java.lang.String, fl0$a>] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.ArrayDeque, java.util.Queue<fl0$a>] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.HashMap, java.util.Map<java.lang.String, fl0$a>] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.cl0
    public final void b(fo1 fo1Var, cl0.b bVar) {
        fl0.a aVar;
        boolean z;
        String strA = this.a.a(fo1Var);
        fl0 fl0Var = this.d;
        synchronized (fl0Var) {
            aVar = (fl0.a) fl0Var.a.get(strA);
            if (aVar == null) {
                fl0.b bVar2 = fl0Var.b;
                synchronized (bVar2.a) {
                    aVar = (fl0.a) bVar2.a.poll();
                }
                if (aVar == null) {
                    aVar = new fl0.a();
                }
                fl0Var.a.put(strA, aVar);
            }
            aVar.b++;
        }
        aVar.a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                l2.c(fo1Var);
            }
            try {
                gl0 gl0VarC = c();
                if (gl0VarC.I(strA) == null) {
                    gl0.c cVarY = gl0VarC.y(strA);
                    if (cVarY == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + strA);
                    }
                    try {
                        dd0 dd0Var = (dd0) bVar;
                        if (dd0Var.a.b(dd0Var.b, cVarY.b(), dd0Var.c)) {
                            gl0.a(gl0.this, cVarY, true);
                            cVarY.c = true;
                        }
                        if (!z) {
                            cVarY.a();
                        }
                    } finally {
                        if (!cVarY.c) {
                            try {
                                cVarY.a();
                            } catch (IOException unused) {
                            }
                        }
                    }
                }
            } catch (IOException unused2) {
            }
        } finally {
            this.d.a(strA);
        }
    }

    public final synchronized gl0 c() {
        if (this.e == null) {
            this.e = gl0.R(this.b, this.c);
        }
        return this.e;
    }
}

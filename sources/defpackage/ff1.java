package defpackage;

import defpackage.cf1;
import defpackage.o82;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ff1 extends ef1 implements o82.b {
    public final o82 b;
    public final Set<a> c;

    public class a extends df1 {
        public a(cf1 cf1Var, String str, String str2, Map<String, String> map, cf1.a aVar, p83 p83Var) {
            super(cf1Var, str, str2, map, aVar, p83Var);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to ff1 for r0v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public ff1(defpackage.cf1 r1, defpackage.o82 r2) {
        /*
            r0 = this;
            r0.<init>(r1)
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r0.c = r1
            r0.b = r2
            java.util.Set<o82$b> r1 = r2.c
            r1.add(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff1.<init>(cf1, o82):void");
    }

    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.HashSet, java.util.Set<ff1$a>] */
    @Override // defpackage.cf1
    public final synchronized o83 B(String str, String str2, Map<String, String> map, cf1.a aVar, p83 p83Var) {
        a aVar2;
        aVar2 = new a(this.a, str, str2, map, aVar, p83Var);
        o82 o82Var = this.b;
        if (o82Var.f.get() || o82Var.g()) {
            aVar2.run();
        } else {
            this.c.add(aVar2);
        }
        return aVar2;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.HashSet, java.util.Set<ff1$a>] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.HashSet, java.util.Set<ff1$a>] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.HashSet, java.util.Set<ff1$a>] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.HashSet, java.util.Set<ff1$a>] */
    @Override // o82.b
    public final synchronized void a(boolean z) {
        if (z) {
            if (this.c.size() > 0) {
                this.c.size();
                Iterator it = this.c.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).run();
                }
                this.c.clear();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Set<o82$b>, java.util.concurrent.CopyOnWriteArraySet] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.HashSet, java.util.Set<ff1$a>] */
    @Override // defpackage.ef1, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.b.c.remove(this);
        this.c.clear();
        super.close();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to ff1 for r1v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // defpackage.ef1, defpackage.cf1
    public final void i() {
        /*
            r1 = this;
            o82 r0 = r1.b
            java.util.Set<o82$b> r0 = r0.c
            r0.add(r1)
            super.i()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff1.i():void");
    }
}

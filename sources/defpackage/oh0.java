package defpackage;

import io.realm.l;

/* JADX INFO: loaded from: classes3.dex */
public final class oh0 implements kq1 {
    public final cj a;
    public final cj b;
    public final cj c;
    public final y52 d = (y52) oa0.b();

    @ie0(c = "ir.taaghche.repository.dao.libdiff.DefaultLibDiffDao", f = "DefaultLibDiffDao.kt", l = {90, 58, 59, 60, 61}, m = "updateLibDiffItem")
    public static final class a extends z90 {
        public oh0 a;
        public Object b;
        public Object c;
        public Object d;
        public l e;
        public /* synthetic */ Object f;
        public int h;

        public a(x90<? super a> x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.f = obj;
            this.h |= Integer.MIN_VALUE;
            return oh0.this.c(null, null, this);
        }
    }

    public oh0(cj cjVar, cj cjVar2, cj cjVar3) {
        this.a = cjVar;
        this.b = cjVar2;
        this.c = cjVar3;
    }

    public final Object a(l lVar, ur1 ur1Var, rt0 rt0Var, x90<? super jq3> x90Var) {
        int[] iArr = ur1Var.archivedBookIds;
        cj cjVar = this.c;
        kb.e(iArr, "archivedBookIds");
        cjVar.c(lVar, iArr, rt0Var);
        return jq3.a;
    }

    public final Object b(l lVar, ur1 ur1Var, rt0 rt0Var, x90<? super jq3> x90Var) {
        gr1[] gr1VarArr = ur1Var.items;
        cj cjVar = this.a;
        kb.e(gr1VarArr, "libraryBookItems");
        cjVar.h(lVar, gr1VarArr, rt0Var);
        return jq3.a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(2:4|(1:6)(1:7))(0)|8|87|(1:(1:(1:(1:(1:(8:15|94|16|65|66|77|78|79)(2:20|21))(6:22|88|23|58|(1:60)(1:61)|(1:63)(6:64|65|66|77|78|79)))(6:27|90|28|29|54|(1:56)(4:57|58|(0)(0)|(0)(0))))(5:32|92|33|50|(1:52)(3:53|54|(0)(0))))(1:39))(2:40|(1:42)(1:43))|44|96|45|46|(1:48)(3:49|50|(0)(0))|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0145, code lost:
    
        r12 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0147, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0148, code lost:
    
        r13 = r14;
        r14 = r12;
        r2 = r2;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x016b, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x016e, code lost:
    
        throw r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0117 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0134 A[Catch: Exception -> 0x005f, all -> 0x0090, TRY_LEAVE, TryCatch #0 {all -> 0x0090, blocks: (B:16:0x003c, B:65:0x013a, B:75:0x014c, B:23:0x005a, B:58:0x0119, B:61:0x0134, B:28:0x0072, B:54:0x0101, B:33:0x008c, B:50:0x00e7), top: B:87:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0138 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v10, types: [oh0] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v0, types: [cj] */
    /* JADX WARN: Type inference failed for: r12v10, types: [io.realm.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12, types: [io.realm.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14, types: [io.realm.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v15, types: [io.realm.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17, types: [io.realm.a] */
    /* JADX WARN: Type inference failed for: r12v19, types: [io.realm.a] */
    /* JADX WARN: Type inference failed for: r12v23, types: [io.realm.l] */
    /* JADX WARN: Type inference failed for: r12v24, types: [io.realm.l] */
    /* JADX WARN: Type inference failed for: r12v26, types: [io.realm.l] */
    /* JADX WARN: Type inference failed for: r12v29, types: [io.realm.l] */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Object, x52] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12, types: [cj] */
    /* JADX WARN: Type inference failed for: r2v2, types: [io.realm.a] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v4, types: [io.realm.a, io.realm.l] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, oh0] */
    /* JADX WARN: Type inference failed for: r4v4, types: [oh0] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r6v10, types: [oh0] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [oh0] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [oh0] */
    /* JADX WARN: Type inference failed for: r7v7, types: [oh0] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(defpackage.ur1 r12, defpackage.rt0 r13, defpackage.x90<? super defpackage.jq3> r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oh0.c(ur1, rt0, x90):java.lang.Object");
    }
}

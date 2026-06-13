package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.repository.repo.library.DefaultLibraryRepository$getLibDiff$2", f = "DefaultLibraryRepository.kt", l = {22, 25, 27, 32, 36, 38, 42, 43, 47, 48}, m = "invokeSuspend")
public final class uh0 extends xh3 implements m41<vz0<? super zx2<? extends ur1>>, x90<? super jq3>, Object> {
    public Object a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ String d;
    public final /* synthetic */ vh0 e;
    public final /* synthetic */ rt0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh0(String str, vh0 vh0Var, rt0 rt0Var, x90<? super uh0> x90Var) {
        super(2, x90Var);
        this.d = str;
        this.e = vh0Var;
        this.f = rt0Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        uh0 uh0Var = new uh0(this.d, this.e, this.f, x90Var);
        uh0Var.c = obj;
        return uh0Var;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(vz0<? super zx2<? extends ur1>> vz0Var, x90<? super jq3> x90Var) {
        return ((uh0) create(vz0Var, x90Var)).invokeSuspend(jq3.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0096 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0115 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0160 A[RETURN] */
    @Override // defpackage.zi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

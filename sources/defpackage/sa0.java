package defpackage;

import defpackage.aa0;
import defpackage.qa0;

/* JADX INFO: loaded from: classes3.dex */
public final class sa0 {

    public static final class a extends fp1 implements m41<qa0, qa0.a, qa0> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final qa0 mo4invoke(qa0 qa0Var, qa0.a aVar) {
            qa0 qa0Var2 = qa0Var;
            qa0.a aVar2 = aVar;
            return aVar2 instanceof ka0 ? qa0Var2.plus(((ka0) aVar2).y()) : qa0Var2.plus(aVar2);
        }
    }

    public static final class b extends fp1 implements m41<qa0, qa0.a, qa0> {
        public final /* synthetic */ zs2<qa0> a;
        public final /* synthetic */ boolean b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(zs2<qa0> zs2Var, boolean z) {
            super(2);
            this.a = zs2Var;
            this.b = z;
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [T, qa0] */
        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final qa0 mo4invoke(qa0 qa0Var, qa0.a aVar) {
            qa0 qa0Var2 = qa0Var;
            qa0.a aVar2 = aVar;
            if (!(aVar2 instanceof ka0)) {
                return qa0Var2.plus(aVar2);
            }
            if (this.a.a.get(aVar2.getKey()) != null) {
                zs2<qa0> zs2Var = this.a;
                zs2Var.a = zs2Var.a.minusKey(aVar2.getKey());
                return qa0Var2.plus(((ka0) aVar2).p0());
            }
            ka0 ka0VarY = (ka0) aVar2;
            if (this.b) {
                ka0VarY = ka0VarY.y();
            }
            return qa0Var2.plus(ka0VarY);
        }
    }

    public static final class c extends fp1 implements m41<Boolean, qa0.a, Boolean> {
        public static final c a = new c();

        public c() {
            super(2);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Boolean mo4invoke(Boolean bool, qa0.a aVar) {
            return Boolean.valueOf(bool.booleanValue() || (aVar instanceof ka0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    public static final qa0 a(qa0 qa0Var, qa0 qa0Var2, boolean z) {
        boolean zB = b(qa0Var);
        boolean zB2 = b(qa0Var2);
        if (!zB && !zB2) {
            return qa0Var.plus(qa0Var2);
        }
        zs2 zs2Var = new zs2();
        zs2Var.a = qa0Var2;
        yp0 yp0Var = yp0.a;
        qa0 qa0Var3 = (qa0) qa0Var.fold(yp0Var, new b(zs2Var, z));
        if (zB2) {
            zs2Var.a = ((qa0) zs2Var.a).fold(yp0Var, a.a);
        }
        return qa0Var3.plus((qa0) zs2Var.a);
    }

    public static final boolean b(qa0 qa0Var) {
        return ((Boolean) qa0Var.fold(Boolean.FALSE, c.a)).booleanValue();
    }

    public static final qa0 c(xa0 xa0Var, qa0 qa0Var) {
        qa0 qa0VarA = a(xa0Var.getCoroutineContext(), qa0Var, true);
        fi0 fi0Var = ql0.a;
        return (qa0VarA == fi0Var || qa0VarA.get(aa0.a.a) != null) ? qa0VarA : qa0VarA.plus(fi0Var);
    }

    public static final gq3<?> d(x90<?> x90Var, qa0 qa0Var, Object obj) {
        gq3<?> gq3Var = null;
        if (!(x90Var instanceof za0)) {
            return null;
        }
        if (!(qa0Var.get(hq3.a) != null)) {
            return null;
        }
        za0 callerFrame = (za0) x90Var;
        while (true) {
            if ((callerFrame instanceof ll0) || (callerFrame = callerFrame.getCallerFrame()) == null) {
                break;
            }
            if (callerFrame instanceof gq3) {
                gq3Var = (gq3) callerFrame;
                break;
            }
        }
        if (gq3Var != null) {
            gq3Var.d.set(new qe2<>(qa0Var, obj));
        }
        return gq3Var;
    }
}

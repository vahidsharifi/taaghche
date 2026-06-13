package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class el0 {
    public static final a a = new a();
    public static final b b = new b();
    public static final c c = new c();
    public static final d d = new d();

    public class a extends el0 {
        @Override // defpackage.el0
        public final boolean a() {
            return false;
        }

        @Override // defpackage.el0
        public final boolean b() {
            return false;
        }

        @Override // defpackage.el0
        public final boolean c(gd0 gd0Var) {
            return false;
        }

        @Override // defpackage.el0
        public final boolean d(boolean z, gd0 gd0Var, iq0 iq0Var) {
            return false;
        }
    }

    public class b extends el0 {
        @Override // defpackage.el0
        public final boolean a() {
            return true;
        }

        @Override // defpackage.el0
        public final boolean b() {
            return false;
        }

        @Override // defpackage.el0
        public final boolean c(gd0 gd0Var) {
            return (gd0Var == gd0.DATA_DISK_CACHE || gd0Var == gd0.MEMORY_CACHE) ? false : true;
        }

        @Override // defpackage.el0
        public final boolean d(boolean z, gd0 gd0Var, iq0 iq0Var) {
            return false;
        }
    }

    public class c extends el0 {
        @Override // defpackage.el0
        public final boolean a() {
            return false;
        }

        @Override // defpackage.el0
        public final boolean b() {
            return true;
        }

        @Override // defpackage.el0
        public final boolean c(gd0 gd0Var) {
            return false;
        }

        @Override // defpackage.el0
        public final boolean d(boolean z, gd0 gd0Var, iq0 iq0Var) {
            return (gd0Var == gd0.RESOURCE_DISK_CACHE || gd0Var == gd0.MEMORY_CACHE) ? false : true;
        }
    }

    public class d extends el0 {
        @Override // defpackage.el0
        public final boolean a() {
            return true;
        }

        @Override // defpackage.el0
        public final boolean b() {
            return true;
        }

        @Override // defpackage.el0
        public final boolean c(gd0 gd0Var) {
            return gd0Var == gd0.REMOTE;
        }

        @Override // defpackage.el0
        public final boolean d(boolean z, gd0 gd0Var, iq0 iq0Var) {
            return ((z && gd0Var == gd0.DATA_DISK_CACHE) || gd0Var == gd0.LOCAL) && iq0Var == iq0.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(gd0 gd0Var);

    public abstract boolean d(boolean z, gd0 gd0Var, iq0 iq0Var);
}

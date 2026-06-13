package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class ye3 {

    public static class a extends ye3 {
        public volatile boolean a;

        public final void a() {
            if (this.a) {
                throw new IllegalStateException("Already released");
            }
        }
    }
}

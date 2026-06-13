package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gu0 implements ul2 {

    public static final class a {
        public static final gu0 a = new gu0();
    }

    @Override // defpackage.ul2
    public final Object get() {
        wg wgVar = du0.a;
        l80.c(wgVar, "Cannot return null from a non-@Nullable @Provides method");
        return wgVar;
    }
}

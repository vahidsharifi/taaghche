package defpackage;

import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class nu0 implements ul2 {

    public static final class a {
        public static final nu0 a = new nu0();
    }

    @Override // defpackage.ul2
    public final Object get() {
        return new e13(Executors.newSingleThreadExecutor());
    }
}

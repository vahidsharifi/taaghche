package androidx.core.os;

import defpackage.kb;
import defpackage.w31;

/* JADX INFO: loaded from: classes.dex */
public final class TraceKt {
    public static final <T> T trace(String str, w31<? extends T> w31Var) {
        kb.f(str, "sectionName");
        kb.f(w31Var, "block");
        TraceCompat.beginSection(str);
        try {
            return w31Var.invoke();
        } finally {
            TraceCompat.endSection();
        }
    }
}

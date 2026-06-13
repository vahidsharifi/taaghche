package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final class we3 extends l0<ve3<?>> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(we3.class, Object.class, "_state");
    public volatile /* synthetic */ Object _state = null;

    @Override // defpackage.l0
    public final boolean a(ve3<?> ve3Var) {
        if (this._state != null) {
            return false;
        }
        this._state = ia3.b;
        return true;
    }

    @Override // defpackage.l0
    public final x90[] b(ve3<?> ve3Var) {
        this._state = null;
        return t81.a;
    }
}

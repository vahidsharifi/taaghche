package defpackage;

import defpackage.ku0;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class de extends AtomicReference<Throwable> {
    public final Throwable a() {
        ku0.a aVar = ku0.a;
        Throwable th = get();
        ku0.a aVar2 = ku0.a;
        return th != aVar2 ? getAndSet(aVar2) : th;
    }
}

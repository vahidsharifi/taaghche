package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.s32;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public final class r32 extends xx1<s32.a<Object>, Object> {
    public r32() {
        super(500L);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.xx1
    public final void c(@NonNull s32.a<Object> aVar, @Nullable Object obj) {
        s32.a<Object> aVar2 = aVar;
        aVar2.getClass();
        Queue<s32.a<?>> queue = s32.a.d;
        synchronized (queue) {
            queue.offer((s32.a<?>) aVar2);
        }
    }
}

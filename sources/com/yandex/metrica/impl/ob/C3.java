package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class C3 implements Ym<Thread, C0546m7> {
    @Override // com.yandex.metrica.impl.ob.Ym
    @NonNull
    public C0546m7 a(Thread thread) {
        String name = thread.getName();
        int priority = thread.getPriority();
        long id = thread.getId();
        ThreadGroup threadGroup = thread.getThreadGroup();
        return new C0546m7(name, priority, id, threadGroup != null ? threadGroup.getName() : "", null, null);
    }
}

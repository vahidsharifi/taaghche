package defpackage;

import defpackage.l72;

/* JADX INFO: loaded from: classes.dex */
public final class k72 implements Runnable {
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<l72$d>] */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            for (l72.d dVar : l72.a) {
                synchronized (dVar) {
                    l72.a(dVar);
                }
            }
        } finally {
            l72.c.set(false);
        }
    }
}

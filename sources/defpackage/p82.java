package defpackage;

import com.google.android.exoplayer2.util.NetworkTypeObserver;
import defpackage.kw3;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p82 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p82(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pk0 pk0Var;
        switch (this.a) {
            case 0:
                ((NetworkTypeObserver) this.b).lambda$register$0((NetworkTypeObserver.Listener) this.c);
                break;
            default:
                kw3.b bVar = (kw3.b) this.b;
                String str = (String) this.c;
                if (bVar.a.get() != null && (pk0Var = (pk0) new y71().c(str, pk0.class)) != null) {
                    bVar.a.get().l0(pk0Var, null, false);
                    break;
                }
                break;
        }
    }
}

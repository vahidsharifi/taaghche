package defpackage;

import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.worker.myworkers.KeepUpdateWorker;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uy1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uy1(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                fh3 fh3Var = (fh3) this.c;
                int i = MainActivity.s0;
                mainActivity.e.o(fh3Var);
                List<em1> list = fh3Var.itemsOnDesk;
                if (list != null && list.size() > 0) {
                    mainActivity.f.h(fh3Var.itemsOnDesk.get(0).bookId);
                }
                ((he0) mainActivity.a.c).C(fh3Var.itemsOnDesk);
                break;
            case 1:
                rw3 rw3Var = (rw3) this.b;
                String str = (String) this.c;
                kb.f(rw3Var, "this$0");
                kb.f(str, "$url");
                rw3Var.b.a();
                rw3Var.b.c(str);
                break;
            default:
                KeepUpdateWorker.a aVar = (KeepUpdateWorker.a) this.b;
                KeepUpdateWorker.this.b((xl2) this.c);
                break;
        }
    }
}

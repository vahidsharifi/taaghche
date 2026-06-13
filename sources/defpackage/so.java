package defpackage;

import defpackage.dk3;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class so implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ so(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                to toVar = (to) this.b;
                boolean z = to.l0;
                if (toVar.getUserVisibleHint() && toVar.isAdded()) {
                    ((MainActivity) toVar.h).z0(toVar.W);
                    break;
                }
                break;
            case 1:
                dy dyVar = (dy) this.b;
                int i = dy.s;
                if (dyVar.isAdded()) {
                    dyVar.h.M();
                }
                break;
            default:
                dk3.e eVar = (dk3.e) this.b;
                dk3.this.k();
                if (!dk3.this.h.a.getBoolean("BOOKMARK_MESSAGE_FLAG", false)) {
                    MainActivity mainActivity = dk3.this.j;
                    mainActivity.U(null, mainActivity.getString(R.string.bookmark_hint_description), null, null);
                    z6.b(dk3.this.h.a, "BOOKMARK_MESSAGE_FLAG", true);
                }
                break;
        }
    }
}

package defpackage;

import defpackage.wm;
import java.util.Iterator;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes2.dex */
public final class vm implements Callback<fo> {
    public final /* synthetic */ wm a;

    public vm(wm wmVar) {
        this.a = wmVar;
    }

    public final void a() {
        wm wmVar = this.a;
        wmVar.d = false;
        Iterator<wm.a> it = wmVar.e.iterator();
        while (it.hasNext()) {
            it.next().o();
        }
    }

    @Override // retrofit.Callback
    public final void failure(RetrofitError retrofitError) {
        a();
    }

    @Override // retrofit.Callback
    public final void success(fo foVar, Response response) {
        fo foVar2 = foVar;
        if (foVar2 == null || foVar2.book == null) {
            a();
            return;
        }
        wm wmVar = this.a;
        wmVar.c = foVar2;
        wmVar.d = false;
        Iterator<wm.a> it = wmVar.e.iterator();
        while (it.hasNext()) {
            it.next().p(wmVar.c);
        }
    }
}

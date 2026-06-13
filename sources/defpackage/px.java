package defpackage;

import ir.mservices.mybook.adapters.a;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes2.dex */
public final class px implements Callback<sx> {
    public final /* synthetic */ a a;

    public px(a aVar) {
        this.a = aVar;
    }

    @Override // retrofit.Callback
    public final void failure(RetrofitError retrofitError) {
        this.a.g();
    }

    @Override // retrofit.Callback
    public final void success(sx sxVar, Response response) {
        hy[] hyVarArr;
        sx sxVar2 = sxVar;
        if (sxVar2 == null || (hyVarArr = sxVar2.quicklinks) == null) {
            this.a.g();
            return;
        }
        for (hy hyVar : hyVarArr) {
            if (this.a.f.get(hyVar.id) == null) {
                this.a.f.put(hyVar.id, hyVar);
                hy hyVar2 = this.a.f.get(hyVar.parent);
                if (hyVar2 == null) {
                    hyVar2 = new hy(hyVar.parent, new pk0(), 0, null, null, null, 0);
                    this.a.f.put(hyVar.parent, hyVar2);
                }
                hyVar2.addChild(hyVar);
            } else {
                hy hyVar3 = this.a.f.get(hyVar.id);
                hyVar3.setDestination(hyVar.getDestination());
                hyVar3.parent = hyVar.parent;
                hyVar3.title = hyVar.title;
                hyVar3.color = hyVar.color;
                hyVar3.iconUrl = hyVar.iconUrl;
            }
        }
        a aVar = this.a;
        aVar.e(aVar.f.get(0));
    }
}

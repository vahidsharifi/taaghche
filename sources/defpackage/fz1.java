package defpackage;

import android.util.SparseArray;
import ir.mservices.mybook.core.MainActivity;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes2.dex */
public final class fz1 implements Callback<sx> {
    public final /* synthetic */ MainActivity a;

    public fz1(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    @Override // retrofit.Callback
    public final void failure(RetrofitError retrofitError) {
    }

    @Override // retrofit.Callback
    public final void success(sx sxVar, Response response) {
        sx sxVar2 = sxVar;
        MainActivity mainActivity = this.a;
        int i = MainActivity.s0;
        mainActivity.getClass();
        if (sxVar2 == null || sxVar2.quicklinks == null) {
            return;
        }
        mainActivity.b0 = new SparseArray<>();
        for (hy hyVar : sxVar2.quicklinks) {
            if (mainActivity.b0.get(hyVar.id) == null) {
                mainActivity.b0.put(hyVar.id, hyVar);
                hy hyVar2 = mainActivity.b0.get(hyVar.parent);
                if (hyVar2 == null) {
                    hyVar2 = new hy(hyVar.parent, new pk0(), 0, null, null, null, 0);
                    mainActivity.b0.put(hyVar.parent, hyVar2);
                }
                hyVar2.addChild(hyVar);
            } else {
                hy hyVar3 = mainActivity.b0.get(hyVar.id);
                hyVar3.setDestination(hyVar.getDestination());
                hyVar3.parent = hyVar.parent;
                hyVar3.title = hyVar.title;
                hyVar3.color = hyVar.color;
                hyVar3.iconUrl = hyVar.iconUrl;
            }
        }
    }
}

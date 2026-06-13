package defpackage;

import androidx.paging.PagingSource;
import com.google.firebase.crashlytics.CrashlyticsAnalyticsListener;

/* JADX INFO: loaded from: classes2.dex */
public final class il1 extends zj<jl1> {
    public final w8 a;
    public final y31<Integer, jq3> b;

    /* JADX WARN: Multi-variable type inference failed */
    public il1(w8 w8Var, y31<? super Integer, jq3> y31Var) {
        kb.f(w8Var, "apiProvider");
        this.a = w8Var;
        this.b = y31Var;
    }

    @Override // androidx.paging.rxjava2.RxPagingSource
    public final ob3<PagingSource.LoadResult<String, jl1>> loadSingle(PagingSource.LoadParams<String> loadParams) {
        kb.f(loadParams, CrashlyticsAnalyticsListener.EVENT_PARAMS_KEY);
        String key = loadParams.getKey();
        if (key == null) {
            key = "0";
        }
        return new xb3(new ub3(this.a.c().c(key).c(c23.c), new gg0(this, key)));
    }
}

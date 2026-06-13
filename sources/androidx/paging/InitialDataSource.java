package androidx.paging;

import androidx.paging.PageKeyedDataSource;
import com.google.firebase.crashlytics.CrashlyticsAnalyticsListener;
import defpackage.bq0;
import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
public final class InitialDataSource<K, V> extends PageKeyedDataSource<K, V> {
    @Override // androidx.paging.PageKeyedDataSource
    public void loadAfter(PageKeyedDataSource.LoadParams<K> loadParams, PageKeyedDataSource.LoadCallback<K, V> loadCallback) {
        kb.f(loadParams, CrashlyticsAnalyticsListener.EVENT_PARAMS_KEY);
        kb.f(loadCallback, "callback");
        loadCallback.onResult(bq0.a, null);
    }

    @Override // androidx.paging.PageKeyedDataSource
    public void loadBefore(PageKeyedDataSource.LoadParams<K> loadParams, PageKeyedDataSource.LoadCallback<K, V> loadCallback) {
        kb.f(loadParams, CrashlyticsAnalyticsListener.EVENT_PARAMS_KEY);
        kb.f(loadCallback, "callback");
        loadCallback.onResult(bq0.a, null);
    }

    @Override // androidx.paging.PageKeyedDataSource
    public void loadInitial(PageKeyedDataSource.LoadInitialParams<K> loadInitialParams, PageKeyedDataSource.LoadInitialCallback<K, V> loadInitialCallback) {
        kb.f(loadInitialParams, CrashlyticsAnalyticsListener.EVENT_PARAMS_KEY);
        kb.f(loadInitialCallback, "callback");
        loadInitialCallback.onResult(bq0.a, 0, 0, null, null);
    }
}

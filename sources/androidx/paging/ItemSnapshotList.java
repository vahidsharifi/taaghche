package androidx.paging;

import androidx.annotation.IntRange;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.a0;
import defpackage.kb;
import defpackage.wc0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ItemSnapshotList<T> extends a0<T> {
    private final List<T> items;
    private final int placeholdersAfter;
    private final int placeholdersBefore;

    /* JADX WARN: Multi-variable type inference failed */
    public ItemSnapshotList(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i, @IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i2, List<? extends T> list) {
        kb.f(list, FirebaseAnalytics.Param.ITEMS);
        this.placeholdersBefore = i;
        this.placeholdersAfter = i2;
        this.items = list;
    }

    @Override // defpackage.a0, java.util.List
    public T get(int i) {
        if (i >= 0 && i < this.placeholdersBefore) {
            return null;
        }
        int i2 = this.placeholdersBefore;
        if (i < this.items.size() + i2 && i2 <= i) {
            return this.items.get(i - this.placeholdersBefore);
        }
        if (i < size() && this.items.size() + this.placeholdersBefore <= i) {
            return null;
        }
        StringBuilder sbE = wc0.e("Illegal attempt to access index ", i, " in ItemSnapshotList of size ");
        sbE.append(size());
        throw new IndexOutOfBoundsException(sbE.toString());
    }

    public final List<T> getItems() {
        return this.items;
    }

    public final int getPlaceholdersAfter() {
        return this.placeholdersAfter;
    }

    public final int getPlaceholdersBefore() {
        return this.placeholdersBefore;
    }

    @Override // defpackage.a0, defpackage.n
    public int getSize() {
        return this.items.size() + this.placeholdersBefore + this.placeholdersAfter;
    }
}

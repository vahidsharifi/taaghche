package androidx.paging;

import androidx.annotation.IntRange;
import androidx.paging.PagingSource;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.fm1;
import defpackage.j50;
import defpackage.kb;
import defpackage.m41;
import defpackage.p12;
import defpackage.ui1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class PagingState<Key, Value> {
    private final Integer anchorPosition;
    private final PagingConfig config;
    private final int leadingPlaceholderCount;
    private final List<PagingSource.LoadResult.Page<Key, Value>> pages;

    public PagingState(List<PagingSource.LoadResult.Page<Key, Value>> list, Integer num, PagingConfig pagingConfig, @IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i) {
        kb.f(list, "pages");
        kb.f(pagingConfig, "config");
        this.pages = list;
        this.anchorPosition = num;
        this.config = pagingConfig;
        this.leadingPlaceholderCount = i;
    }

    public final <T> T anchorPositionToPagedIndices$paging_common(int i, m41<? super Integer, ? super Integer, ? extends T> m41Var) {
        kb.f(m41Var, "block");
        int size = i - this.leadingPlaceholderCount;
        int i2 = 0;
        while (i2 < fm1.j(getPages()) && size > fm1.j(getPages().get(i2).getData())) {
            size -= getPages().get(i2).getData().size();
            i2++;
        }
        return m41Var.mo4invoke(Integer.valueOf(i2), Integer.valueOf(size));
    }

    public final Value closestItemToPosition(int i) {
        boolean z;
        List<PagingSource.LoadResult.Page<Key, Value>> list = this.pages;
        int i2 = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            z = true;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((PagingSource.LoadResult.Page) it.next()).getData().isEmpty()) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        if (z) {
            return null;
        }
        int size = i - this.leadingPlaceholderCount;
        while (i2 < fm1.j(getPages()) && size > fm1.j(getPages().get(i2).getData())) {
            size -= getPages().get(i2).getData().size();
            i2++;
        }
        Iterator<T> it2 = getPages().iterator();
        while (it2.hasNext()) {
            PagingSource.LoadResult.Page page = (PagingSource.LoadResult.Page) it2.next();
            if (!page.getData().isEmpty()) {
                List<PagingSource.LoadResult.Page<Key, Value>> pages = getPages();
                ListIterator<PagingSource.LoadResult.Page<Key, Value>> listIterator = pages.listIterator(pages.size());
                while (listIterator.hasPrevious()) {
                    PagingSource.LoadResult.Page<Key, Value> pagePrevious = listIterator.previous();
                    if (!pagePrevious.getData().isEmpty()) {
                        return size < 0 ? (Value) j50.v(page.getData()) : (i2 != fm1.j(getPages()) || size <= fm1.j(((PagingSource.LoadResult.Page) j50.z(getPages())).getData())) ? getPages().get(i2).getData().get(size) : (Value) j50.z(pagePrevious.getData());
                    }
                }
                throw new NoSuchElementException("List contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PagingSource.LoadResult.Page<Key, Value> closestPageToPosition(int i) {
        List<PagingSource.LoadResult.Page<Key, Value>> list = this.pages;
        int i2 = 0;
        boolean z = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!((PagingSource.LoadResult.Page) it.next()).getData().isEmpty()) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            return null;
        }
        int size = i - this.leadingPlaceholderCount;
        while (i2 < fm1.j(getPages()) && size > fm1.j(getPages().get(i2).getData())) {
            size -= getPages().get(i2).getData().size();
            i2++;
        }
        return size < 0 ? (PagingSource.LoadResult.Page) j50.v(getPages()) : getPages().get(i2);
    }

    public boolean equals(Object obj) {
        if (obj instanceof PagingState) {
            PagingState pagingState = (PagingState) obj;
            if (kb.a(this.pages, pagingState.pages) && kb.a(this.anchorPosition, pagingState.anchorPosition) && kb.a(this.config, pagingState.config) && this.leadingPlaceholderCount == pagingState.leadingPlaceholderCount) {
                return true;
            }
        }
        return false;
    }

    public final Value firstItemOrNull() {
        Object next;
        List<Value> data;
        Iterator<T> it = this.pages.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!((PagingSource.LoadResult.Page) next).getData().isEmpty()) {
                break;
            }
        }
        PagingSource.LoadResult.Page page = (PagingSource.LoadResult.Page) next;
        if (page == null || (data = page.getData()) == null || data.isEmpty()) {
            return null;
        }
        return data.get(0);
    }

    public final Integer getAnchorPosition() {
        return this.anchorPosition;
    }

    public final PagingConfig getConfig() {
        return this.config;
    }

    public final List<PagingSource.LoadResult.Page<Key, Value>> getPages() {
        return this.pages;
    }

    public int hashCode() {
        int iHashCode = this.pages.hashCode();
        Integer num = this.anchorPosition;
        return this.config.hashCode() + iHashCode + (num != null ? num.hashCode() : 0) + this.leadingPlaceholderCount;
    }

    public final boolean isEmpty() {
        List<PagingSource.LoadResult.Page<Key, Value>> list = this.pages;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((PagingSource.LoadResult.Page) it.next()).getData().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public final Value lastItemOrNull() {
        PagingSource.LoadResult.Page<Key, Value> pagePrevious;
        List<Value> data;
        List<PagingSource.LoadResult.Page<Key, Value>> list = this.pages;
        ListIterator<PagingSource.LoadResult.Page<Key, Value>> listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                pagePrevious = null;
                break;
            }
            pagePrevious = listIterator.previous();
            if (!pagePrevious.getData().isEmpty()) {
                break;
            }
        }
        PagingSource.LoadResult.Page<Key, Value> page = pagePrevious;
        if (page == null || (data = page.getData()) == null) {
            return null;
        }
        return (Value) j50.A(data);
    }

    public String toString() {
        StringBuilder sbA = p12.a("PagingState(pages=");
        sbA.append(this.pages);
        sbA.append(", anchorPosition=");
        sbA.append(this.anchorPosition);
        sbA.append(", config=");
        sbA.append(this.config);
        sbA.append(", leadingPlaceholderCount=");
        return ui1.a(sbA, this.leadingPlaceholderCount, ')');
    }
}

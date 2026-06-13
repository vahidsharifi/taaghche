package androidx.paging;

import androidx.annotation.CheckResult;
import androidx.paging.LoadState;
import androidx.paging.PageEvent;
import androidx.paging.PagingSource;
import androidx.paging.ViewportHint;
import defpackage.ah0;
import defpackage.d01;
import defpackage.fm1;
import defpackage.ic;
import defpackage.ie0;
import defpackage.j50;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.oa0;
import defpackage.p12;
import defpackage.pz;
import defpackage.tz0;
import defpackage.vz0;
import defpackage.x52;
import defpackage.x90;
import defpackage.xh3;
import defpackage.y31;
import defpackage.z90;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes.dex */
public final class PageFetcherSnapshotState<Key, Value> {
    private final List<PagingSource.LoadResult.Page<Key, Value>> _pages;
    private int _placeholdersAfter;
    private int _placeholdersBefore;
    private int appendGenerationId;
    private final pz<Integer> appendGenerationIdCh;
    private final PagingConfig config;
    private final Map<LoadType, ViewportHint> failedHintsByLoadType;
    private int initialPageIndex;
    private final List<PagingSource.LoadResult.Page<Key, Value>> pages;
    private int prependGenerationId;
    private final pz<Integer> prependGenerationIdCh;
    private MutableLoadStateCollection sourceLoadStates;

    public static final class Holder<Key, Value> {
        private final PagingConfig config;
        private final x52 lock;
        private final PageFetcherSnapshotState<Key, Value> state;

        @ie0(c = "androidx.paging.PageFetcherSnapshotState$Holder", f = "PageFetcherSnapshotState.kt", l = {403}, m = "withLock")
        public static final class a<T> extends z90 {
            public Holder a;
            public y31 b;
            public x52 c;
            public /* synthetic */ Object d;
            public final /* synthetic */ Holder<Key, Value> e;
            public int f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Holder<Key, Value> holder, x90<? super a> x90Var) {
                super(x90Var);
                this.e = holder;
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) {
                this.d = obj;
                this.f |= Integer.MIN_VALUE;
                return this.e.withLock(null, this);
            }
        }

        public Holder(PagingConfig pagingConfig) {
            kb.f(pagingConfig, "config");
            this.config = pagingConfig;
            this.lock = oa0.b();
            this.state = new PageFetcherSnapshotState<>(pagingConfig, null);
        }

        private final <T> Object withLock$$forInline(y31<? super PageFetcherSnapshotState<Key, Value>, ? extends T> y31Var, x90<? super T> x90Var) {
            x52 x52Var = this.lock;
            x52Var.a(x90Var);
            try {
                return y31Var.invoke(this.state);
            } finally {
                x52Var.b(null);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final <T> java.lang.Object withLock(defpackage.y31<? super androidx.paging.PageFetcherSnapshotState<Key, Value>, ? extends T> r6, defpackage.x90<? super T> r7) throws java.lang.Throwable {
            /*
                r5 = this;
                boolean r0 = r7 instanceof androidx.paging.PageFetcherSnapshotState.Holder.a
                if (r0 == 0) goto L13
                r0 = r7
                androidx.paging.PageFetcherSnapshotState$Holder$a r0 = (androidx.paging.PageFetcherSnapshotState.Holder.a) r0
                int r1 = r0.f
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f = r1
                goto L18
            L13:
                androidx.paging.PageFetcherSnapshotState$Holder$a r0 = new androidx.paging.PageFetcherSnapshotState$Holder$a
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.d
                ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                int r2 = r0.f
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L38
                if (r2 != r4) goto L30
                x52 r6 = r0.c
                y31 r1 = r0.b
                androidx.paging.PageFetcherSnapshotState$Holder r0 = r0.a
                defpackage.jk2.r(r7)
                r7 = r6
                r6 = r1
                goto L4f
            L30:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L38:
                defpackage.jk2.r(r7)
                x52 r7 = access$getLock$p(r5)
                r0.a = r5
                r0.b = r6
                r0.c = r7
                r0.f = r4
                java.lang.Object r0 = r7.a(r0)
                if (r0 != r1) goto L4e
                return r1
            L4e:
                r0 = r5
            L4f:
                androidx.paging.PageFetcherSnapshotState r0 = access$getState$p(r0)     // Catch: java.lang.Throwable -> L5b
                java.lang.Object r6 = r6.invoke(r0)     // Catch: java.lang.Throwable -> L5b
                r7.b(r3)
                return r6
            L5b:
                r6 = move-exception
                r7.b(r3)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshotState.Holder.withLock(y31, x90):java.lang.Object");
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoadType.values().length];
            iArr[LoadType.REFRESH.ordinal()] = 1;
            iArr[LoadType.PREPEND.ordinal()] = 2;
            iArr[LoadType.APPEND.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @ie0(c = "androidx.paging.PageFetcherSnapshotState$consumeAppendGenerationIdAsFlow$1", f = "PageFetcherSnapshotState.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<vz0<? super Integer>, x90<? super jq3>, Object> {
        public final /* synthetic */ PageFetcherSnapshotState<Key, Value> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PageFetcherSnapshotState<Key, Value> pageFetcherSnapshotState, x90<? super a> x90Var) {
            super(2, x90Var);
            this.a = pageFetcherSnapshotState;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new a(this.a, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(vz0<? super Integer> vz0Var, x90<? super jq3> x90Var) throws Throwable {
            a aVar = (a) create(vz0Var, x90Var);
            jq3 jq3Var = jq3.a;
            aVar.invokeSuspend(jq3Var);
            return jq3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            ((PageFetcherSnapshotState) this.a).appendGenerationIdCh.mo20trySendJP2dKIU(new Integer(((PageFetcherSnapshotState) this.a).appendGenerationId));
            return jq3.a;
        }
    }

    @ie0(c = "androidx.paging.PageFetcherSnapshotState$consumePrependGenerationIdAsFlow$1", f = "PageFetcherSnapshotState.kt", l = {}, m = "invokeSuspend")
    public static final class b extends xh3 implements m41<vz0<? super Integer>, x90<? super jq3>, Object> {
        public final /* synthetic */ PageFetcherSnapshotState<Key, Value> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(PageFetcherSnapshotState<Key, Value> pageFetcherSnapshotState, x90<? super b> x90Var) {
            super(2, x90Var);
            this.a = pageFetcherSnapshotState;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new b(this.a, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(vz0<? super Integer> vz0Var, x90<? super jq3> x90Var) throws Throwable {
            b bVar = (b) create(vz0Var, x90Var);
            jq3 jq3Var = jq3.a;
            bVar.invokeSuspend(jq3Var);
            return jq3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            ((PageFetcherSnapshotState) this.a).prependGenerationIdCh.mo20trySendJP2dKIU(new Integer(((PageFetcherSnapshotState) this.a).prependGenerationId));
            return jq3.a;
        }
    }

    private PageFetcherSnapshotState(PagingConfig pagingConfig) {
        this.config = pagingConfig;
        ArrayList arrayList = new ArrayList();
        this._pages = arrayList;
        this.pages = arrayList;
        this.prependGenerationIdCh = ic.a(-1, null, 6);
        this.appendGenerationIdCh = ic.a(-1, null, 6);
        this.failedHintsByLoadType = new LinkedHashMap();
        MutableLoadStateCollection mutableLoadStateCollection = new MutableLoadStateCollection();
        mutableLoadStateCollection.set(LoadType.REFRESH, LoadState.Loading.INSTANCE);
        this.sourceLoadStates = mutableLoadStateCollection;
    }

    public /* synthetic */ PageFetcherSnapshotState(PagingConfig pagingConfig, ah0 ah0Var) {
        this(pagingConfig);
    }

    public final tz0<Integer> consumeAppendGenerationIdAsFlow() {
        return new d01(new a(this, null), jk2.j(this.appendGenerationIdCh));
    }

    public final tz0<Integer> consumePrependGenerationIdAsFlow() {
        return new d01(new b(this, null), jk2.j(this.prependGenerationIdCh));
    }

    public final PagingState<Key, Value> currentPagingState$paging_common(ViewportHint.Access access) {
        Integer numValueOf;
        List listF = j50.F(this.pages);
        if (access == null) {
            numValueOf = null;
        } else {
            int placeholdersBefore$paging_common = getPlaceholdersBefore$paging_common();
            int i = -getInitialPageIndex$paging_common();
            int iJ = fm1.j(getPages$paging_common()) - getInitialPageIndex$paging_common();
            int pageOffset = access.getPageOffset();
            if (i < pageOffset) {
                int i2 = i;
                while (true) {
                    int i3 = i2 + 1;
                    placeholdersBefore$paging_common += i2 > iJ ? this.config.pageSize : getPages$paging_common().get(getInitialPageIndex$paging_common() + i2).getData().size();
                    if (i3 >= pageOffset) {
                        break;
                    }
                    i2 = i3;
                }
            }
            int indexInPage = access.getIndexInPage() + placeholdersBefore$paging_common;
            if (access.getPageOffset() < i) {
                indexInPage -= this.config.pageSize;
            }
            numValueOf = Integer.valueOf(indexInPage);
        }
        return new PagingState<>(listF, numValueOf, this.config, getPlaceholdersBefore$paging_common());
    }

    public final void drop(PageEvent.Drop<Value> drop) {
        kb.f(drop, "event");
        if (!(drop.getPageCount() <= this.pages.size())) {
            StringBuilder sbA = p12.a("invalid drop count. have ");
            sbA.append(getPages$paging_common().size());
            sbA.append(" but wanted to drop ");
            sbA.append(drop.getPageCount());
            throw new IllegalStateException(sbA.toString().toString());
        }
        this.failedHintsByLoadType.remove(drop.getLoadType());
        this.sourceLoadStates.set(drop.getLoadType(), LoadState.NotLoading.Companion.getIncomplete$paging_common());
        int i = WhenMappings.$EnumSwitchMapping$0[drop.getLoadType().ordinal()];
        if (i != 2) {
            if (i != 3) {
                throw new IllegalArgumentException(kb.l("cannot drop ", drop.getLoadType()));
            }
            int pageCount = drop.getPageCount();
            for (int i2 = 0; i2 < pageCount; i2++) {
                this._pages.remove(getPages$paging_common().size() - 1);
            }
            setPlaceholdersAfter$paging_common(drop.getPlaceholdersRemaining());
            int i3 = this.appendGenerationId + 1;
            this.appendGenerationId = i3;
            this.appendGenerationIdCh.mo20trySendJP2dKIU(Integer.valueOf(i3));
            return;
        }
        int pageCount2 = drop.getPageCount();
        for (int i4 = 0; i4 < pageCount2; i4++) {
            this._pages.remove(0);
        }
        this.initialPageIndex -= drop.getPageCount();
        setPlaceholdersBefore$paging_common(drop.getPlaceholdersRemaining());
        int i5 = this.prependGenerationId + 1;
        this.prependGenerationId = i5;
        this.prependGenerationIdCh.mo20trySendJP2dKIU(Integer.valueOf(i5));
    }

    public final PageEvent.Drop<Value> dropEventOrNull(LoadType loadType, ViewportHint viewportHint) {
        int size;
        kb.f(loadType, "loadType");
        kb.f(viewportHint, "hint");
        PageEvent.Drop<Value> drop = null;
        if (this.config.maxSize == Integer.MAX_VALUE || this.pages.size() <= 2 || getStorageCount$paging_common() <= this.config.maxSize) {
            return null;
        }
        int placeholdersBefore$paging_common = 0;
        if (!(loadType != LoadType.REFRESH)) {
            throw new IllegalArgumentException(kb.l("Drop LoadType must be PREPEND or APPEND, but got ", loadType).toString());
        }
        int i = 0;
        int i2 = 0;
        while (i < this.pages.size() && getStorageCount$paging_common() - i2 > this.config.maxSize) {
            int[] iArr = WhenMappings.$EnumSwitchMapping$0;
            if (iArr[loadType.ordinal()] == 2) {
                size = this.pages.get(i).getData().size();
            } else {
                List<PagingSource.LoadResult.Page<Key, Value>> list = this.pages;
                size = list.get(fm1.j(list) - i).getData().size();
            }
            if (((iArr[loadType.ordinal()] == 2 ? viewportHint.getPresentedItemsBefore() : viewportHint.getPresentedItemsAfter()) - i2) - size < this.config.prefetchDistance) {
                break;
            }
            i2 += size;
            i++;
        }
        if (i != 0) {
            int[] iArr2 = WhenMappings.$EnumSwitchMapping$0;
            int iJ = iArr2[loadType.ordinal()] == 2 ? -this.initialPageIndex : (fm1.j(this.pages) - this.initialPageIndex) - (i - 1);
            int iJ2 = iArr2[loadType.ordinal()] == 2 ? (i - 1) - this.initialPageIndex : fm1.j(this.pages) - this.initialPageIndex;
            if (this.config.enablePlaceholders) {
                placeholdersBefore$paging_common = (loadType == LoadType.PREPEND ? getPlaceholdersBefore$paging_common() : getPlaceholdersAfter$paging_common()) + i2;
            }
            drop = new PageEvent.Drop<>(loadType, iJ, iJ2, placeholdersBefore$paging_common);
        }
        return drop;
    }

    public final int generationId$paging_common(LoadType loadType) {
        kb.f(loadType, "loadType");
        int i = WhenMappings.$EnumSwitchMapping$0[loadType.ordinal()];
        if (i == 1) {
            throw new IllegalArgumentException("Cannot get loadId for loadType: REFRESH");
        }
        if (i == 2) {
            return this.prependGenerationId;
        }
        if (i == 3) {
            return this.appendGenerationId;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Map<LoadType, ViewportHint> getFailedHintsByLoadType$paging_common() {
        return this.failedHintsByLoadType;
    }

    public final int getInitialPageIndex$paging_common() {
        return this.initialPageIndex;
    }

    public final List<PagingSource.LoadResult.Page<Key, Value>> getPages$paging_common() {
        return this.pages;
    }

    public final int getPlaceholdersAfter$paging_common() {
        if (this.config.enablePlaceholders) {
            return this._placeholdersAfter;
        }
        return 0;
    }

    public final int getPlaceholdersBefore$paging_common() {
        if (this.config.enablePlaceholders) {
            return this._placeholdersBefore;
        }
        return 0;
    }

    public final MutableLoadStateCollection getSourceLoadStates$paging_common() {
        return this.sourceLoadStates;
    }

    public final int getStorageCount$paging_common() {
        Iterator<T> it = this.pages.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((PagingSource.LoadResult.Page) it.next()).getData().size();
        }
        return size;
    }

    @CheckResult
    public final boolean insert(int i, LoadType loadType, PagingSource.LoadResult.Page<Key, Value> page) {
        kb.f(loadType, "loadType");
        kb.f(page, "page");
        int i2 = WhenMappings.$EnumSwitchMapping$0[loadType.ordinal()];
        int itemsBefore = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    if (!(!this.pages.isEmpty())) {
                        throw new IllegalStateException("should've received an init before append".toString());
                    }
                    if (i != this.appendGenerationId) {
                        return false;
                    }
                    this._pages.add(page);
                    if (page.getItemsAfter() == Integer.MIN_VALUE) {
                        int placeholdersAfter$paging_common = getPlaceholdersAfter$paging_common() - page.getData().size();
                        if (placeholdersAfter$paging_common >= 0) {
                            itemsBefore = placeholdersAfter$paging_common;
                        }
                    } else {
                        itemsBefore = page.getItemsAfter();
                    }
                    setPlaceholdersAfter$paging_common(itemsBefore);
                    this.failedHintsByLoadType.remove(LoadType.APPEND);
                }
            } else {
                if (!(!this.pages.isEmpty())) {
                    throw new IllegalStateException("should've received an init before prepend".toString());
                }
                if (i != this.prependGenerationId) {
                    return false;
                }
                this._pages.add(0, page);
                this.initialPageIndex++;
                if (page.getItemsBefore() == Integer.MIN_VALUE) {
                    int placeholdersBefore$paging_common = getPlaceholdersBefore$paging_common() - page.getData().size();
                    if (placeholdersBefore$paging_common >= 0) {
                        itemsBefore = placeholdersBefore$paging_common;
                    }
                } else {
                    itemsBefore = page.getItemsBefore();
                }
                setPlaceholdersBefore$paging_common(itemsBefore);
                this.failedHintsByLoadType.remove(LoadType.PREPEND);
            }
        } else {
            if (!this.pages.isEmpty()) {
                throw new IllegalStateException("cannot receive multiple init calls".toString());
            }
            if (!(i == 0)) {
                throw new IllegalStateException("init loadId must be the initial value, 0".toString());
            }
            this._pages.add(page);
            this.initialPageIndex = 0;
            setPlaceholdersAfter$paging_common(page.getItemsAfter());
            setPlaceholdersBefore$paging_common(page.getItemsBefore());
        }
        return true;
    }

    public final void setPlaceholdersAfter$paging_common(int i) {
        if (i == Integer.MIN_VALUE) {
            i = 0;
        }
        this._placeholdersAfter = i;
    }

    public final void setPlaceholdersBefore$paging_common(int i) {
        if (i == Integer.MIN_VALUE) {
            i = 0;
        }
        this._placeholdersBefore = i;
    }

    public final PageEvent<Value> toPageEvent$paging_common(PagingSource.LoadResult.Page<Key, Value> page, LoadType loadType) {
        kb.f(page, "<this>");
        kb.f(loadType, "loadType");
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i = iArr[loadType.ordinal()];
        int size = 0;
        if (i != 1) {
            if (i == 2) {
                size = 0 - this.initialPageIndex;
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                size = (this.pages.size() - this.initialPageIndex) - 1;
            }
        }
        List listL = fm1.l(new TransformablePage(size, page.getData()));
        int i2 = iArr[loadType.ordinal()];
        if (i2 == 1) {
            return PageEvent.Insert.Companion.Refresh(listL, getPlaceholdersBefore$paging_common(), getPlaceholdersAfter$paging_common(), this.sourceLoadStates.snapshot(), null);
        }
        if (i2 == 2) {
            return PageEvent.Insert.Companion.Prepend(listL, getPlaceholdersBefore$paging_common(), this.sourceLoadStates.snapshot(), null);
        }
        if (i2 == 3) {
            return PageEvent.Insert.Companion.Append(listL, getPlaceholdersAfter$paging_common(), this.sourceLoadStates.snapshot(), null);
        }
        throw new NoWhenBranchMatchedException();
    }
}

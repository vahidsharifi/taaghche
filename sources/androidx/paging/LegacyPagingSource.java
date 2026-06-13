package androidx.paging;

import androidx.annotation.RestrictTo;
import androidx.paging.DataSource;
import androidx.paging.PagingSource;
import defpackage.fm1;
import defpackage.fp1;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.m80;
import defpackage.n41;
import defpackage.p12;
import defpackage.ta0;
import defpackage.ui1;
import defpackage.w31;
import defpackage.w41;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.ya0;
import defpackage.z41;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class LegacyPagingSource<Key, Value> extends PagingSource<Key, Value> {
    private static final c Companion = new c();

    @Deprecated
    private static final int PAGE_SIZE_NOT_SET = Integer.MIN_VALUE;
    private final DataSource<Key, Value> dataSource;
    private final ta0 fetchDispatcher;
    private int pageSize;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DataSource.KeyType.values().length];
            iArr[DataSource.KeyType.POSITIONAL.ordinal()] = 1;
            iArr[DataSource.KeyType.PAGE_KEYED.ordinal()] = 2;
            iArr[DataSource.KeyType.ITEM_KEYED.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ class a implements DataSource.InvalidatedCallback, w41 {
        public final /* synthetic */ LegacyPagingSource<Key, Value> a;

        public a(LegacyPagingSource<Key, Value> legacyPagingSource) {
            this.a = legacyPagingSource;
        }

        @Override // defpackage.w41
        public final n41<?> a() {
            return new z41(0, this.a, LegacyPagingSource.class, "invalidate", "invalidate()V");
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof DataSource.InvalidatedCallback) && (obj instanceof w41)) {
                return kb.a(a(), ((w41) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // androidx.paging.DataSource.InvalidatedCallback
        public final void onInvalidated() {
            this.a.invalidate();
        }
    }

    public static final class b extends fp1 implements w31<jq3> {
        public final /* synthetic */ LegacyPagingSource<Key, Value> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LegacyPagingSource<Key, Value> legacyPagingSource) {
            super(0);
            this.a = legacyPagingSource;
        }

        @Override // defpackage.w31
        public final jq3 invoke() {
            this.a.getDataSource$paging_common().removeInvalidatedCallback(new androidx.paging.a(this.a));
            this.a.getDataSource$paging_common().invalidate();
            return jq3.a;
        }
    }

    public static final class c {
    }

    @ie0(c = "androidx.paging.LegacyPagingSource$load$2", f = "LegacyPagingSource.kt", l = {111}, m = "invokeSuspend")
    public static final class d extends xh3 implements m41<xa0, x90<? super PagingSource.LoadResult.Page<Key, Value>>, Object> {
        public int a;
        public final /* synthetic */ LegacyPagingSource<Key, Value> b;
        public final /* synthetic */ DataSource.Params<Key> c;
        public final /* synthetic */ PagingSource.LoadParams<Key> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(LegacyPagingSource<Key, Value> legacyPagingSource, DataSource.Params<Key> params, PagingSource.LoadParams<Key> loadParams, x90<? super d> x90Var) {
            super(2, x90Var);
            this.b = legacyPagingSource;
            this.c = params;
            this.d = loadParams;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new d(this.b, this.c, this.d, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, Object obj) {
            return ((d) create(xa0Var, (x90) obj)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                DataSource<Key, Value> dataSource$paging_common = this.b.getDataSource$paging_common();
                DataSource.Params<Key> params = this.c;
                this.a = 1;
                obj = dataSource$paging_common.load$paging_common(params, this);
                if (obj == ya0Var) {
                    return ya0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
            }
            PagingSource.LoadParams<Key> loadParams = this.d;
            DataSource.BaseResult baseResult = (DataSource.BaseResult) obj;
            List<Value> list = baseResult.data;
            return new PagingSource.LoadResult.Page(list, (list.isEmpty() && (loadParams instanceof PagingSource.LoadParams.Prepend)) ? null : baseResult.getPrevKey(), (baseResult.data.isEmpty() && (loadParams instanceof PagingSource.LoadParams.Append)) ? null : baseResult.getNextKey(), baseResult.getItemsBefore(), baseResult.getItemsAfter());
        }
    }

    public LegacyPagingSource(ta0 ta0Var, DataSource<Key, Value> dataSource) {
        kb.f(ta0Var, "fetchDispatcher");
        kb.f(dataSource, "dataSource");
        this.fetchDispatcher = ta0Var;
        this.dataSource = dataSource;
        this.pageSize = Integer.MIN_VALUE;
        dataSource.addInvalidatedCallback(new a(this));
        registerInvalidatedCallback(new b(this));
    }

    private final int guessPageSize(PagingSource.LoadParams<Key> loadParams) {
        return ((loadParams instanceof PagingSource.LoadParams.Refresh) && loadParams.getLoadSize() % 3 == 0) ? loadParams.getLoadSize() / 3 : loadParams.getLoadSize();
    }

    public final DataSource<Key, Value> getDataSource$paging_common() {
        return this.dataSource;
    }

    @Override // androidx.paging.PagingSource
    public boolean getJumpingSupported() {
        return this.dataSource.getType$paging_common() == DataSource.KeyType.POSITIONAL;
    }

    @Override // androidx.paging.PagingSource
    public Key getRefreshKey(PagingState<Key, Value> pagingState) {
        Key prevKey;
        Value valueClosestItemToPosition;
        kb.f(pagingState, "state");
        int i = WhenMappings.$EnumSwitchMapping$0[this.dataSource.getType$paging_common().ordinal()];
        if (i != 1) {
            if (i == 2) {
                return null;
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Integer anchorPosition = pagingState.getAnchorPosition();
            if (anchorPosition == null || (valueClosestItemToPosition = pagingState.closestItemToPosition(anchorPosition.intValue())) == null) {
                return null;
            }
            return getDataSource$paging_common().getKeyInternal$paging_common(valueClosestItemToPosition);
        }
        Integer anchorPosition2 = pagingState.getAnchorPosition();
        if (anchorPosition2 == null) {
            return null;
        }
        int iIntValue = anchorPosition2.intValue();
        int size = iIntValue - ((PagingState) pagingState).leadingPlaceholderCount;
        for (int i2 = 0; i2 < fm1.j(pagingState.getPages()) && size > fm1.j(pagingState.getPages().get(i2).getData()); i2++) {
            size -= pagingState.getPages().get(i2).getData().size();
        }
        PagingSource.LoadResult.Page<Key, Value> pageClosestPageToPosition = pagingState.closestPageToPosition(iIntValue);
        if (pageClosestPageToPosition == null || (prevKey = pageClosestPageToPosition.getPrevKey()) == null) {
            prevKey = (Key) 0;
        }
        return (Key) Integer.valueOf(prevKey.intValue() + size);
    }

    @Override // androidx.paging.PagingSource
    public Object load(PagingSource.LoadParams<Key> loadParams, x90<? super PagingSource.LoadResult<Key, Value>> x90Var) {
        LoadType loadType;
        if (loadParams instanceof PagingSource.LoadParams.Refresh) {
            loadType = LoadType.REFRESH;
        } else if (loadParams instanceof PagingSource.LoadParams.Append) {
            loadType = LoadType.APPEND;
        } else {
            if (!(loadParams instanceof PagingSource.LoadParams.Prepend)) {
                throw new NoWhenBranchMatchedException();
            }
            loadType = LoadType.PREPEND;
        }
        LoadType loadType2 = loadType;
        if (this.pageSize == Integer.MIN_VALUE) {
            System.out.println((Object) "WARNING: pageSize on the LegacyPagingSource is not set.\nWhen using legacy DataSource / DataSourceFactory with Paging3, page size\nshould've been set by the paging library but it is not set yet.\n\nIf you are seeing this message in tests where you are testing DataSource\nin isolation (without a Pager), it is expected and page size will be estimated\nbased on parameters.\n\nIf you are seeing this message despite using a Pager, please file a bug:\nhttps://issuetracker.google.com/issues/new?component=413106");
            this.pageSize = guessPageSize(loadParams);
        }
        return m80.k(this.fetchDispatcher, new d(this, new DataSource.Params(loadType2, loadParams.getKey(), loadParams.getLoadSize(), loadParams.getPlaceholdersEnabled(), this.pageSize), loadParams, null), x90Var);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void setPageSize(int i) {
        int i2 = this.pageSize;
        if (!(i2 == Integer.MIN_VALUE || i == i2)) {
            throw new IllegalStateException(ui1.a(p12.a("Page size is already set to "), this.pageSize, '.').toString());
        }
        this.pageSize = i;
    }
}

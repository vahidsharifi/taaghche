package androidx.paging;

import androidx.paging.LoadState;
import defpackage.ah0;
import defpackage.fm1;
import defpackage.g50;
import defpackage.ie0;
import defpackage.kb;
import defpackage.m41;
import defpackage.p12;
import defpackage.ui1;
import defpackage.x90;
import defpackage.y31;
import defpackage.z90;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class PageEvent<T> {

    public static final class Drop<T> extends PageEvent<T> {
        private final LoadType loadType;
        private final int maxPageOffset;
        private final int minPageOffset;
        private final int placeholdersRemaining;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Drop(LoadType loadType, int i, int i2, int i3) {
            super(null);
            kb.f(loadType, "loadType");
            this.loadType = loadType;
            this.minPageOffset = i;
            this.maxPageOffset = i2;
            this.placeholdersRemaining = i3;
            if (!(loadType != LoadType.REFRESH)) {
                throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND".toString());
            }
            if (!(getPageCount() > 0)) {
                throw new IllegalArgumentException(kb.l("Drop count must be > 0, but was ", Integer.valueOf(getPageCount())).toString());
            }
            if (!(i3 >= 0)) {
                throw new IllegalArgumentException(kb.l("Invalid placeholdersRemaining ", Integer.valueOf(getPlaceholdersRemaining())).toString());
            }
        }

        public static /* synthetic */ Drop copy$default(Drop drop, LoadType loadType, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                loadType = drop.loadType;
            }
            if ((i4 & 2) != 0) {
                i = drop.minPageOffset;
            }
            if ((i4 & 4) != 0) {
                i2 = drop.maxPageOffset;
            }
            if ((i4 & 8) != 0) {
                i3 = drop.placeholdersRemaining;
            }
            return drop.copy(loadType, i, i2, i3);
        }

        public final LoadType component1() {
            return this.loadType;
        }

        public final int component2() {
            return this.minPageOffset;
        }

        public final int component3() {
            return this.maxPageOffset;
        }

        public final int component4() {
            return this.placeholdersRemaining;
        }

        public final Drop<T> copy(LoadType loadType, int i, int i2, int i3) {
            kb.f(loadType, "loadType");
            return new Drop<>(loadType, i, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Drop)) {
                return false;
            }
            Drop drop = (Drop) obj;
            return this.loadType == drop.loadType && this.minPageOffset == drop.minPageOffset && this.maxPageOffset == drop.maxPageOffset && this.placeholdersRemaining == drop.placeholdersRemaining;
        }

        public final LoadType getLoadType() {
            return this.loadType;
        }

        public final int getMaxPageOffset() {
            return this.maxPageOffset;
        }

        public final int getMinPageOffset() {
            return this.minPageOffset;
        }

        public final int getPageCount() {
            return (this.maxPageOffset - this.minPageOffset) + 1;
        }

        public final int getPlaceholdersRemaining() {
            return this.placeholdersRemaining;
        }

        public int hashCode() {
            return (((((this.loadType.hashCode() * 31) + this.minPageOffset) * 31) + this.maxPageOffset) * 31) + this.placeholdersRemaining;
        }

        public String toString() {
            StringBuilder sbA = p12.a("Drop(loadType=");
            sbA.append(this.loadType);
            sbA.append(", minPageOffset=");
            sbA.append(this.minPageOffset);
            sbA.append(", maxPageOffset=");
            sbA.append(this.maxPageOffset);
            sbA.append(", placeholdersRemaining=");
            return ui1.a(sbA, this.placeholdersRemaining, ')');
        }
    }

    public static final class Insert<T> extends PageEvent<T> {
        public static final Companion Companion;
        private static final Insert<Object> EMPTY_REFRESH_LOCAL;
        private final LoadType loadType;
        private final LoadStates mediatorLoadStates;
        private final List<TransformablePage<T>> pages;
        private final int placeholdersAfter;
        private final int placeholdersBefore;
        private final LoadStates sourceLoadStates;

        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(ah0 ah0Var) {
                this();
            }

            public static /* synthetic */ Insert Append$default(Companion companion, List list, int i, LoadStates loadStates, LoadStates loadStates2, int i2, Object obj) {
                if ((i2 & 8) != 0) {
                    loadStates2 = null;
                }
                return companion.Append(list, i, loadStates, loadStates2);
            }

            public static /* synthetic */ Insert Prepend$default(Companion companion, List list, int i, LoadStates loadStates, LoadStates loadStates2, int i2, Object obj) {
                if ((i2 & 8) != 0) {
                    loadStates2 = null;
                }
                return companion.Prepend(list, i, loadStates, loadStates2);
            }

            public static /* synthetic */ Insert Refresh$default(Companion companion, List list, int i, int i2, LoadStates loadStates, LoadStates loadStates2, int i3, Object obj) {
                if ((i3 & 16) != 0) {
                    loadStates2 = null;
                }
                return companion.Refresh(list, i, i2, loadStates, loadStates2);
            }

            public final <T> Insert<T> Append(List<TransformablePage<T>> list, int i, LoadStates loadStates, LoadStates loadStates2) {
                kb.f(list, "pages");
                kb.f(loadStates, "sourceLoadStates");
                return new Insert<>(LoadType.APPEND, list, -1, i, loadStates, loadStates2, null);
            }

            public final <T> Insert<T> Prepend(List<TransformablePage<T>> list, int i, LoadStates loadStates, LoadStates loadStates2) {
                kb.f(list, "pages");
                kb.f(loadStates, "sourceLoadStates");
                return new Insert<>(LoadType.PREPEND, list, i, -1, loadStates, loadStates2, null);
            }

            public final <T> Insert<T> Refresh(List<TransformablePage<T>> list, int i, int i2, LoadStates loadStates, LoadStates loadStates2) {
                kb.f(list, "pages");
                kb.f(loadStates, "sourceLoadStates");
                return new Insert<>(LoadType.REFRESH, list, i, i2, loadStates, loadStates2, null);
            }

            public final Insert<Object> getEMPTY_REFRESH_LOCAL() {
                return Insert.EMPTY_REFRESH_LOCAL;
            }
        }

        @ie0(c = "androidx.paging.PageEvent$Insert", f = "PageEvent.kt", l = {104}, m = "filter")
        public static final class a extends z90 {
            public m41 a;
            public Insert b;
            public LoadType c;
            public Collection d;
            public Iterator e;
            public TransformablePage f;
            public List g;
            public List h;
            public Iterator i;
            public Object j;
            public Collection k;
            public int l;
            public int m;
            public /* synthetic */ Object n;
            public final /* synthetic */ Insert<T> o;
            public int p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Insert<T> insert, x90<? super a> x90Var) {
                super(x90Var);
                this.o = insert;
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) {
                this.n = obj;
                this.p |= Integer.MIN_VALUE;
                return this.o.filter(null, this);
            }
        }

        @ie0(c = "androidx.paging.PageEvent$Insert", f = "PageEvent.kt", l = {86}, m = "flatMap")
        public static final class b<R> extends z90 {
            public m41 a;
            public Insert b;
            public LoadType c;
            public Collection d;
            public Iterator e;
            public TransformablePage f;
            public List g;
            public List h;
            public Iterator i;
            public List j;
            public Collection k;
            public int l;
            public int m;
            public /* synthetic */ Object n;
            public final /* synthetic */ Insert<T> o;
            public int p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Insert<T> insert, x90<? super b> x90Var) {
                super(x90Var);
                this.o = insert;
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) {
                this.n = obj;
                this.p |= Integer.MIN_VALUE;
                return this.o.flatMap(null, this);
            }
        }

        @ie0(c = "androidx.paging.PageEvent$Insert", f = "PageEvent.kt", l = {74}, m = "map")
        public static final class c<R> extends z90 {
            public m41 a;
            public Insert b;
            public LoadType c;
            public Collection d;
            public Iterator e;
            public TransformablePage f;
            public int[] g;
            public Collection h;
            public Iterator i;
            public Collection j;
            public Collection k;
            public /* synthetic */ Object l;
            public final /* synthetic */ Insert<T> m;
            public int n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Insert<T> insert, x90<? super c> x90Var) {
                super(x90Var);
                this.m = insert;
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) {
                this.l = obj;
                this.n |= Integer.MIN_VALUE;
                return this.m.map(null, this);
            }
        }

        static {
            Companion companion = new Companion(null);
            Companion = companion;
            List listL = fm1.l(TransformablePage.Companion.getEMPTY_INITIAL_PAGE());
            LoadState.NotLoading.Companion companion2 = LoadState.NotLoading.Companion;
            EMPTY_REFRESH_LOCAL = Companion.Refresh$default(companion, listL, 0, 0, new LoadStates(companion2.getIncomplete$paging_common(), companion2.getComplete$paging_common(), companion2.getComplete$paging_common()), null, 16, null);
        }

        public /* synthetic */ Insert(LoadType loadType, List list, int i, int i2, LoadStates loadStates, LoadStates loadStates2, int i3, ah0 ah0Var) {
            this(loadType, list, i, i2, loadStates, (i3 & 32) != 0 ? null : loadStates2);
        }

        public /* synthetic */ Insert(LoadType loadType, List list, int i, int i2, LoadStates loadStates, LoadStates loadStates2, ah0 ah0Var) {
            this(loadType, list, i, i2, loadStates, loadStates2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Insert copy$default(Insert insert, LoadType loadType, List list, int i, int i2, LoadStates loadStates, LoadStates loadStates2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                loadType = insert.loadType;
            }
            if ((i3 & 2) != 0) {
                list = insert.pages;
            }
            List list2 = list;
            if ((i3 & 4) != 0) {
                i = insert.placeholdersBefore;
            }
            int i4 = i;
            if ((i3 & 8) != 0) {
                i2 = insert.placeholdersAfter;
            }
            int i5 = i2;
            if ((i3 & 16) != 0) {
                loadStates = insert.sourceLoadStates;
            }
            LoadStates loadStates3 = loadStates;
            if ((i3 & 32) != 0) {
                loadStates2 = insert.mediatorLoadStates;
            }
            return insert.copy(loadType, list2, i4, i5, loadStates3, loadStates2);
        }

        private final <R> Insert<R> mapPages(y31<? super TransformablePage<T>, TransformablePage<R>> y31Var) {
            LoadType loadType = getLoadType();
            List<TransformablePage<T>> pages = getPages();
            ArrayList arrayList = new ArrayList(g50.s(pages, 10));
            Iterator<T> it = pages.iterator();
            while (it.hasNext()) {
                arrayList.add(y31Var.invoke(it.next()));
            }
            return new Insert<>(loadType, arrayList, getPlaceholdersBefore(), getPlaceholdersAfter(), getSourceLoadStates(), getMediatorLoadStates(), null);
        }

        public final LoadType component1() {
            return this.loadType;
        }

        public final List<TransformablePage<T>> component2() {
            return this.pages;
        }

        public final int component3() {
            return this.placeholdersBefore;
        }

        public final int component4() {
            return this.placeholdersAfter;
        }

        public final LoadStates component5() {
            return this.sourceLoadStates;
        }

        public final LoadStates component6() {
            return this.mediatorLoadStates;
        }

        public final Insert<T> copy(LoadType loadType, List<TransformablePage<T>> list, int i, int i2, LoadStates loadStates, LoadStates loadStates2) {
            kb.f(loadType, "loadType");
            kb.f(list, "pages");
            kb.f(loadStates, "sourceLoadStates");
            return new Insert<>(loadType, list, i, i2, loadStates, loadStates2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Insert)) {
                return false;
            }
            Insert insert = (Insert) obj;
            return this.loadType == insert.loadType && kb.a(this.pages, insert.pages) && this.placeholdersBefore == insert.placeholdersBefore && this.placeholdersAfter == insert.placeholdersAfter && kb.a(this.sourceLoadStates, insert.sourceLoadStates) && kb.a(this.mediatorLoadStates, insert.mediatorLoadStates);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00a7  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00eb  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0117  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0129  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0080 -> B:18:0x00a1). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d3 -> B:26:0x00e3). Please report as a decompilation issue!!! */
        @Override // androidx.paging.PageEvent
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object filter(defpackage.m41<? super T, ? super defpackage.x90<? super java.lang.Boolean>, ? extends java.lang.Object> r19, defpackage.x90<? super androidx.paging.PageEvent<T>> r20) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 325
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageEvent.Insert.filter(m41, x90):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00a5  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0103 A[LOOP:0: B:33:0x00f9->B:35:0x0103, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x011c  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x012f  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x007f -> B:18:0x009f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d1 -> B:26:0x00e0). Please report as a decompilation issue!!! */
        @Override // androidx.paging.PageEvent
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public <R> java.lang.Object flatMap(defpackage.m41<? super T, ? super defpackage.x90<? super java.lang.Iterable<? extends R>>, ? extends java.lang.Object> r19, defpackage.x90<? super androidx.paging.PageEvent<R>> r20) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 331
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageEvent.Insert.flatMap(m41, x90):java.lang.Object");
        }

        public final LoadType getLoadType() {
            return this.loadType;
        }

        public final LoadStates getMediatorLoadStates() {
            return this.mediatorLoadStates;
        }

        public final List<TransformablePage<T>> getPages() {
            return this.pages;
        }

        public final int getPlaceholdersAfter() {
            return this.placeholdersAfter;
        }

        public final int getPlaceholdersBefore() {
            return this.placeholdersBefore;
        }

        public final LoadStates getSourceLoadStates() {
            return this.sourceLoadStates;
        }

        public int hashCode() {
            int iHashCode = (this.sourceLoadStates.hashCode() + ((((((this.pages.hashCode() + (this.loadType.hashCode() * 31)) * 31) + this.placeholdersBefore) * 31) + this.placeholdersAfter) * 31)) * 31;
            LoadStates loadStates = this.mediatorLoadStates;
            return iHashCode + (loadStates == null ? 0 : loadStates.hashCode());
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00a1  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00d7  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00ef  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x007a -> B:18:0x009b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00c5 -> B:24:0x00cd). Please report as a decompilation issue!!! */
        @Override // androidx.paging.PageEvent
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public <R> java.lang.Object map(defpackage.m41<? super T, ? super defpackage.x90<? super R>, ? extends java.lang.Object> r19, defpackage.x90<? super androidx.paging.PageEvent<R>> r20) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 266
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageEvent.Insert.map(m41, x90):java.lang.Object");
        }

        public String toString() {
            StringBuilder sbA = p12.a("Insert(loadType=");
            sbA.append(this.loadType);
            sbA.append(", pages=");
            sbA.append(this.pages);
            sbA.append(", placeholdersBefore=");
            sbA.append(this.placeholdersBefore);
            sbA.append(", placeholdersAfter=");
            sbA.append(this.placeholdersAfter);
            sbA.append(", sourceLoadStates=");
            sbA.append(this.sourceLoadStates);
            sbA.append(", mediatorLoadStates=");
            sbA.append(this.mediatorLoadStates);
            sbA.append(')');
            return sbA.toString();
        }

        public final <R> Insert<R> transformPages$paging_common(y31<? super List<TransformablePage<T>>, ? extends List<TransformablePage<R>>> y31Var) {
            kb.f(y31Var, "transform");
            return new Insert<>(getLoadType(), y31Var.invoke(getPages()), getPlaceholdersBefore(), getPlaceholdersAfter(), getSourceLoadStates(), getMediatorLoadStates(), null);
        }

        private Insert(LoadType loadType, List<TransformablePage<T>> list, int i, int i2, LoadStates loadStates, LoadStates loadStates2) {
            super(null);
            this.loadType = loadType;
            this.pages = list;
            this.placeholdersBefore = i;
            this.placeholdersAfter = i2;
            this.sourceLoadStates = loadStates;
            this.mediatorLoadStates = loadStates2;
            if (!(loadType == LoadType.APPEND || i >= 0)) {
                throw new IllegalArgumentException(kb.l("Prepend insert defining placeholdersBefore must be > 0, but was ", Integer.valueOf(getPlaceholdersBefore())).toString());
            }
            if (!(loadType == LoadType.PREPEND || i2 >= 0)) {
                throw new IllegalArgumentException(kb.l("Append insert defining placeholdersAfter must be > 0, but was ", Integer.valueOf(getPlaceholdersAfter())).toString());
            }
            if (!(loadType != LoadType.REFRESH || (list.isEmpty() ^ true))) {
                throw new IllegalArgumentException("Cannot create a REFRESH Insert event with no TransformablePages as this could permanently stall pagination. Note that this check does not prevent empty LoadResults and is instead usually an indication of an internal error in Paging itself.".toString());
            }
        }
    }

    public static final class LoadStateUpdate<T> extends PageEvent<T> {
        private final LoadStates mediator;
        private final LoadStates source;

        public /* synthetic */ LoadStateUpdate(LoadStates loadStates, LoadStates loadStates2, int i, ah0 ah0Var) {
            this(loadStates, (i & 2) != 0 ? null : loadStates2);
        }

        public static /* synthetic */ LoadStateUpdate copy$default(LoadStateUpdate loadStateUpdate, LoadStates loadStates, LoadStates loadStates2, int i, Object obj) {
            if ((i & 1) != 0) {
                loadStates = loadStateUpdate.source;
            }
            if ((i & 2) != 0) {
                loadStates2 = loadStateUpdate.mediator;
            }
            return loadStateUpdate.copy(loadStates, loadStates2);
        }

        public final LoadStates component1() {
            return this.source;
        }

        public final LoadStates component2() {
            return this.mediator;
        }

        public final LoadStateUpdate<T> copy(LoadStates loadStates, LoadStates loadStates2) {
            kb.f(loadStates, "source");
            return new LoadStateUpdate<>(loadStates, loadStates2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LoadStateUpdate)) {
                return false;
            }
            LoadStateUpdate loadStateUpdate = (LoadStateUpdate) obj;
            return kb.a(this.source, loadStateUpdate.source) && kb.a(this.mediator, loadStateUpdate.mediator);
        }

        public final LoadStates getMediator() {
            return this.mediator;
        }

        public final LoadStates getSource() {
            return this.source;
        }

        public int hashCode() {
            int iHashCode = this.source.hashCode() * 31;
            LoadStates loadStates = this.mediator;
            return iHashCode + (loadStates == null ? 0 : loadStates.hashCode());
        }

        public String toString() {
            StringBuilder sbA = p12.a("LoadStateUpdate(source=");
            sbA.append(this.source);
            sbA.append(", mediator=");
            sbA.append(this.mediator);
            sbA.append(')');
            return sbA.toString();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadStateUpdate(LoadStates loadStates, LoadStates loadStates2) {
            super(null);
            kb.f(loadStates, "source");
            this.source = loadStates;
            this.mediator = loadStates2;
        }
    }

    private PageEvent() {
    }

    public /* synthetic */ PageEvent(ah0 ah0Var) {
        this();
    }

    public static /* synthetic */ Object filter$suspendImpl(PageEvent pageEvent, m41 m41Var, x90 x90Var) {
        return pageEvent;
    }

    public static /* synthetic */ Object flatMap$suspendImpl(PageEvent pageEvent, m41 m41Var, x90 x90Var) {
        return pageEvent;
    }

    public static /* synthetic */ Object map$suspendImpl(PageEvent pageEvent, m41 m41Var, x90 x90Var) {
        return pageEvent;
    }

    public Object filter(m41<? super T, ? super x90<? super Boolean>, ? extends Object> m41Var, x90<? super PageEvent<T>> x90Var) {
        return filter$suspendImpl(this, m41Var, x90Var);
    }

    public <R> Object flatMap(m41<? super T, ? super x90<? super Iterable<? extends R>>, ? extends Object> m41Var, x90<? super PageEvent<R>> x90Var) {
        return flatMap$suspendImpl(this, m41Var, x90Var);
    }

    public <R> Object map(m41<? super T, ? super x90<? super R>, ? extends Object> m41Var, x90<? super PageEvent<R>> x90Var) {
        return map$suspendImpl(this, m41Var, x90Var);
    }
}

package androidx.collection;

import defpackage.fp1;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.p41;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class LruCacheKt {

    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$1, reason: invalid class name */
    public static final class AnonymousClass1 extends fp1 implements m41 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2);
        }

        public final int invoke(Object obj, Object obj2) {
            kb.g(obj, "<anonymous parameter 0>");
            kb.g(obj2, "<anonymous parameter 1>");
            return 1;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ Object mo4invoke(Object obj, Object obj2) {
            return Integer.valueOf(invoke(obj, obj2));
        }
    }

    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$2, reason: invalid class name */
    public static final class AnonymousClass2 extends fp1 implements y31 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @Override // defpackage.y31
        public final Object invoke(Object obj) {
            kb.g(obj, "it");
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$3, reason: invalid class name */
    public static final class AnonymousClass3 extends fp1 implements p41 {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(4);
        }

        @Override // defpackage.p41
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke(((Boolean) obj).booleanValue(), obj2, obj3, obj4);
            return jq3.a;
        }

        public final void invoke(boolean z, Object obj, Object obj2, Object obj3) {
            kb.g(obj, "<anonymous parameter 1>");
            kb.g(obj2, "<anonymous parameter 2>");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$4, reason: invalid class name */
    public static final class AnonymousClass4<K, V> extends LruCache<K, V> {
        public final /* synthetic */ y31 $create;
        public final /* synthetic */ int $maxSize;
        public final /* synthetic */ p41 $onEntryRemoved;
        public final /* synthetic */ m41 $sizeOf;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(m41 m41Var, y31 y31Var, p41 p41Var, int i, int i2) {
            super(i2);
            this.$sizeOf = m41Var;
            this.$create = y31Var;
            this.$onEntryRemoved = p41Var;
            this.$maxSize = i;
        }

        @Override // androidx.collection.LruCache
        public V create(K k) {
            kb.g(k, "key");
            return (V) this.$create.invoke(k);
        }

        @Override // androidx.collection.LruCache
        public void entryRemoved(boolean z, K k, V v, V v2) {
            kb.g(k, "key");
            kb.g(v, "oldValue");
            this.$onEntryRemoved.invoke(Boolean.valueOf(z), k, v, v2);
        }

        @Override // androidx.collection.LruCache
        public int sizeOf(K k, V v) {
            kb.g(k, "key");
            kb.g(v, "value");
            return ((Number) this.$sizeOf.mo4invoke(k, v)).intValue();
        }
    }

    public static final <K, V> LruCache<K, V> lruCache(int i, m41<? super K, ? super V, Integer> m41Var, y31<? super K, ? extends V> y31Var, p41<? super Boolean, ? super K, ? super V, ? super V, jq3> p41Var) {
        kb.g(m41Var, "sizeOf");
        kb.g(y31Var, "create");
        kb.g(p41Var, "onEntryRemoved");
        return new AnonymousClass4(m41Var, y31Var, p41Var, i, i);
    }

    public static /* synthetic */ LruCache lruCache$default(int i, m41 m41Var, y31 y31Var, p41 p41Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            m41Var = AnonymousClass1.INSTANCE;
        }
        m41 m41Var2 = m41Var;
        if ((i2 & 4) != 0) {
            y31Var = AnonymousClass2.INSTANCE;
        }
        y31 y31Var2 = y31Var;
        if ((i2 & 8) != 0) {
            p41Var = AnonymousClass3.INSTANCE;
        }
        p41 p41Var2 = p41Var;
        kb.g(m41Var2, "sizeOf");
        kb.g(y31Var2, "create");
        kb.g(p41Var2, "onEntryRemoved");
        return new AnonymousClass4(m41Var2, y31Var2, p41Var2, i, i);
    }
}

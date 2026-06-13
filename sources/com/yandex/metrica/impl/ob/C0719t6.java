package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.t6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0719t6 {

    @NonNull
    private final EnumC0874z6 a;

    @Nullable
    private final Integer b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.t6$b */
    public static final class b {

        @NonNull
        private EnumC0874z6 a;

        @Nullable
        private Integer b;

        private b(EnumC0874z6 enumC0874z6) {
            this.a = enumC0874z6;
        }

        public b a(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        public C0719t6 a() {
            return new C0719t6(this);
        }
    }

    public static final b a(EnumC0874z6 enumC0874z6) {
        return new b(enumC0874z6);
    }

    @NonNull
    public EnumC0874z6 b() {
        return this.a;
    }

    private C0719t6(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
    }

    @Nullable
    public Integer a() {
        return this.b;
    }
}

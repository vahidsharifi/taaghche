package com.bumptech.glide.integration.okhttp3;

import defpackage.a52;
import defpackage.bu;
import defpackage.qb2;
import defpackage.rb2;
import defpackage.sc2;
import defpackage.t32;
import defpackage.t61;
import defpackage.u32;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class a implements t32<t61, InputStream> {
    public final bu.a a;

    /* JADX INFO: renamed from: com.bumptech.glide.integration.okhttp3.a$a, reason: collision with other inner class name */
    public static class C0062a implements u32<t61, InputStream> {
        public static volatile qb2 b;
        public final bu.a a;

        public C0062a() {
            if (b == null) {
                synchronized (C0062a.class) {
                    if (b == null) {
                        b = new qb2();
                    }
                }
            }
            this.a = b;
        }

        @Override // defpackage.u32
        public final t32<t61, InputStream> b(a52 a52Var) {
            return new a(this.a);
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public a(bu.a aVar) {
        this.a = aVar;
    }

    @Override // defpackage.t32
    public final /* bridge */ /* synthetic */ boolean a(t61 t61Var) {
        return true;
    }

    @Override // defpackage.t32
    public final t32.a<InputStream> b(t61 t61Var, int i, int i2, sc2 sc2Var) {
        t61 t61Var2 = t61Var;
        return new t32.a<>(t61Var2, new rb2(this.a, t61Var2));
    }
}

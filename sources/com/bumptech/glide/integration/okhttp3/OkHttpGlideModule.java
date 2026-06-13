package com.bumptech.glide.integration.okhttp3;

import android.content.Context;
import com.bumptech.glide.Registry;
import com.bumptech.glide.b;
import com.bumptech.glide.integration.okhttp3.a;
import defpackage.a52;
import defpackage.s61;
import defpackage.t61;
import defpackage.u32;
import defpackage.v32;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class OkHttpGlideModule implements s61 {
    @Override // defpackage.wc
    public final void a(Context context, b bVar) {
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.HashMap, java.util.Map<java.lang.Class<?>, v32$a$a<?>>] */
    @Override // defpackage.xt2
    public final void b(Context context, com.bumptech.glide.a aVar, Registry registry) {
        List listE;
        a.C0062a c0062a = new a.C0062a();
        v32 v32Var = registry.a;
        synchronized (v32Var) {
            a52 a52Var = v32Var.a;
            synchronized (a52Var) {
                listE = a52Var.e(InputStream.class);
                a52Var.a(t61.class, InputStream.class, c0062a);
            }
            Iterator it = ((ArrayList) listE).iterator();
            while (it.hasNext()) {
                ((u32) it.next()).teardown();
            }
            v32Var.b.a.clear();
        }
    }
}

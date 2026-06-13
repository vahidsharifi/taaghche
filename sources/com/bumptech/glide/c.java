package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.a;
import com.bumptech.glide.load.engine.g;
import defpackage.ho3;
import defpackage.jk2;
import defpackage.kd;
import defpackage.nw2;
import defpackage.sw2;
import defpackage.u51;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c extends ContextWrapper {

    @VisibleForTesting
    public static final ho3<?, ?> k = new u51();
    public final kd a;
    public final Registry b;
    public final jk2 c;
    public final a.InterfaceC0061a d;
    public final List<nw2<Object>> e;
    public final Map<Class<?>, ho3<?, ?>> f;
    public final g g;
    public final boolean h;
    public final int i;

    @Nullable
    @GuardedBy("this")
    public sw2 j;

    public c(@NonNull Context context, @NonNull kd kdVar, @NonNull Registry registry, @NonNull jk2 jk2Var, @NonNull a.InterfaceC0061a interfaceC0061a, @NonNull Map map, @NonNull List list, @NonNull g gVar, int i) {
        super(context.getApplicationContext());
        this.a = kdVar;
        this.b = registry;
        this.c = jk2Var;
        this.d = interfaceC0061a;
        this.e = list;
        this.f = map;
        this.g = gVar;
        this.h = false;
        this.i = i;
    }
}

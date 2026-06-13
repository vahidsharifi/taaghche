package com.yandex.metrica.impl.ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Kk;
import com.yandex.metrica.impl.ob.Yl;
import java.util.Collections;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0834xl {

    @NonNull
    private final Yl.a a;

    @NonNull
    private final Ok b;

    @NonNull
    private final I9 c;

    @Nullable
    private volatile Ll d;

    @NonNull
    private final C0486jm e;

    @NonNull
    private final Kk.b f;

    @NonNull
    private final Lk g;

    public C0834xl(@Nullable Ll ll, @NonNull Ok ok, @NonNull I9 i9, @NonNull C0486jm c0486jm, @NonNull Lk lk) {
        this(ll, ok, i9, new Yl.a(), c0486jm, lk, new Kk.b());
    }

    public void a(@NonNull Ll ll) {
        this.d = ll;
    }

    @VisibleForTesting
    public C0834xl(@Nullable Ll ll, @NonNull Ok ok, @NonNull I9 i9, @NonNull Yl.a aVar, @NonNull C0486jm c0486jm, @NonNull Lk lk, @NonNull Kk.b bVar) {
        this.d = ll;
        this.b = ok;
        this.c = i9;
        this.a = aVar;
        this.e = c0486jm;
        this.g = lk;
        this.f = bVar;
    }

    public void a(@Nullable Activity activity, @NonNull Rl rl, boolean z) {
        this.a.getClass();
        Yl yl = new Yl(rl, new Xl(z));
        Ll ll = this.d;
        if ((!z && !this.b.b().isEmpty()) || activity == null) {
            yl.onResult(this.b.a());
            return;
        }
        yl.a(true);
        Bl blA = this.g.a(activity, ll);
        if (blA != Bl.OK) {
            int iOrdinal = blA.ordinal();
            rl.onError(iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? "parsing ui context is forbidden for some reason" : "parsing ui context is forbidden by app for activity" : "parsing ui context is forbidden by app for application" : String.format("feature %s disabled", "ui_parsing") : String.format("no %s_config", "ui_parsing") : String.format("no %s_config", "ui_access"));
            return;
        }
        if (!ll.c) {
            rl.onError(String.format("feature %s disabled", "ui_collecting_for_bridge"));
            return;
        }
        if (ll.g == null) {
            rl.onError(String.format("no %s_config", "ui_collecting_for_bridge"));
            return;
        }
        C0486jm c0486jm = this.e;
        C0362em c0362em = ll.e;
        Kk.b bVar = this.f;
        Ok ok = this.b;
        I9 i9 = this.c;
        bVar.getClass();
        c0486jm.a(activity, 0L, ll, c0362em, Collections.singletonList(new Kk(ok, i9, z, yl, new Kk.a())));
    }
}

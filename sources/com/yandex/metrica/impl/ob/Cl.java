package com.yandex.metrica.impl.ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Kk;
import java.util.Collections;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class Cl {
    private final InterfaceC0635pl a;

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

    public class a implements InterfaceC0635pl {
        public a(Cl cl) {
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0635pl
        public void onError(@NonNull String str) {
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0635pl
        public void onResult(@NonNull JSONObject jSONObject) {
        }
    }

    public Cl(@Nullable Ll ll, @NonNull Ok ok, @NonNull I9 i9, @NonNull C0486jm c0486jm, @NonNull Lk lk) {
        this(ll, ok, i9, c0486jm, lk, new Kk.b());
    }

    public void a(@NonNull Ll ll) {
        this.d = ll;
    }

    public void b(@NonNull Activity activity) {
        Ll ll = this.d;
        if (this.g.a(activity, ll) == Bl.OK) {
            a(activity, 0L, ll, ll.e);
        }
    }

    @VisibleForTesting
    public Cl(@Nullable Ll ll, @NonNull Ok ok, @NonNull I9 i9, @NonNull C0486jm c0486jm, @NonNull Lk lk, @NonNull Kk.b bVar) {
        this.a = new a(this);
        this.d = ll;
        this.b = ok;
        this.c = i9;
        this.e = c0486jm;
        this.f = bVar;
        this.g = lk;
    }

    public void a(@NonNull Activity activity) {
        Ll ll = this.d;
        if (this.g.a(activity, ll) == Bl.OK) {
            C0362em c0362em = ll.e;
            a(activity, c0362em.d, ll, c0362em);
        }
    }

    private void a(@NonNull Activity activity, long j, @NonNull Ll ll, @NonNull C0362em c0362em) {
        C0486jm c0486jm = this.e;
        Kk.b bVar = this.f;
        Ok ok = this.b;
        I9 i9 = this.c;
        InterfaceC0635pl interfaceC0635pl = this.a;
        bVar.getClass();
        c0486jm.a(activity, j, ll, c0362em, Collections.singletonList(new Kk(ok, i9, false, interfaceC0635pl, new Kk.a())));
    }
}

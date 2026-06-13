package com.yandex.metrica.impl.ob;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0311cm implements Ml {

    @NonNull
    private final Cl a;

    @NonNull
    private final C0834xl b;

    @NonNull
    private final I9 c;

    @NonNull
    private final C0336dl d;

    @NonNull
    private final C0660ql e;

    @Nullable
    private Activity f;

    @Nullable
    private Ll g;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cm$a */
    public class a implements Xm<Activity> {
        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.Xm
        public void b(Activity activity) {
            C0311cm.this.a.a(activity);
        }
    }

    public C0311cm(@NonNull Context context, @NonNull I9 i9, @NonNull InterfaceC0561mm interfaceC0561mm, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @Nullable Ll ll) {
        this(context, i9, interfaceC0561mm, interfaceExecutorC0786vn, ll, new C0336dl(ll));
    }

    public synchronized void b(@NonNull Activity activity) {
        this.f = activity;
        this.a.a(activity);
    }

    private C0311cm(@NonNull Context context, @NonNull I9 i9, @NonNull InterfaceC0561mm interfaceC0561mm, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @Nullable Ll ll, @NonNull C0336dl c0336dl) {
        this(i9, interfaceC0561mm, ll, c0336dl, new Ok(1, i9), new C0486jm(interfaceExecutorC0786vn, new Pk(i9), c0336dl), new Lk(context));
    }

    public synchronized void a(@NonNull Activity activity) {
        this.e.a(activity);
        this.f = null;
    }

    private C0311cm(@NonNull I9 i9, @NonNull InterfaceC0561mm interfaceC0561mm, @Nullable Ll ll, @NonNull C0336dl c0336dl, @NonNull Ok ok, @NonNull C0486jm c0486jm, @NonNull Lk lk) {
        this(i9, ll, interfaceC0561mm, c0486jm, c0336dl, new Cl(ll, ok, i9, c0486jm, lk), new C0834xl(ll, ok, i9, c0486jm, lk), new Qk());
    }

    @VisibleForTesting
    public C0311cm(@NonNull I9 i9, @Nullable Ll ll, @NonNull InterfaceC0561mm interfaceC0561mm, @NonNull C0486jm c0486jm, @NonNull C0336dl c0336dl, @NonNull Cl cl, @NonNull C0834xl c0834xl, @NonNull Qk qk) {
        this.c = i9;
        this.g = ll;
        this.d = c0336dl;
        this.a = cl;
        this.b = c0834xl;
        C0660ql c0660ql = new C0660ql(new a(), interfaceC0561mm);
        this.e = c0660ql;
        c0486jm.a(qk, c0660ql);
    }

    public synchronized void a(@NonNull Rl rl, boolean z) {
        this.b.a(this.f, rl, z);
        this.c.c(true);
    }

    @Override // com.yandex.metrica.impl.ob.Ml
    public synchronized void a(@NonNull Ll ll) {
        if (!ll.equals(this.g)) {
            this.d.a(ll);
            this.b.a(ll);
            this.a.a(ll);
            this.g = ll;
            Activity activity = this.f;
            if (activity != null) {
                this.a.b(activity);
            }
        }
    }
}

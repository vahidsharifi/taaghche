package com.yandex.metrica.impl.ob;

import android.R;
import android.app.Activity;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0285bm {

    @NonNull
    private final b a;

    @NonNull
    private final a b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bm$a */
    public static class a {
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bm$b */
    public static class b {
    }

    public C0285bm() {
        this(new b(), new a());
    }

    @NonNull
    public Jl a(@NonNull Activity activity, @NonNull InterfaceC0535ll interfaceC0535ll, @NonNull C0362em c0362em, @NonNull C0361el c0361el, @NonNull C0412gm c0412gm, @NonNull C0259am c0259am) {
        ViewGroup viewGroup;
        Jl jl = new Jl();
        try {
            viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        } catch (Throwable th) {
            c0412gm.a("ui_parsing_root", th);
            viewGroup = null;
        }
        if (viewGroup != null) {
            this.a.getClass();
            C0809wl c0809wl = new C0809wl(c0362em, new C0586nm(c0412gm), new Wk(c0362em.c), c0361el, Collections.singletonList(new C0684rl()), Arrays.asList(new Gl(c0362em.b)), c0412gm, c0259am, new C0636pm());
            jl.a(c0809wl, viewGroup, interfaceC0535ll);
            if (c0362em.e) {
                this.b.getClass();
                Vk vk = new Vk(c0809wl.a());
                Iterator<Hl> it = c0809wl.b().iterator();
                while (it.hasNext()) {
                    vk.a(it.next());
                }
            }
        }
        return jl;
    }

    @VisibleForTesting
    public C0285bm(@NonNull b bVar, @NonNull a aVar) {
        this.a = bVar;
        this.b = aVar;
    }
}

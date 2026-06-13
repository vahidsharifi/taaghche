package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Pa;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Ch {

    @NonNull
    private InterfaceExecutorC0786vn a;

    @NonNull
    private final T9 b;

    @NonNull
    private b c;

    @NonNull
    private C0350ea d;

    @NonNull
    private final Td e;

    @NonNull
    private final Qm f;

    @NonNull
    private final Ud g;

    @Nullable
    private String h;

    public class a implements Runnable {
        public final /* synthetic */ Bh a;

        public a(Bh bh) {
            this.a = bh;
        }

        @Override // java.lang.Runnable
        public void run() {
            Ch ch = Ch.this;
            Ch.a(ch, this.a, ch.h);
        }
    }

    public static class b {

        @NonNull
        private final Lh a;

        public b() {
            this(new Lh());
        }

        @NonNull
        public List<Kh> a(@Nullable byte[] bArr) {
            ArrayList arrayList = new ArrayList();
            if (U2.a(bArr)) {
                return arrayList;
            }
            try {
                return this.a.a(new String(bArr, "UTF-8"));
            } catch (UnsupportedEncodingException unused) {
                return arrayList;
            }
        }

        @VisibleForTesting
        public b(@NonNull Lh lh) {
            this.a = lh;
        }
    }

    public Ch(@NonNull Context context, @Nullable String str, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this(null, Pa.b.a(Hh.class).a(context), new b(), new Td(), interfaceExecutorC0786vn, new C0350ea(), new Qm(), new Ud(context));
    }

    public void a(@NonNull Bh bh) {
        ((C0761un) this.a).execute(new a(bh));
    }

    public boolean b(@NonNull Ti ti) {
        return this.h == null ? ti.L() != null : !r0.equals(ti.L());
    }

    @VisibleForTesting
    public Ch(@Nullable String str, @NonNull T9 t9, @NonNull b bVar, @NonNull Td td, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull C0350ea c0350ea, @NonNull Qm qm, @NonNull Ud ud) {
        this.h = str;
        this.b = t9;
        this.c = bVar;
        this.e = td;
        this.a = interfaceExecutorC0786vn;
        this.d = c0350ea;
        this.f = qm;
        this.g = ud;
    }

    public static void a(Ch ch, Bh bh, String str) {
        if (!ch.g.a() || str == null) {
            return;
        }
        ch.e.a(str, new Dh(ch, (Hh) ch.b.b(), bh));
    }

    public void a(@Nullable Ti ti) {
        if (ti != null) {
            this.h = ti.L();
        }
    }
}

package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.L6;
import com.yandex.metrica.impl.ob.Ti;

/* JADX INFO: loaded from: classes2.dex */
public class N6 {

    @NonNull
    private final Context a;

    @NonNull
    private final L6 b;

    @NonNull
    private final M6 c;

    @NonNull
    private final b d;

    @NonNull
    private final I6 e;

    public class a implements L6.b {
        public final /* synthetic */ O6 a;

        public a(O6 o6) {
            this.a = o6;
        }
    }

    public static class b {
    }

    public N6(@NonNull Context context, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull H6 h6) {
        this(context, interfaceExecutorC0786vn, h6, new M6(context));
    }

    private N6(@NonNull Context context, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull H6 h6, @NonNull M6 m6) {
        this(context, new L6(interfaceExecutorC0786vn, h6), m6, new b(), new I6());
    }

    public void a() {
        b bVar = this.d;
        Context context = this.a;
        bVar.getClass();
        a(new Ti.b(context).a());
    }

    @VisibleForTesting
    public N6(@NonNull Context context, @NonNull L6 l6, @NonNull M6 m6, @NonNull b bVar, @NonNull I6 i6) {
        this.a = context;
        this.b = l6;
        this.c = m6;
        this.d = bVar;
        this.e = i6;
    }

    private void a(@NonNull Ti ti) {
        if (ti.W() != null) {
            boolean z = ti.W().b;
            Long lA = this.e.a(ti.W().c);
            if (ti.f().i && lA != null && lA.longValue() > 0) {
                this.b.a(lA.longValue(), z);
            } else {
                this.b.a();
            }
        }
    }

    public void a(@Nullable O6 o6) {
        b bVar = this.d;
        Context context = this.a;
        bVar.getClass();
        Ti tiA = new Ti.b(context).a();
        if (tiA.W() != null) {
            long j = tiA.W().a;
            if (j > 0) {
                this.c.a(this.a.getPackageName());
                this.b.a(j, new a(o6));
            } else if (o6 != null) {
                o6.a();
            }
        } else if (o6 != null) {
            o6.a();
        }
        a(tiA);
    }
}

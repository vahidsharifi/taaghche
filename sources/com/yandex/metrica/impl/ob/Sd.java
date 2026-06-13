package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.C0407gh;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Sd extends C0407gh {

    @Nullable
    private final Xc m;

    public static class b {
        public final Ti a;
        public final Xc b;

        public b(Ti ti, Xc xc) {
            this.a = ti;
            this.b = xc;
        }
    }

    public static class c implements C0407gh.d<Sd, b> {

        @NonNull
        private final Context a;

        @NonNull
        private final C0357eh b;

        public c(@NonNull Context context, @NonNull C0357eh c0357eh) {
            this.a = context;
            this.b = c0357eh;
        }

        @Override // com.yandex.metrica.impl.ob.C0407gh.d
        @NonNull
        public Sd a(b bVar) {
            Sd sd = new Sd(bVar.b);
            C0357eh c0357eh = this.b;
            Context context = this.a;
            c0357eh.getClass();
            sd.b(U2.a(context, context.getPackageName()));
            C0357eh c0357eh2 = this.b;
            Context context2 = this.a;
            c0357eh2.getClass();
            sd.a(String.valueOf(U2.b(context2, context2.getPackageName())));
            sd.a(bVar.a);
            sd.a(C0289c0.a());
            sd.a(P0.i().p().a());
            sd.e(this.a.getPackageName());
            sd.a(P0.i().t().a(this.a));
            sd.a(P0.i().b().a());
            return sd;
        }
    }

    @Nullable
    public Xc A() {
        return this.m;
    }

    @Nullable
    public List<String> B() {
        return w().y();
    }

    private Sd(@Nullable Xc xc) {
        this.m = xc;
    }
}

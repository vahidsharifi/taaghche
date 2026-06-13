package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.yandex.metrica.impl.ac.CrashpadServiceHelper;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(21)
public class C0323d8 implements N7<Z7> {

    @NonNull
    private final C0367f2 a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d8$a */
    public class a implements Ym<String, C0489k0> {
        public final /* synthetic */ Z7 a;

        public a(C0323d8 c0323d8, Z7 z7) {
            this.a = z7;
        }

        @Override // com.yandex.metrica.impl.ob.Ym
        public C0489k0 a(String str) {
            return J0.a(str, Cm.b(this.a.b.a())).c(this.a.c.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d8$b */
    public class b implements Ym<String, C0489k0> {
        public final /* synthetic */ Z7 a;

        public b(C0323d8 c0323d8, Z7 z7) {
            this.a = z7;
        }

        @Override // com.yandex.metrica.impl.ob.Ym
        public C0489k0 a(String str) {
            return J0.b(str, Cm.b(this.a.b.a())).c(this.a.c.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d8$c */
    public static class c implements Xm<File> {

        @NonNull
        private final String a;

        public c(@NonNull String str) {
            this.a = str;
        }

        @Override // com.yandex.metrica.impl.ob.Xm
        public void b(File file) {
            CrashpadServiceHelper.a(this.a);
        }
    }

    public C0323d8(@NonNull C0367f2 c0367f2) {
        this.a = c0367f2;
    }

    @Override // com.yandex.metrica.impl.ob.N7
    public void a(@NonNull Z7 z7) {
        Z7 z72 = z7;
        this.a.a(z72, new b(this, z72));
    }

    @Override // com.yandex.metrica.impl.ob.N7
    public void b(@NonNull Z7 z7) {
        Z7 z72 = z7;
        this.a.a(z72, new a(this, z72));
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(@NonNull Z7 z7) {
        this.a.a(z7, new a(this, z7));
    }

    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method */
    public void b2(@NonNull Z7 z7) {
        this.a.a(z7, new b(this, z7));
    }
}

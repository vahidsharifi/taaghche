package com.yandex.metrica.impl.ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.yandex.metrica.uiaccessor.a;
import defpackage.cy3;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.il, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0460il {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.il$a */
    public class a implements a.InterfaceC0131a {
        public final /* synthetic */ Xm a;

        public a(C0460il c0460il, Xm xm) {
            this.a = xm;
        }

        @Override // com.yandex.metrica.uiaccessor.a.InterfaceC0131a
        public void fragmentAttached(@NonNull Activity activity) {
            this.a.b(activity);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.il$b */
    public class b implements cy3 {
        public b(C0460il c0460il) {
        }

        @Override // defpackage.cy3
        public void subscribe(@NonNull Activity activity) {
        }

        @Override // defpackage.cy3
        public void unsubscribe(@NonNull Activity activity) {
        }
    }

    @NonNull
    public cy3 a(@NonNull Xm<Activity> xm) {
        com.yandex.metrica.uiaccessor.a aVar;
        try {
            aVar = new com.yandex.metrica.uiaccessor.a(new a(this, xm));
        } catch (Throwable unused) {
            aVar = null;
        }
        return aVar == null ? new b(this) : aVar;
    }
}

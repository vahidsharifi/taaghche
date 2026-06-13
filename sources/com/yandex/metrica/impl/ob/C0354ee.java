package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import defpackage.p12;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ee, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0354ee implements InterfaceC0404ge {

    @NonNull
    private final InterfaceC0404ge a;

    @NonNull
    private final InterfaceC0404ge b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ee$a */
    public static class a {

        @NonNull
        private InterfaceC0404ge a;

        @NonNull
        private InterfaceC0404ge b;

        public a(@NonNull InterfaceC0404ge interfaceC0404ge, @NonNull InterfaceC0404ge interfaceC0404ge2) {
            this.a = interfaceC0404ge;
            this.b = interfaceC0404ge2;
        }

        public a a(@NonNull Ti ti) {
            this.b = new C0628pe(ti.E());
            return this;
        }

        public a a(boolean z) {
            this.a = new C0429he(z);
            return this;
        }

        public C0354ee a() {
            return new C0354ee(this.a, this.b);
        }
    }

    @VisibleForTesting
    public C0354ee(@NonNull InterfaceC0404ge interfaceC0404ge, @NonNull InterfaceC0404ge interfaceC0404ge2) {
        this.a = interfaceC0404ge;
        this.b = interfaceC0404ge2;
    }

    public static a b() {
        return new a(new C0429he(false), new C0628pe(null));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0404ge
    public boolean a(@NonNull String str) {
        return this.b.a(str) && this.a.a(str);
    }

    public String toString() {
        StringBuilder sbA = p12.a("AskForPermissionsStrategy{mLocationFlagStrategy=");
        sbA.append(this.a);
        sbA.append(", mStartupStateStrategy=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }

    public a a() {
        return new a(this.a, this.b);
    }
}

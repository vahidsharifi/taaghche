package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0239a2 {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a2$a */
    public class a implements InterfaceC0478je {
        public final /* synthetic */ C0454ie a;

        public a(C0239a2 c0239a2, C0454ie c0454ie) {
            this.a = c0454ie;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0478je
        public boolean a(@NonNull Context context) {
            this.a.getClass();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a2$b */
    public class b implements InterfaceC0478je {
        public final /* synthetic */ C0454ie a;

        public b(C0239a2 c0239a2, C0454ie c0454ie) {
            this.a = c0454ie;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0478je
        public boolean a(@NonNull Context context) {
            return this.a.a(context) && this.a.c(context);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a2$c */
    public class c implements InterfaceC0478je {
        public final /* synthetic */ C0454ie a;

        public c(C0239a2 c0239a2, C0454ie c0454ie) {
            this.a = c0454ie;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0478je
        public boolean a(@NonNull Context context) {
            return this.a.c(context);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a2$d */
    public class d implements InterfaceC0478je {
        public final /* synthetic */ C0454ie a;

        public d(C0239a2 c0239a2, C0454ie c0454ie) {
            this.a = c0454ie;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0478je
        public boolean a(@NonNull Context context) {
            this.a.getClass();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a2$e */
    public class e implements InterfaceC0478je {
        public final /* synthetic */ C0454ie a;

        public e(C0239a2 c0239a2, C0454ie c0454ie) {
            this.a = c0454ie;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0478je
        public boolean a(@NonNull Context context) {
            if (!this.a.a(context)) {
                return false;
            }
            this.a.getClass();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a2$f */
    public class f implements InterfaceC0478je {
        public final /* synthetic */ C0454ie a;

        public f(C0239a2 c0239a2, C0454ie c0454ie) {
            this.a = c0454ie;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0478je
        public boolean a(@NonNull Context context) {
            this.a.getClass();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a2$g */
    public class g implements InterfaceC0478je {
        public final /* synthetic */ C0454ie a;

        public g(C0239a2 c0239a2, C0454ie c0454ie) {
            this.a = c0454ie;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0478je
        public boolean a(@NonNull Context context) {
            this.a.getClass();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a2$h */
    public class h implements InterfaceC0478je {
        public final /* synthetic */ C0454ie a;

        public h(C0239a2 c0239a2, C0454ie c0454ie) {
            this.a = c0454ie;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0478je
        public boolean a(@NonNull Context context) {
            return this.a.a(context);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a2$i */
    public class i implements InterfaceC0478je {
        public final /* synthetic */ C0454ie a;

        public i(C0239a2 c0239a2, C0454ie c0454ie) {
            this.a = c0454ie;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0478je
        public boolean a(@NonNull Context context) {
            return this.a.a(context);
        }
    }

    @NonNull
    public InterfaceC0478je a(@NonNull C0454ie c0454ie) {
        return new i(this, c0454ie);
    }

    @NonNull
    public InterfaceC0478je b(@NonNull C0454ie c0454ie) {
        return new h(this, c0454ie);
    }

    @NonNull
    public InterfaceC0478je c(@NonNull C0454ie c0454ie) {
        return new g(this, c0454ie);
    }

    @NonNull
    public InterfaceC0478je d(@NonNull C0454ie c0454ie) {
        return U2.a(29) ? new a(this, c0454ie) : U2.a(23) ? new b(this, c0454ie) : new c(this, c0454ie);
    }

    @NonNull
    public InterfaceC0478je e(@NonNull C0454ie c0454ie) {
        return U2.a(29) ? new d(this, c0454ie) : U2.a(23) ? new e(this, c0454ie) : new f(this, c0454ie);
    }
}

package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import defpackage.my3;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.v3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0766v3 implements InterfaceC0712t {

    @NonNull
    private final InterfaceC0543m4 a;

    @NonNull
    private final InterfaceExecutorC0786vn b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.v3$a */
    public class a extends Nm {
        public final /* synthetic */ my3 a;

        public a(my3 my3Var) {
            this.a = my3Var;
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            InterfaceC0543m4 interfaceC0543m4 = C0766v3.this.a;
            C0766v3 c0766v3 = C0766v3.this;
            my3 my3Var = this.a;
            c0766v3.getClass();
            interfaceC0543m4.a(C0489k0.a().a(new B3(my3Var).a()));
        }
    }

    public C0766v3(@NonNull InterfaceC0543m4 interfaceC0543m4, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this.a = interfaceC0543m4;
        this.b = interfaceExecutorC0786vn;
    }

    public void a(@NonNull List<my3> list) {
        for (my3 my3Var : list) {
            ((C0761un) this.b).execute(new a(my3Var));
        }
    }
}

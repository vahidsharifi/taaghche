package ir.mservices.mybook.invitation.link;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import defpackage.c23;
import defpackage.dl1;
import defpackage.el1;
import defpackage.fl1;
import defpackage.gl1;
import defpackage.gp1;
import defpackage.kb;
import defpackage.m70;
import defpackage.oi3;
import defpackage.ox2;
import defpackage.sk;
import defpackage.v5;
import defpackage.x8;
import defpackage.xa2;

/* JADX INFO: loaded from: classes2.dex */
public final class InvitationLinkViewModel extends sk {
    public final oi3 c;
    public MutableLiveData<Boolean> d;
    public MutableLiveData<Boolean> e;
    public MutableLiveData<Boolean> f;
    public MutableLiveData<dl1> g;
    public MutableLiveData<String> h;
    public MutableLiveData<String> i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvitationLinkViewModel(Application application, oi3 oi3Var) {
        super(application);
        kb.f(oi3Var, "repository");
        this.c = oi3Var;
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.b = new m70();
        c();
    }

    public final void a() {
        MutableLiveData<String> mutableLiveData = this.h;
        dl1 value = this.g.getValue();
        mutableLiveData.setValue(value != null ? value.getLink() : null);
    }

    public final void b() {
        MutableLiveData<String> mutableLiveData = this.i;
        dl1 value = this.g.getValue();
        mutableLiveData.setValue(value != null ? value.getShareText() : null);
    }

    public final void c() {
        this.d.setValue(Boolean.TRUE);
        xa2<ox2<dl1>> xa2VarD = this.c.d.c().b().h(c23.c).d(v5.a());
        gp1 gp1Var = new gp1(new el1(new gl1(this), 0), new x8(new fl1(this), 2));
        xa2VarD.f(gp1Var);
        m70 m70Var = this.b;
        if (m70Var != null) {
            m70Var.a(gp1Var);
        }
    }
}

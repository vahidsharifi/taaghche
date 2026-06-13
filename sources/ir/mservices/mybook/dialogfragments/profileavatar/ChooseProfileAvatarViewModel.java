package ir.mservices.mybook.dialogfragments.profileavatar;

import android.app.Application;
import android.widget.Toast;
import defpackage.ab2;
import defpackage.c23;
import defpackage.f7;
import defpackage.g60;
import defpackage.gh;
import defpackage.gp1;
import defpackage.he0;
import defpackage.ih;
import defpackage.jh;
import defpackage.kb;
import defpackage.kx3;
import defpackage.om;
import defpackage.ox2;
import defpackage.pk2;
import defpackage.r80;
import defpackage.rm0;
import defpackage.s51;
import defpackage.sk;
import defpackage.t51;
import defpackage.v5;
import defpackage.v9;
import defpackage.w8;
import defpackage.xa2;
import ir.mservices.mybook.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class ChooseProfileAvatarViewModel extends sk {
    public final Application c;
    public final w8 d;
    public final kx3 e;
    public final g60 f;
    public final pk2 g;
    public gp1 h;
    public gp1 i;

    public interface a {
        void d2(ArrayList<gh> arrayList);
    }

    public final class b extends t51<s51> {
        public b() {
            super(ChooseProfileAvatarViewModel.this.d, ChooseProfileAvatarViewModel.this.f, ChooseProfileAvatarViewModel.this.e, true);
        }

        @Override // defpackage.t51
        public final void a() {
            Toast.makeText(ChooseProfileAvatarViewModel.this.c, R.string.connection_error, 0).show();
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
            Toast.makeText(ChooseProfileAvatarViewModel.this.c, R.string.connection_error, 0).show();
        }

        @Override // defpackage.t51
        public final void c(s51 s51Var) {
        }
    }

    public final class c extends t51<ih> {
        public final a e;
        public final /* synthetic */ ChooseProfileAvatarViewModel f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ChooseProfileAvatarViewModel chooseProfileAvatarViewModel, a aVar) {
            super(chooseProfileAvatarViewModel.d, chooseProfileAvatarViewModel.f, chooseProfileAvatarViewModel.e, true);
            kb.f(aVar, "callback");
            this.f = chooseProfileAvatarViewModel;
            this.e = aVar;
        }

        @Override // defpackage.t51
        public final void a() {
            Toast.makeText(this.f.c, R.string.connection_error, 0).show();
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
            Toast.makeText(this.f.c, R.string.connection_error, 0).show();
        }

        @Override // defpackage.t51
        public final void c(s51 s51Var) {
            ArrayList<gh> arrayList = new ArrayList<>();
            arrayList.addAll(((ih) s51Var).getAvatars());
            this.e.d2(arrayList);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseProfileAvatarViewModel(Application application, v9 v9Var, he0 he0Var, w8 w8Var, kx3 kx3Var, rm0 rm0Var, om omVar, g60 g60Var, pk2 pk2Var) {
        super(application);
        kb.f(he0Var, "dbRepository");
        kb.f(kx3Var, "workerManager");
        kb.f(rm0Var, "downloadHandler");
        kb.f(omVar, "bookCoverRepository");
        kb.f(g60Var, "commonServiceProxy");
        kb.f(pk2Var, "prefs");
        this.c = application;
        this.d = w8Var;
        this.e = kx3Var;
        this.f = g60Var;
        this.g = pk2Var;
    }

    public final ArrayList<gh> a(a aVar) {
        kb.f(aVar, "callback");
        ArrayList<gh> arrayList = new ArrayList<>();
        jh jhVar = this.d.u.get();
        kb.e(jhVar, "avatarService.get()");
        xa2<ox2<ih>> xa2VarA = jhVar.a();
        f7 f7Var = f7.f;
        xa2VarA.getClass();
        xa2 xa2VarD = new ab2(xa2VarA, f7Var).h(c23.c).d(v5.a());
        gp1 gp1Var = new gp1(new c(this, aVar), new r80() { // from class: u20
            @Override // defpackage.r80
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
        xa2VarD.f(gp1Var);
        this.h = gp1Var;
        return arrayList;
    }
}

package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.FragmentIntroCheckInBinding;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class g10 extends na1 {
    public static final /* synthetic */ int y = 0;
    public FragmentIntroCheckInBinding p;
    public yj1 q;
    public final String[] r = new String[2];
    public um1 s;

    @Override // defpackage.t42
    public final boolean D2() {
        return false;
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
    }

    public final void P2(boolean z) {
        String str;
        if (ContextCompat.checkSelfPermission(this.h, this.r[0]) == 0 || ContextCompat.checkSelfPermission(this.h, this.r[1]) == 0) {
            ((MainActivity) this.h).N0();
            return;
        }
        if (z) {
            boolean zC = this.f.c();
            boolean z2 = (Build.VERSION.SDK_INT > 23 && ActivityCompat.shouldShowRequestPermissionRationale(this.h, this.r[0])) || ActivityCompat.shouldShowRequestPermissionRationale(this.h, this.r[1]);
            if (!zC) {
                this.h.U(null, getString(R.string.check_permission), getString(R.string.got_it), new uq1(this, 2));
                return;
            }
            if (z2) {
                this.h.U(null, getString(R.string.check_permission), getString(R.string.got_it), new tq1(this, 3));
                return;
            }
            try {
            } catch (Exception e) {
                e.printStackTrace();
            }
            if ("fa".equalsIgnoreCase(Locale.getDefault().getLanguage())) {
                str = "مکان";
                this.h.U(null, String.format(getString(R.string.check_is_denied), str), "باشه", new xo(this, 4));
            } else {
                str = "Location";
                this.h.U(null, String.format(getString(R.string.check_is_denied), str), "باشه", new xo(this, 4));
            }
        }
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        String[] strArr = this.r;
        strArr[0] = "android.permission.ACCESS_FINE_LOCATION";
        strArr[1] = "android.permission.ACCESS_COARSE_LOCATION";
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.q = (yj1) arguments.getSerializable("data");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        FragmentIntroCheckInBinding fragmentIntroCheckInBindingInflate = FragmentIntroCheckInBinding.inflate(layoutInflater);
        this.p = fragmentIntroCheckInBindingInflate;
        ViewCompat.setElevation(fragmentIntroCheckInBindingInflate.imgBack, 4.0f);
        if (!ma0.m(this.q.title)) {
            this.p.title.setText(this.q.title);
            this.p.title.setTypeface(b21.a(this.h, "NazanintarB"));
        }
        if (!ma0.m(this.q.text)) {
            this.p.txtDescription.setHtmlText(Html.fromHtml(this.q.text));
        }
        if (!ma0.m(this.q.buttonText)) {
            this.p.btnCheckIn.setText(this.q.buttonText);
        }
        if (!ma0.m(this.q.imageUri)) {
            qk2.f(this.h).n(ma0.f(this.q.imageUri, 0, qk2.c(300.0f, this.h))).B(this.p.imgCheckIn);
        }
        this.p.imgBack.setOnClickListener(new sy(this, 6));
        this.p.btnCheckIn.setOnClickListener(new yy(this, 9));
        return this.p.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.s = this.g.b(cg2.class).a(new iy1(this, 2));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.g.a(this.s);
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return null;
    }
}

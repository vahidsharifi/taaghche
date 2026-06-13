package defpackage;

import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import ir.mservices.mybook.databinding.FragmentIntroCheckInBinding;

/* JADX INFO: loaded from: classes2.dex */
public class d10 extends ma1 {
    public static final /* synthetic */ int i = 0;
    public FragmentIntroCheckInBinding g;
    public yj1 h;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.h = (yj1) arguments.getSerializable("data");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        FragmentIntroCheckInBinding fragmentIntroCheckInBindingInflate = FragmentIntroCheckInBinding.inflate(layoutInflater);
        this.g = fragmentIntroCheckInBindingInflate;
        ViewCompat.setElevation(fragmentIntroCheckInBindingInflate.imgBack, 4.0f);
        if (!ma0.m(this.h.title)) {
            this.g.title.setText(this.h.title);
            this.g.title.setTypeface(b21.a(this.a, "NazanintarB"));
        }
        if (!ma0.m(this.h.text)) {
            this.g.txtDescription.setHtmlText(Html.fromHtml(this.h.text));
        }
        if (!ma0.m(this.h.buttonText)) {
            this.g.btnCheckIn.setText(this.h.buttonText);
        }
        if (!ma0.m(this.h.imageUri)) {
            qk2.f(this.a).n(ma0.f(this.h.imageUri, 0, qk2.c(300.0f, this.a))).B(this.g.imgCheckIn);
        }
        this.g.imgBack.setOnClickListener(new x10(this, 4));
        this.g.btnCheckIn.setOnClickListener(new ty(this, 6));
        return this.g.getRoot();
    }

    @Override // defpackage.s42
    public final CharSequence v2() {
        return null;
    }
}

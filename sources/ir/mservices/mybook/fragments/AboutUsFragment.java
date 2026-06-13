package ir.mservices.mybook.fragments;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.OnClick;
import butterknife.Optional;
import defpackage.f5;
import defpackage.g13;
import defpackage.ma0;
import defpackage.mc;
import defpackage.my0;
import defpackage.tf3;
import defpackage.w91;
import defpackage.y71;
import ir.mservices.mybook.BuildConfig;
import ir.mservices.mybook.R;
import ir.mservices.mybook.utils.Question;
import ir.mservices.mybook.utils.QuestionListHolder;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AboutUsFragment extends w91 {
    public Question[] A;

    @Optional
    @InjectView(R.id.btnCheckForUpdate)
    public FrameLayout btnCheckForUpdate;

    @Optional
    @InjectView(R.id.divider)
    public View divider;

    @Optional
    @InjectView(R.id.AboutUsPopularQuestions)
    public LinearLayout linearQuestions;

    @Optional
    @InjectView(R.id.btnUpdateProgress)
    public LProgressWheel progressUpdate;

    @Optional
    @InjectView(R.id.root)
    public View root;

    @Optional
    @InjectView(R.id.btnUpdateText)
    public TextView txtUpdateText;

    @Optional
    @InjectView(R.id.txtVersion)
    public TextView txtVersion;

    public class a extends g13.a {
        public a() {
            super();
        }

        @Override // g13.a
        public final void d(String str) {
            if (ma0.m(str)) {
                return;
            }
            AboutUsFragment.this.L2(str, null);
        }

        @Override // g13.a
        public final void e(String str) {
        }
    }

    @Override // defpackage.t42
    public final void M2() {
        this.txtUpdateText.setVisibility(8);
        this.progressUpdate.setVisibility(0);
        this.btnCheckForUpdate.setEnabled(false);
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        this.divider.setBackgroundColor(mcVar.u0(this.h));
        this.btnCheckForUpdate.setBackground(mcVar.X1(this.h));
        this.linearQuestions.setBackgroundColor(mcVar.S1(this.h));
        this.root.setBackgroundColor(mcVar.S1(this.h));
        if (this.A != null) {
            for (int i = 0; i < this.linearQuestions.getChildCount(); i++) {
                ((TextView) this.linearQuestions.getChildAt(i).findViewById(R.id.faqPopularQuestionAnswer)).setTextColor(mcVar.Q1(this.h));
            }
        }
    }

    @OnClick({R.id.btnCheckForUpdate})
    @Optional
    public void btnCheckForUpdateListener() {
        boolean z;
        f5 f5VarA = f5.a(this.h);
        y2();
        getResources().getString(R.string.click_on_check_update);
        String.valueOf(this.c.d().id);
        f5VarA.getClass();
        M2();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(getResources().getString(R.string.google_play)));
        List<String> listH = ma0.h(this.h, intent);
        intent.setData(Uri.parse(getResources().getString(R.string.myket)));
        List<String> listH2 = ma0.h(this.h, intent);
        int i = 0;
        while (true) {
            try {
                ArrayList arrayList = (ArrayList) listH2;
                if (i >= arrayList.size()) {
                    break;
                }
                int i2 = 0;
                while (true) {
                    ArrayList arrayList2 = (ArrayList) listH;
                    if (i2 >= arrayList2.size()) {
                        z = false;
                        break;
                    } else {
                        if (((String) arrayList2.get(i2)).equalsIgnoreCase((String) arrayList.get(i))) {
                            z = true;
                            break;
                        }
                        i2++;
                    }
                }
                if (z) {
                    int i3 = i - 1;
                    arrayList.remove(i);
                    i = i3;
                }
                i++;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        ((ArrayList) listH).addAll(listH2);
        this.a.b.e(listH, new a());
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Question[] questionArr;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_about_us, viewGroup, false);
        ButterKnife.inject(this, viewInflate);
        this.txtVersion.setText(tf3.b(String.format("%s %s", getResources().getString(R.string.version), BuildConfig.VERSION_NAME)));
        try {
            questionArr = ((QuestionListHolder) new y71().c(my0.o(getResources().openRawResource(R.raw.questions)), QuestionListHolder.class)).questions;
        } catch (Exception unused) {
            questionArr = null;
        }
        this.A = questionArr;
        if (questionArr != null) {
            for (Question question : questionArr) {
                LinearLayout linearLayout = this.linearQuestions;
                View viewInflate2 = this.h.getLayoutInflater().inflate(R.layout.item_faq, (ViewGroup) linearLayout, false);
                ((TextView) viewInflate2.findViewById(R.id.faqPopularQuestionTitle)).setText(question.title);
                ((TextView) viewInflate2.findViewById(R.id.faqPopularQuestionAnswer)).setText(question.answer);
                ((TextView) viewInflate2.findViewById(R.id.faqPopularQuestionAnswer)).setLineSpacing(0.0f, 1.1f);
                ((TextView) viewInflate2.findViewById(R.id.faqPopularQuestionAnswer)).setTextColor(getResources().getColor(R.color.text_primary));
                linearLayout.addView(viewInflate2);
            }
        }
        return viewInflate;
    }

    @Override // defpackage.t42
    public final void v2() {
        this.progressUpdate.setVisibility(8);
        this.txtUpdateText.setVisibility(0);
        this.btnCheckForUpdate.setEnabled(true);
    }

    @Override // defpackage.t42
    public final CharSequence y2() {
        return getResources().getString(R.string.page_about_us);
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return getResources().getString(R.string.about_us);
    }
}

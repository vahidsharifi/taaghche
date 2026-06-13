package ir.mservices.mybook.fragments;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.b21;
import defpackage.f5;
import defpackage.lc1;
import defpackage.u90;
import defpackage.zn;
import ir.mservices.mybook.R;
import ir.mservices.presentation.views.PagerSlidingTabStrip;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class PdfContentDialogFragment extends lc1 {

    @Optional
    @InjectView(R.id.contentFragmentBack)
    public View back;
    public zn g;
    public u90 h;

    @Optional
    @InjectView(R.id.swipe_list_pager_indicator)
    public PagerSlidingTabStrip indicator;

    @Optional
    @InjectView(R.id.swipe_list_pager)
    public ViewPager pager;

    @Optional
    @InjectView(R.id.contentFragmentTitle)
    public TextView title;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PdfContentDialogFragment.this.getDialog().dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.g = zn.deserialize(getArguments());
        try {
            f5 f5VarA = f5.a(this.a);
            getResources().getString(R.string.pdf_reader);
            ((String) v2()).toString();
            this.g.getBook().getTitle();
            f5VarA.getClass();
        } catch (Exception unused) {
        }
        BookMarksFragment bookMarksFragment = new BookMarksFragment();
        bookMarksFragment.setArguments(this.g.serialize(new Bundle()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(bookMarksFragment);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(getResources().getString(R.string.book_marks));
        this.h = new u90(getChildFragmentManager(), arrayList, arrayList2);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(this.a, android.R.style.Theme.NoTitleBar);
        dialog.getWindow().getAttributes().windowAnimations = R.style.DialogAnimationSlideHorizontal;
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = LayoutInflater.from(this.a).inflate(R.layout.fragment_content, (ViewGroup) null, false);
        ButterKnife.inject(this, viewInflate);
        this.pager.setAdapter(this.h);
        this.indicator.setViewPager(this.pager);
        this.indicator.c(b21.a(this.a, "Nazanintar"));
        this.title.setText(this.g.getBook().getTitle());
        this.back.setOnClickListener(new a());
        return viewInflate;
    }

    @Override // defpackage.s42
    public final CharSequence v2() {
        return getResources().getString(R.string.book_marks) + " " + getResources().getString(R.string.pdf_persion);
    }
}

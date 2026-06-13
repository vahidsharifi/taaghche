package ir.taaghche.generics.base;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.DisplayCutout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.a;
import defpackage.fo0;
import defpackage.mc;
import defpackage.qj;
import defpackage.qk2;
import defpackage.qk3;
import defpackage.ru1;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.CheckBox;
import ir.taaghche.generics.base.d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d extends com.google.android.material.bottomsheet.b {
    public static final /* synthetic */ int j = 0;
    public FrameLayout a;
    public LinearLayout b;
    public NestedScrollView c;
    public carbon.widget.FrameLayout d;
    public FrameLayout e;
    public LayoutInflater f;
    public ViewGroup g;
    public MservicesActivity h;
    public final ArrayList<ImageView> i = new ArrayList<>();

    public interface a {
        String getTitle();
    }

    public static class b implements a {
        public final String a;
        public final CompoundButton.OnCheckedChangeListener b;
        public final boolean c;

        public b(String str, boolean z, CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
            this.a = str;
            this.c = z;
            this.b = onCheckedChangeListener;
        }

        @Override // ir.taaghche.generics.base.d.a
        public final String getTitle() {
            return this.a;
        }
    }

    public static class c extends e {
        public final int d;

        public c(int i, String str, View.OnClickListener onClickListener) {
            super(str, onClickListener);
            this.d = i;
        }
    }

    /* JADX INFO: renamed from: ir.taaghche.generics.base.d$d, reason: collision with other inner class name */
    public static class C0154d extends e {
        public final boolean d;

        public C0154d(String str, boolean z, View.OnClickListener onClickListener) {
            super(str, onClickListener);
            this.d = z;
        }
    }

    public static class e implements a {
        public final String a;
        public final View.OnClickListener b;
        public final boolean c = true;

        public e(String str, View.OnClickListener onClickListener) {
            this.a = str;
            this.b = onClickListener;
        }

        @Override // ir.taaghche.generics.base.d.a
        public final String getTitle() {
            return this.a;
        }
    }

    public abstract void A2(mc mcVar);

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.h = (MservicesActivity) getActivity();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.CustomBottomSheetDialogTheme);
    }

    @Override // com.google.android.material.bottomsheet.b, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: n42
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                d dVar = this.a;
                int i = d.j;
                dVar.getClass();
                View viewFindViewById = ((a) dialogInterface).findViewById(R.id.design_bottom_sheet);
                if (viewFindViewById != null) {
                    if (dVar.e.getVisibility() == 0) {
                        dVar.e.setVisibility(4);
                        viewFindViewById.postDelayed(new tu1(dVar, viewFindViewById, 5), 100L);
                    }
                    BottomSheetBehavior.g(viewFindViewById).a(new p42(dVar));
                }
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        FrameLayout frameLayout = (FrameLayout) layoutInflater.inflate(R.layout.dialog_bottom_sheet, viewGroup, false);
        this.a = frameLayout;
        this.b = (LinearLayout) frameLayout.findViewById(R.id.bottomSheetPanel);
        this.c = (NestedScrollView) this.a.findViewById(R.id.scrollView);
        this.d = (carbon.widget.FrameLayout) this.a.findViewById(R.id.headerContainer);
        this.e = (FrameLayout) this.a.findViewById(R.id.footerContainer);
        this.b.setBackground(qk3.b().J(getActivity()));
        this.f = layoutInflater;
        this.g = viewGroup;
        View viewX2 = x2(layoutInflater, viewGroup);
        if (viewX2 != null) {
            this.d.addView(viewX2);
            viewX2.post(new fo0(this, viewX2, 2));
            this.d.setVisibility(0);
        } else {
            this.d.setVisibility(8);
        }
        List<a> listY2 = y2();
        int i = 3;
        if (listY2.size() != 0) {
            for (a aVar : listY2) {
                if (listY2.indexOf(aVar) != 0) {
                    View view = new View(getActivity());
                    view.setLayoutParams(new LinearLayout.LayoutParams(-1, getResources().getDimensionPixelSize(R.dimen.height_divider)));
                    view.setBackgroundColor(qk3.b().u0(getActivity()));
                    this.b.addView(view);
                }
                View viewInflate = this.f.inflate(R.layout.item_bottomsheet, this.g, false);
                viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, qk2.c(50.0f, getActivity())));
                TextView textView = (TextView) viewInflate.findViewById(R.id.bottomSheetItemTitle);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.bottomSheetItemImage);
                this.i.add(imageView);
                CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.bottomSheetItemCheckBox);
                textView.setText(aVar.getTitle());
                textView.setTextColor(qk3.b().Q1(getActivity()));
                if (aVar instanceof c) {
                    imageView.setVisibility(0);
                    checkBox.setVisibility(8);
                    Drawable drawableWrap = DrawableCompat.wrap(AppCompatResources.getDrawable(getActivity(), ((c) aVar).d));
                    DrawableCompat.setTint(drawableWrap, qk3.b().F1(getActivity()));
                    imageView.setImageDrawable(drawableWrap);
                } else if (aVar instanceof C0154d) {
                    imageView.setVisibility(((C0154d) aVar).d ? 0 : 4);
                    checkBox.setVisibility(8);
                    Drawable drawableWrap2 = DrawableCompat.wrap(AppCompatResources.getDrawable(getActivity(), R.drawable.ic_checked_black));
                    DrawableCompat.setTint(drawableWrap2, qk3.b().F1(getActivity()));
                    imageView.setImageDrawable(drawableWrap2);
                } else if (aVar instanceof e) {
                    imageView.setVisibility(8);
                    textView.setPadding(this.h.getResources().getDimensionPixelOffset(R.dimen.new_half_large_padding), 0, this.h.getResources().getDimensionPixelOffset(R.dimen.new_half_large_padding), 0);
                    checkBox.setVisibility(8);
                } else if (aVar instanceof b) {
                    imageView.setVisibility(8);
                    checkBox.setVisibility(0);
                    checkBox.setChecked(((b) aVar).c);
                }
                if (aVar instanceof e) {
                    viewInflate.setOnClickListener(new qj(this, aVar, i));
                } else if (aVar instanceof b) {
                    checkBox.setOnCheckedChangeListener(((b) aVar).b);
                }
                this.b.addView(viewInflate);
            }
        }
        View viewZ2 = z2(this.f, this.g);
        if (viewZ2 != null) {
            this.e.addView(viewZ2);
            viewZ2.post(new ru1(this, viewZ2, i));
            this.e.setVisibility(0);
        } else {
            this.e.setVisibility(8);
        }
        this.d.setBackground(qk3.b().J(this.h));
        A2(qk3.b());
        return this.a;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: o42
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                d dVar = this.a;
                int i = d.j;
                BottomSheetBehavior.g(((a) dVar.getDialog()).findViewById(R.id.design_bottom_sheet)).m(3);
            }
        });
    }

    public final void v2(View view) {
        DisplayCutout displayCutout;
        int i = ((qk2.i(this.h) + ((Build.VERSION.SDK_INT < 28 || (displayCutout = this.h.getWindow().getDecorView().getRootView().getRootWindowInsets().getDisplayCutout()) == null) ? 0 : displayCutout.getSafeInsetBottom() + displayCutout.getSafeInsetTop())) - qk2.n(this.h)) - view.getTop();
        this.e.setTranslationY(i - r3.getHeight());
    }

    public String w2() {
        return null;
    }

    public View x2(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        String strW2 = w2();
        if (strW2 == null) {
            return null;
        }
        View viewInflate = layoutInflater.inflate(R.layout.item_bottomsheet_header, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.title);
        View viewFindViewById = viewInflate.findViewById(R.id.divider);
        textView.setText(strW2);
        textView.setTextColor(qk3.b().A0(this.h));
        viewFindViewById.setBackgroundColor(qk3.b().u0(this.h));
        return viewInflate;
    }

    public List<a> y2() {
        return new ArrayList();
    }

    public View z2(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        return null;
    }
}

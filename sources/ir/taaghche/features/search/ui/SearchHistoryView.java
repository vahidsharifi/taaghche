package ir.taaghche.features.search.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.b33;
import defpackage.bp;
import defpackage.i43;
import defpackage.je0;
import defpackage.jp;
import defpackage.jq3;
import defpackage.kb;
import defpackage.kg3;
import defpackage.l32;
import defpackage.m41;
import defpackage.oi3;
import defpackage.oq1;
import defpackage.qk2;
import defpackage.ry0;
import defpackage.x23;
import defpackage.y31;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class SearchHistoryView extends LinearLayout {
    public static final /* synthetic */ int s = 0;
    public FrameLayout a;
    public TextView b;
    public ir.mservices.presentation.TextView c;
    public ir.mservices.presentation.TextView d;
    public RecyclerView e;
    public RecyclerView f;
    public LinearLayoutManager g;
    public LinearLayoutManager h;
    public oq1 i;
    public i43 j;
    public oi3 k;
    public bp l;
    public y31<? super View, jq3> m;
    public m41<? super View, ? super jp, jq3> n;
    public y31<? super View, jq3> o;
    public List<? extends jp> p;
    public List<l32> q;
    public b33 r;

    public SearchHistoryView(Context context, AttributeSet attributeSet) {
        kb.f(context, "context");
        new LinkedHashMap();
        super(context, attributeSet);
        this.p = new ArrayList();
        this.q = new ArrayList();
        c();
    }

    public final ry0 a(int i, int i2, String str) {
        ry0 ry0Var = new ry0();
        ry0Var.addItem(i, i2, str);
        return ry0Var;
    }

    public final void b() {
        TextView textView = this.b;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ir.mservices.presentation.TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        ir.mservices.presentation.TextView textView3 = this.d;
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(8);
    }

    public final void c() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        this.a = frameLayout;
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setGravity(17);
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setTextSize(0, getContext().getResources().getDimension(R.dimen.text_size_small));
        }
        TextView textView3 = this.b;
        if (textView3 != null) {
            textView3.setPadding(getContext().getResources().getDimensionPixelOffset(R.dimen.new_small_padding), 0, getContext().getResources().getDimensionPixelOffset(R.dimen.new_small_padding), 0);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 3;
        layoutParams.leftMargin = getContext().getResources().getDimensionPixelOffset(R.dimen.new_micro_padding);
        layoutParams.topMargin = getContext().getResources().getDimensionPixelOffset(R.dimen.new_small_padding);
        layoutParams.bottomMargin = getContext().getResources().getDimensionPixelOffset(R.dimen.new_micro_padding);
        TextView textView4 = this.b;
        if (textView4 != null) {
            textView4.setLayoutParams(layoutParams);
        }
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.ic_arrow_left_green);
        kb.c(drawable);
        Drawable drawableWrap = DrawableCompat.wrap(drawable);
        kb.e(drawableWrap, "wrap(drawableNormal!!)");
        DrawableCompat.setTint(drawableWrap.mutate(), ContextCompat.getColor(getContext(), R.color.text_secondary));
        SpannableString spannableStringL = qk2.l(getContext(), getContext().getResources().getString(R.string.search_clear_items), drawable);
        spannableStringL.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.text_secondary)), 0, spannableStringL.length() - 1, 17);
        TextView textView5 = this.b;
        if (textView5 != null) {
            textView5.setText(spannableStringL);
        }
        TextView textView6 = this.b;
        if (textView6 != null) {
            textView6.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.bg_ripple_search_clear_item));
        }
        TextView textView7 = this.b;
        if (textView7 != null) {
            je0.D(textView7, new kg3(this, 11));
        }
        FrameLayout frameLayout2 = this.a;
        if (frameLayout2 != null) {
            frameLayout2.addView(this.b, 0);
        }
        ir.mservices.presentation.TextView textView8 = new ir.mservices.presentation.TextView(getContext());
        textView8.setGravity(17);
        textView8.setTextSize(0, textView8.getContext().getResources().getDimension(R.dimen.text_size_small));
        textView8.setPadding(textView8.getContext().getResources().getDimensionPixelOffset(R.dimen.new_small_padding), 0, textView8.getContext().getResources().getDimensionPixelOffset(R.dimen.new_small_padding), 0);
        textView8.setTypeFaceStyle(1);
        textView8.setTextColor(ContextCompat.getColor(textView8.getContext(), R.color.text_secondary));
        textView8.setText(textView8.getContext().getResources().getText(R.string.search_book_history_title));
        this.c = textView8;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 5;
        layoutParams2.rightMargin = getContext().getResources().getDimensionPixelOffset(R.dimen.new_medium_padding);
        layoutParams2.topMargin = getContext().getResources().getDimensionPixelOffset(R.dimen.new_small_padding);
        layoutParams2.bottomMargin = getContext().getResources().getDimensionPixelOffset(R.dimen.new_small_padding);
        ir.mservices.presentation.TextView textView9 = this.c;
        if (textView9 != null) {
            textView9.setLayoutParams(layoutParams2);
        }
        FrameLayout frameLayout3 = this.a;
        if (frameLayout3 != null) {
            frameLayout3.addView(this.c, 1);
        }
        addView(this.a, 0);
        this.g = new LinearLayoutManager(getContext(), 0, true);
        RecyclerView recyclerView = new RecyclerView(getContext());
        this.e = recyclerView;
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(this.g);
        }
        RecyclerView recyclerView3 = this.e;
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(new x23(getContext()));
        }
        RecyclerView recyclerView4 = this.e;
        if (recyclerView4 != null) {
            recyclerView4.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.design_box_bg_gradient));
        }
        addView(this.e, 1);
        ir.mservices.presentation.TextView textView10 = new ir.mservices.presentation.TextView(getContext());
        textView10.setGravity(17);
        textView10.setTextSize(0, textView10.getContext().getResources().getDimension(R.dimen.text_size_small));
        textView10.setTypeFaceStyle(1);
        textView10.setTextColor(ContextCompat.getColor(textView10.getContext(), R.color.text_secondary));
        textView10.setPadding(textView10.getContext().getResources().getDimensionPixelOffset(R.dimen.new_small_padding), 0, textView10.getContext().getResources().getDimensionPixelOffset(R.dimen.new_small_padding), 0);
        textView10.setText(textView10.getContext().getResources().getString(R.string.search_input_history_title));
        this.d = textView10;
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 5;
        layoutParams3.rightMargin = getContext().getResources().getDimensionPixelOffset(R.dimen.new_medium_padding);
        layoutParams3.topMargin = getContext().getResources().getDimensionPixelOffset(R.dimen.new_small_padding);
        layoutParams3.bottomMargin = getContext().getResources().getDimensionPixelOffset(R.dimen.new_small_padding);
        textView10.setLayoutParams(layoutParams3);
        addView(this.d, 2);
        this.h = new LinearLayoutManager(getContext(), 1, false);
        RecyclerView recyclerView5 = new RecyclerView(getContext());
        this.f = recyclerView5;
        recyclerView5.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        RecyclerView recyclerView6 = this.f;
        if (recyclerView6 != null) {
            recyclerView6.setLayoutManager(this.h);
        }
        RecyclerView recyclerView7 = this.f;
        if (recyclerView7 != null) {
            recyclerView7.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.design_box_bg_gradient));
        }
        addView(this.f, 3);
        b();
    }

    public final void d(ry0 ry0Var) {
        b33 b33Var = this.r;
        if (b33Var != null) {
            ((MainActivity) b33Var).a1(ry0Var, 0);
        }
    }

    public final oi3 getAppRepository() {
        return this.k;
    }

    public final List<jp> getBookItems() {
        return this.p;
    }

    public final List<l32> getInputItems() {
        return this.q;
    }

    public final bp getMetrics() {
        return this.l;
    }

    public final m41<View, jp, jq3> getOnBookHistoryItemClickListener() {
        return this.n;
    }

    public final y31<View, jq3> getOnClearClickListener() {
        return this.m;
    }

    public final y31<View, jq3> getOnInputHistoryItemClickListener() {
        return this.o;
    }

    public final b33 getSearchDelegate() {
        return this.r;
    }

    public final void setAppRepository(oi3 oi3Var) {
        this.k = oi3Var;
    }

    public final void setBookItems(List<? extends jp> list) {
        this.p = list;
    }

    public final void setInputItems(List<l32> list) {
        this.q = list;
    }

    public final void setMetrics(bp bpVar) {
        this.l = bpVar;
    }

    public final void setOnBookHistoryItemClickListener(m41<? super View, ? super jp, jq3> m41Var) {
        this.n = m41Var;
    }

    public final void setOnClearClickListener(y31<? super View, jq3> y31Var) {
        this.m = y31Var;
    }

    public final void setOnInputHistoryItemClickListener(y31<? super View, jq3> y31Var) {
        this.o = y31Var;
    }

    public final void setSearchDelegate(b33 b33Var) {
        this.r = b33Var;
    }

    public SearchHistoryView(Context context, AttributeSet attributeSet, int i) {
        kb.f(context, "context");
        new LinkedHashMap();
        super(context, attributeSet, i);
        this.p = new ArrayList();
        this.q = new ArrayList();
        c();
    }
}

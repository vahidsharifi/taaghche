package ir.mservices.mybook.reader.epub.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.OnClick;
import butterknife.Optional;
import defpackage.a21;
import defpackage.am1;
import defpackage.fr0;
import defpackage.ij3;
import defpackage.jb1;
import defpackage.ma0;
import defpackage.pr0;
import defpackage.qk2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.adapters.EpubSearchAdapter;
import ir.mservices.mybook.core.MyBookApplication;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;
import ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView;
import ir.mservices.presentation.views.EditText;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class EpubSearchViewDialogFragment extends jb1 {

    @Optional
    @InjectView(R.id.background)
    public View background;

    @Optional
    @InjectView(R.id.dialogSearchCancel)
    public ImageView closeButton;
    public String g;
    public String h;
    public String i;
    public ij3 j;

    @Optional
    @InjectView(R.id.list)
    public StickyListHeadersListView listView;
    public int m;
    public pr0 p;
    public am1<fr0.a> q;
    public c r;
    public h s;

    @Optional
    @InjectView(R.id.dialogSearchBtn)
    public ImageView searchButton;

    @Optional
    @InjectView(R.id.dialogSearchEditText)
    public EditText searchEditText;

    @Optional
    @InjectView(R.id.searchLayout)
    public View searchLayout;
    public boolean k = true;
    public boolean l = true;
    public List<fr0.a> n = new ArrayList();
    public boolean o = true;
    public g y = new g();

    public class a implements am1<fr0.a> {
        public a() {
        }

        @Override // defpackage.am1
        public final void a(fr0.a aVar) {
            fr0.a aVar2 = aVar;
            h hVar = EpubSearchViewDialogFragment.this.s;
            if (hVar != null) {
                EpubReaderActivity epubReaderActivity = (EpubReaderActivity) hVar;
                epubReaderActivity.g0();
                epubReaderActivity.H.e(aVar2.a());
            }
            EpubSearchViewDialogFragment.this.closeEveryThings();
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Dialog a;

        public b(Dialog dialog) {
            this.a = dialog;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (EpubSearchViewDialogFragment.this.isAdded()) {
                EpubSearchViewDialogFragment.this.searchEditText.requestFocus();
                this.a.getWindow().setSoftInputMode(4);
                qk2.z(EpubSearchViewDialogFragment.this.searchEditText);
            }
        }
    }

    public class c extends EpubSearchAdapter {
        public c(Context context, int i, ij3 ij3Var, Typeface typeface, boolean z, am1 am1Var, pr0 pr0Var) {
            super(context, ij3Var, typeface, z, am1Var, pr0Var);
        }
    }

    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            qk2.s(EpubSearchViewDialogFragment.this.searchEditText);
            return false;
        }
    }

    public class e implements TextWatcher {
        public Timer a = new Timer();

        public class a extends TimerTask {
            public final /* synthetic */ Editable a;

            /* JADX INFO: renamed from: ir.mservices.mybook.reader.epub.ui.EpubSearchViewDialogFragment$e$a$a, reason: collision with other inner class name */
            public class RunnableC0148a implements Runnable {
                public RunnableC0148a() {
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<fr0$a>] */
                /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<fr0$a>] */
                @Override // java.lang.Runnable
                public final void run() {
                    c cVar = EpubSearchViewDialogFragment.this.r;
                    cVar.c.clear();
                    cVar.c.add(new fr0.a(-1));
                    cVar.notifyDataSetChanged();
                    a aVar = a.this;
                    EpubSearchViewDialogFragment.this.r.j.filter(aVar.a.toString());
                }
            }

            public a(Editable editable) {
                this.a = editable;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                MyBookApplication.k(new RunnableC0148a());
            }
        }

        public e() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            this.a.cancel();
            Timer timer = new Timer();
            this.a = timer;
            timer.schedule(new a(editable), 600L);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            EpubSearchViewDialogFragment epubSearchViewDialogFragment = EpubSearchViewDialogFragment.this;
            StickyListHeadersListView stickyListHeadersListView = epubSearchViewDialogFragment.listView;
            epubSearchViewDialogFragment.getClass();
            if (stickyListHeadersListView.g(8)) {
                stickyListHeadersListView.b.smoothScrollToPositionFromTop(0, (stickyListHeadersListView.h == null ? 0 : stickyListHeadersListView.e(0)) - (stickyListHeadersListView.j ? 0 : stickyListHeadersListView.n));
            }
        }
    }

    public class g implements TextView.OnEditorActionListener {
        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            return i == 3;
        }
    }

    public interface h {
    }

    @OnClick({R.id.dialogSearchCancel})
    @Optional
    public void cancelSearchBtn() {
        if (this.searchEditText.getText() == null || this.searchEditText.getText().toString().equalsIgnoreCase("")) {
            closeEveryThings();
        } else {
            this.searchEditText.setText("");
        }
    }

    @OnClick({R.id.dialogSearchPanel})
    @Optional
    public void closeEveryThings() {
        qk2.s(this.searchEditText);
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.g = arguments.getString("HINT");
            this.h = arguments.getString("FIRST_STRING");
            this.m = arguments.getInt("BOOK_ID");
            this.i = arguments.getString("CURRENT_FONT");
            this.k = arguments.getBoolean("IS_RTL");
            this.l = arguments.getBoolean("USE_TYPEFACE");
            this.j = EpubReaderActivity.V(arguments.getString("CURRENT_THEME"));
        }
        super.onCreate(bundle);
        this.q = new a();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        List<fr0.a> list;
        DrawableContainer.DrawableContainerState drawableContainerState;
        Drawable[] children;
        Dialog dialog = new Dialog(this.a, android.R.style.Theme.Translucent.NoTitleBar);
        dialog.getWindow().getAttributes().windowAnimations = R.style.DialogAnimationVertical;
        View viewInflate = this.a.getLayoutInflater().inflate(R.layout.epub_dialog_fragment_search_view, (ViewGroup) null);
        ButterKnife.inject(this, viewInflate);
        MyBookApplication.l(new b(dialog), getResources().getInteger(R.integer.anim_time));
        c cVar = new c(this.a, this.m, this.j, this.l ? Typeface.DEFAULT : a21.a(getActivity(), this.i), this.k, this.q, this.p);
        this.r = cVar;
        this.listView.setAdapter(cVar);
        this.listView.setOnTouchListener(new d());
        if (!ma0.m(this.h)) {
            this.searchEditText.setHint(this.g);
            this.searchEditText.setText(this.h);
            EditText editText = this.searchEditText;
            editText.setSelection(editText.length());
        }
        this.searchEditText.setOnEditorActionListener(this.y);
        this.searchEditText.addTextChangedListener(new e());
        dialog.getWindow().setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        this.searchEditText.setTextColor(this.j.n());
        this.searchEditText.setHintTextColor(this.j.b(this.a));
        this.closeButton.setColorFilter(this.j.n());
        this.searchButton.setColorFilter(this.j.n());
        StateListDrawable stateListDrawable = (StateListDrawable) ContextCompat.getDrawable(this.a, R.drawable.item_store_search);
        if (stateListDrawable != null && (drawableContainerState = (DrawableContainer.DrawableContainerState) stateListDrawable.getConstantState()) != null && (children = drawableContainerState.getChildren()) != null && children.length > 0) {
            ((GradientDrawable) children[0]).setColor(qk2.t(this.j.k(this.a)) ? qk2.w(this.j.k(this.a), 1.45f) : qk2.w(this.j.k(this.a), 0.85f));
            this.searchLayout.setBackground(stateListDrawable);
        }
        this.background.setBackgroundColor(this.j.k(this.a));
        if (this.o || ma0.m(this.h) || (list = this.n) == 0 || list.size() <= 0) {
            this.o = false;
        } else {
            c cVar2 = this.r;
            List<fr0.a> list2 = this.n;
            cVar2.c.clear();
            cVar2.c.addAll(list2);
            cVar2.notifyDataSetChanged();
            MyBookApplication.k(new f());
        }
        return dialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        h hVar;
        if (ma0.m(this.searchEditText.getText().toString()) && (hVar = this.s) != null) {
            ((EpubReaderActivity) hVar).D.t();
        }
        h hVar2 = this.s;
        if (hVar2 != null) {
            EpubReaderActivity epubReaderActivity = (EpubReaderActivity) hVar2;
            epubReaderActivity.v0.c.setValue(Boolean.FALSE);
            epubReaderActivity.H.f();
        }
        this.s = null;
        super.onDismiss(dialogInterface);
    }

    @OnClick({R.id.dialogSearchBtn})
    @Optional
    public void onSearchButtonClicked() {
    }

    @Override // defpackage.s42
    public final CharSequence v2() {
        return getString(R.string.reader_search);
    }
}

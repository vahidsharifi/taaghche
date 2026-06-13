package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import ir.mservices.mybook.R;
import ir.mservices.mybook.reader.pdf.NewPDFReaderActivity;
import ir.taaghche.features.search.databinding.DialogFragmentSearchViewBinding;
import ir.taaghche.features.search.pdf.SearchAutoComplete;
import ir.taaghche.repository.model.api.IApiRepository;
import java.util.ArrayList;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes3.dex */
public class i53 extends fd1 {
    public static final /* synthetic */ int p = 0;
    public String g;
    public String h;
    public String i;
    public boolean j;
    public d43 k;
    public c l;
    public DialogFragmentSearchViewBinding m;
    public oi3 n;
    public b o = new b();

    public class a implements TextWatcher {

        /* JADX INFO: renamed from: i53$a$a, reason: collision with other inner class name */
        public class C0139a implements Callback<be1> {
            public final /* synthetic */ CharSequence a;

            public C0139a(CharSequence charSequence) {
                this.a = charSequence;
            }

            @Override // retrofit.Callback
            public final void failure(RetrofitError retrofitError) {
                d43 d43Var = i53.this.k;
                int i = d43Var.a;
                if (i == 1 || i == 2) {
                    d43Var.c(new ArrayList(), "");
                }
            }

            @Override // retrofit.Callback
            public final void success(be1 be1Var, Response response) {
                be1 be1Var2 = be1Var;
                if (be1Var2 == null) {
                    return;
                }
                String str = be1Var2.term;
                if (str == null || str.equalsIgnoreCase(this.a.toString())) {
                    ArrayList<n43> arrayList = be1Var2.suggestions;
                    if (arrayList != null && arrayList.size() != 0) {
                        i53.this.k.c(be1Var2.suggestions, be1Var2.term);
                        return;
                    }
                    d43 d43Var = i53.this.k;
                    if (d43Var.a == 2) {
                        return;
                    }
                    d43Var.c(d43Var.h, "");
                    d43Var.a = 2;
                }
            }
        }

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (charSequence.length() < 3) {
                d43 d43Var = i53.this.k;
                d43Var.getClass();
                d43Var.c(new ArrayList(), "");
                return;
            }
            if (!wv2.m()) {
                d43 d43Var2 = i53.this.k;
                int i4 = d43Var2.a;
                if (i4 == 1 || i4 == 2) {
                    d43Var2.c(new ArrayList(), "");
                    return;
                }
                return;
            }
            d43 d43Var3 = i53.this.k;
            if (d43Var3.e.size() <= 1 && d43Var3.a != 1) {
                d43Var3.c(d43Var3.g, "");
                d43Var3.a = 1;
            }
            IApiRepository iApiRepository = i53.this.n.b;
            charSequence.toString();
            iApiRepository.b0(new C0139a(charSequence));
        }
    }

    public class b implements TextView.OnEditorActionListener {
        public b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 3) {
                return false;
            }
            i53.this.x2();
            return true;
        }
    }

    public interface c {
    }

    public final void closeEveryThings() {
        ((InputMethodManager) this.a.getSystemService("input_method")).hideSoftInputFromWindow(this.m.dialogSearchEditText.getWindowToken(), 0);
        this.m.dialogSearchBackground.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.transparent));
        getDialog().dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.g = arguments.getString("HINT");
            this.h = arguments.getString("FIRST_STRING");
            this.j = arguments.getBoolean("AUTO_COMPLETE");
            this.i = arguments.getString("ANALYTIC_NAME", getString(R.string.reader_search));
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(this.a, android.R.style.Theme.Translucent.NoTitleBar);
        dialog.getWindow().getAttributes().windowAnimations = R.style.DialogAnimationVertical;
        DialogFragmentSearchViewBinding dialogFragmentSearchViewBindingInflate = DialogFragmentSearchViewBinding.inflate(this.a.getLayoutInflater(), null, false);
        this.m = dialogFragmentSearchViewBindingInflate;
        dialogFragmentSearchViewBindingInflate.dialogSearchEditText.setDropDownWidth(-1);
        this.m.dialogSearchEditText.setDropDownHorizontalOffset(-((int) getResources().getDimension(R.dimen.action_bar_height)));
        this.m.dialogSearchEditText.setDropDownVerticalOffset(0);
        this.m.dialogSearchEditText.setOnEditorActionListener(this.o);
        DialogFragmentSearchViewBinding dialogFragmentSearchViewBinding = this.m;
        dialogFragmentSearchViewBinding.dialogSearchEditText.setBackground(dialogFragmentSearchViewBinding.dialogSearchBackground);
        this.m.dialogSearchEditText.setDialog(dialog);
        this.m.dialogSearchPanel.setOnClickListener(new uq1(this, 5));
        this.m.dialogSearchCancel.setOnClickListener(new xo(this, 7));
        this.m.dialogSearchBtn.setOnClickListener(new tq1(this, 8));
        new Handler(Looper.getMainLooper()).postDelayed(new rf(this, dialog, 2), getResources().getInteger(R.integer.anim_time));
        String str = this.g;
        if (str != null) {
            this.m.dialogSearchEditText.setHint(str);
        }
        String str2 = this.h;
        if (str2 != null) {
            this.m.dialogSearchEditText.setText(str2);
            SearchAutoComplete searchAutoComplete = this.m.dialogSearchEditText;
            searchAutoComplete.setSelection(searchAutoComplete.length());
        }
        if (this.j) {
            d43 d43Var = new d43(getActivity(), this);
            this.k = d43Var;
            this.m.dialogSearchEditText.setAdapter(d43Var);
            this.m.dialogSearchEditText.addTextChangedListener(new a());
        }
        dialog.getWindow().setContentView(this.m.getRoot(), new ViewGroup.LayoutParams(-1, -1));
        return dialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        c cVar = this.l;
        if (cVar != null) {
            ((NewPDFReaderActivity) cVar).r.c.setValue(Boolean.FALSE);
        }
        this.l = null;
        super.onDismiss(dialogInterface);
    }

    @Override // defpackage.s42
    public final CharSequence v2() {
        return this.i;
    }

    public final void x2() {
        if (this.m.dialogSearchEditText.getText() == null || this.m.dialogSearchEditText.getText().toString().equalsIgnoreCase("")) {
            return;
        }
        if (this.m.dialogSearchEditText.getText().length() < 4) {
            Toast.makeText(getContext(), getString(R.string.search_too_short), 0).show();
            return;
        }
        if (this.m.dialogSearchEditText.getText().length() > 40) {
            Toast.makeText(getContext(), getString(R.string.search_too_long), 0).show();
            return;
        }
        closeEveryThings();
        c cVar = this.l;
        if (cVar != null) {
            NewPDFReaderActivity newPDFReaderActivity = (NewPDFReaderActivity) cVar;
            newPDFReaderActivity.p.a(this.m.dialogSearchEditText.getText().toString().trim(), 1);
            newPDFReaderActivity.searchPanel.p();
        }
    }
}

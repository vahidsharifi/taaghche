package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.Toast;
import carbon.widget.RelativeLayout;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.viewholder.CommentViewHolder;
import ir.mservices.presentation.views.EditText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes2.dex */
public class uv2 extends cd1<b60> {
    public static final /* synthetic */ int U = 0;
    public LayoutInflater O;
    public b60 P;
    public boolean Q = true;
    public boolean R = false;
    public boolean S = false;
    public EditText T;

    public class a implements Runnable {
        public final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, (int) uv2.this.getResources().getDimension(R.dimen.action_bar_height), 0.0f);
            translateAnimation.setDuration(200L);
            this.a.setVisibility(0);
            this.a.startAnimation(translateAnimation);
        }
    }

    public class b implements TextWatcher {
        public final /* synthetic */ Button a;

        public b(Button button) {
            this.a = button;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.a.setEnabled(!ma0.m(uv2.this.T.getText().toString()));
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ Button a;
        public final /* synthetic */ View b;

        public class a implements vv1 {
            public a() {
            }

            @Override // defpackage.vv1
            public final void m() {
                c.this.a.callOnClick();
            }

            @Override // defpackage.vv1
            public final void o() {
            }
        }

        public class b extends b72<ly2> {
            public b() {
            }

            @Override // defpackage.b72
            public final void a(String str) {
                uv2 uv2Var = uv2.this;
                uv2Var.R = false;
                if (uv2Var.isVisible()) {
                    c cVar = c.this;
                    if (!uv2.this.Q) {
                        cVar.a.setEnabled(true);
                        c.this.a.setVisibility(0);
                        uv2.this.T.setEnabled(true);
                        c.this.b.setVisibility(8);
                    }
                }
                if (ma0.m(str)) {
                    return;
                }
                Toast.makeText(uv2.this.h, str, 0).show();
            }

            @Override // defpackage.b72
            public final void b(ly2 ly2Var) {
                b60 b60Var;
                ly2 ly2Var2 = ly2Var;
                uv2 uv2Var = uv2.this;
                uv2Var.R = false;
                if (uv2Var.isVisible()) {
                    c cVar = c.this;
                    if (!uv2.this.Q) {
                        cVar.a.setVisibility(0);
                        c.this.a.setEnabled(true);
                        uv2.this.T.setEnabled(true);
                        c.this.b.setVisibility(8);
                        uv2.this.T.setText("");
                    }
                }
                if (!uv2.this.S || !wv2.l() || ly2Var2 == null || (b60Var = ly2Var2.comment) == null) {
                    return;
                }
                uv2 uv2Var2 = uv2.this;
                b60Var.parentId = uv2Var2.P.id;
                ((es) uv2Var2.o.h).d(b60Var);
                uv2 uv2Var3 = uv2.this;
                uv2Var3.k.post(new e70(uv2Var3, 5));
            }
        }

        public c(Button button, View view) {
            this.a = button;
            this.b = view;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a aVar = new a();
            if (!wv2.l()) {
                uv2 uv2Var = uv2.this;
                int i = uv2.U;
                ((MainActivity) uv2Var.h).w(aVar);
            } else {
                if (ma0.m(uv2.this.T.getText().toString())) {
                    return;
                }
                uv2.this.R = true;
                this.a.setEnabled(true);
                this.a.setVisibility(4);
                this.b.setVisibility(0);
                uv2.this.T.setEnabled(false);
                uv2 uv2Var2 = uv2.this;
                uv2Var2.a.b.d0(new h73("", uv2Var2.T.getText().toString(), uv2.this.P.id), new b());
            }
        }
    }

    public class d implements uq0<b60> {
        public int a = 0;
        public int b = 0;
        public boolean c = true;

        public class a implements Callback<e60> {
            public a() {
            }

            @Override // retrofit.Callback
            public final void failure(RetrofitError retrofitError) {
                if (uv2.this.isAdded()) {
                    d dVar = d.this;
                    if (dVar.c) {
                        dVar.c = false;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(uv2.this.P);
                        uv2.this.Q2(arrayList);
                    }
                    uv2 uv2Var = uv2.this;
                    int i = uv2.U;
                    uv2Var.p3();
                }
            }

            @Override // retrofit.Callback
            public final void success(e60 e60Var, Response response) {
                List<b60> list;
                e60 e60Var2 = e60Var;
                if (!uv2.this.isAdded()) {
                    uv2 uv2Var = uv2.this;
                    uv2Var.S = true;
                    uv2Var.p3();
                    return;
                }
                if (e60Var2 == null || (list = e60Var2.commentsList) == null || list.size() == 0) {
                    d dVar = d.this;
                    if (dVar.c) {
                        dVar.c = false;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(uv2.this.P);
                        uv2.this.Q2(arrayList);
                    }
                    uv2 uv2Var2 = uv2.this;
                    uv2Var2.S = true;
                    uv2Var2.p3();
                    return;
                }
                Iterator<b60> it = e60Var2.commentsList.iterator();
                while (it.hasNext()) {
                    it.next().parentId = uv2.this.P.id;
                }
                d dVar2 = d.this;
                if (dVar2.c) {
                    dVar2.c = false;
                    dVar2.b = 1;
                    e60Var2.commentsList.add(0, uv2.this.P);
                } else {
                    dVar2.b = 0;
                }
                uv2 uv2Var3 = uv2.this;
                List<b60> list2 = e60Var2.commentsList;
                int i = uv2.U;
                uv2Var3.Q2(list2);
                d.this.getClass();
                if (d.this.b + 18 != e60Var2.commentsList.size()) {
                    uv2 uv2Var4 = uv2.this;
                    uv2Var4.S = true;
                    uv2Var4.p3();
                }
                d dVar3 = d.this;
                dVar3.getClass();
                dVar3.a += 18;
            }
        }

        public d() {
        }

        @Override // defpackage.uq0
        public final void a() {
            uv2 uv2Var = uv2.this;
            uv2Var.a.b.V(uv2Var.P.id, this.a, new a());
        }

        @Override // defpackage.uq0
        public final List<b60> b() {
            return null;
        }

        @Override // defpackage.uq0
        public final void reset() {
            this.a = 0;
            this.c = true;
        }
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        if (mcVar.id() == 2) {
            this.T.setTextColor(mcVar.Q1(this.h));
            this.T.setBackgroundColor(mcVar.O0(this.h));
        }
    }

    @Override // defpackage.xq0
    public final int S2() {
        return -1;
    }

    @Override // defpackage.xq0
    public final View V2(Object obj, View view, int i, int i2, ViewGroup viewGroup) {
        CommentViewHolder commentViewHolder;
        b60 b60Var = (b60) obj;
        int i3 = 1;
        if (view != null) {
            commentViewHolder = (CommentViewHolder) view.getTag();
        } else {
            view = this.O.inflate(R.layout.item_comment, (ViewGroup) null, false);
            CommentViewHolder commentViewHolder2 = new CommentViewHolder(this.a, (RelativeLayout) view, b60Var.getCommentType() == 0 ? 1 : 2);
            view.setTag(commentViewHolder2);
            view.setClickable(true);
            commentViewHolder = commentViewHolder2;
        }
        commentViewHolder.g(b60Var, new ty1(this, b60Var, i3));
        return view;
    }

    @Override // defpackage.xq0
    public final int W2(Object obj) {
        return ((b60) obj).getCommentType();
    }

    @Override // defpackage.xq0
    public final uq0<b60> Z2() {
        return new d();
    }

    @Override // defpackage.xq0
    public final View b3(ViewGroup viewGroup) {
        View viewInflate = this.O.inflate(R.layout.view_reply_comment, viewGroup, false);
        this.T = (EditText) viewInflate.findViewById(R.id.txtCommentReply);
        Button button = (Button) viewInflate.findViewById(R.id.btnReplyComment);
        View viewFindViewById = viewInflate.findViewById(R.id.btnReplyProgress);
        if (this.R) {
            button.setEnabled(false);
            this.T.setEnabled(false);
        } else {
            viewInflate.setVisibility(4);
            new Handler().post(new a(viewInflate));
        }
        this.T.addTextChangedListener(new b(button));
        button.setOnClickListener(new c(button, viewFindViewById));
        return viewInflate;
    }

    @Override // defpackage.xq0
    public final boolean e3() {
        return false;
    }

    @Override // defpackage.xq0
    public final boolean f3() {
        return true;
    }

    @Override // defpackage.xq0
    public final List<gv3> h3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gv3(this.h, 0, 1, 0));
        return arrayList;
    }

    @Override // defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.P = b60.deserialize(getArguments());
        this.O = LayoutInflater.from(this.h);
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onPause() {
        this.Q = true;
        super.onPause();
    }

    @Override // defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public final void onResume() {
        this.Q = false;
        super.onResume();
    }

    @Override // defpackage.t42
    public final CharSequence y2() {
        return getResources().getString(R.string.comment_replies);
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return "";
    }
}

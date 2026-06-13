package ir.mservices.mybook.fragments.bookDetails.viewHolders;

import android.os.Bundle;
import android.view.View;
import android.widget.RatingBar;
import android.widget.Toast;
import androidx.core.graphics.drawable.DrawableCompat;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.OnClick;
import butterknife.Optional;
import defpackage.b60;
import defpackage.da;
import defpackage.dk2;
import defpackage.f8;
import defpackage.g60;
import defpackage.hn;
import defpackage.in;
import defpackage.jp;
import defpackage.k73;
import defpackage.ma0;
import defpackage.mc;
import defpackage.oi3;
import defpackage.qk2;
import defpackage.qk3;
import defpackage.t81;
import defpackage.tn;
import defpackage.vv1;
import defpackage.wv2;
import defpackage.xm;
import defpackage.ze;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.MyEllipsizeTextView;
import ir.mservices.presentation.views.ProfileImageView;

/* JADX INFO: loaded from: classes2.dex */
public class BookDetailsInsertCommentViewHolder extends tn implements f8 {
    public static final /* synthetic */ int h = 0;
    public MainActivity b;
    public View c;
    public jp d;

    @Optional
    @InjectView(R.id.divider_under_insert_comment)
    public View divider;
    public b60 e;
    public oi3 f;
    public g60 g;

    @Optional
    @InjectView(R.id.linearLayout)
    public View insertCommentCart;

    @Optional
    @InjectView(R.id.insertCommentLoading)
    public View insertCommentLoading;

    @InjectView(R.id.insertCommentRatingBar)
    public RatingBar insertCommentRatingBar;

    @Optional
    @InjectView(R.id.sendCommentLayout)
    public View sendCommentLayout;

    @Optional
    @InjectView(R.id.sendCommentTextView)
    public TextView sendCommentTextView;

    @Optional
    @InjectView(R.id.sendReport)
    public carbon.widget.TextView sendReport;

    @Optional
    @InjectView(R.id.user_image)
    public ProfileImageView userImage;

    @Optional
    @InjectView(R.id.insertCommentUserLastComment)
    public MyEllipsizeTextView userLastComment;

    @Optional
    @InjectView(R.id.username)
    public TextView username;

    public class a implements vv1 {
        public a() {
        }

        @Override // defpackage.vv1
        public final void m() {
            BookDetailsInsertCommentViewHolder.this.sendReviewBtnClick();
        }

        @Override // defpackage.vv1
        public final void o() {
        }
    }

    public class b implements vv1 {
        public b() {
        }

        @Override // defpackage.vv1
        public final void m() {
            BookDetailsInsertCommentViewHolder.this.sendReport();
        }

        @Override // defpackage.vv1
        public final void o() {
        }
    }

    public class c implements dk2 {
        public c() {
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            BookDetailsInsertCommentViewHolder bookDetailsInsertCommentViewHolder = BookDetailsInsertCommentViewHolder.this;
            int i = BookDetailsInsertCommentViewHolder.h;
            bookDetailsInsertCommentViewHolder.getClass();
            if (ma0.m(str)) {
                return;
            }
            Toast.makeText(bookDetailsInsertCommentViewHolder.b, str, 0).show();
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            BookDetailsInsertCommentViewHolder bookDetailsInsertCommentViewHolder = BookDetailsInsertCommentViewHolder.this;
            int i = BookDetailsInsertCommentViewHolder.h;
            bookDetailsInsertCommentViewHolder.getClass();
            if (ma0.m(str)) {
                return;
            }
            Toast.makeText(bookDetailsInsertCommentViewHolder.b, str, 0).show();
        }
    }

    public BookDetailsInsertCommentViewHolder(MainActivity mainActivity, View view) {
        super(view);
        this.c = view;
        this.b = mainActivity;
        this.f = mainActivity.a;
        this.g = mainActivity.e;
        ButterKnife.inject(this, view);
        mc mcVarB = qk3.b();
        this.insertCommentCart.setBackgroundColor(mcVarB.O0(this.b));
        this.username.setTextColor(mcVarB.A(this.b));
        DrawableCompat.setTint(DrawableCompat.wrap(this.insertCommentRatingBar.getProgressDrawable()), mcVarB.s0(this.b));
        this.sendReport.setTextColor(mcVarB.S(this.b));
        this.divider.setBackgroundColor(mcVarB.u0(this.b));
        this.sendReport.setText(qk2.k(mainActivity, mainActivity.getResources().getString(R.string.send_book_report)));
    }

    public static void a(BookDetailsInsertCommentViewHolder bookDetailsInsertCommentViewHolder) {
        bookDetailsInsertCommentViewHolder.insertCommentLoading.setVisibility(8);
        bookDetailsInsertCommentViewHolder.insertCommentRatingBar.setVisibility(0);
        bookDetailsInsertCommentViewHolder.sendReport.setVisibility(0);
        bookDetailsInsertCommentViewHolder.sendCommentLayout.setVisibility(0);
        b60 b60Var = bookDetailsInsertCommentViewHolder.e;
        if (b60Var != null) {
            bookDetailsInsertCommentViewHolder.insertCommentRatingBar.setRating(b60Var.rate);
        }
        b60 b60Var2 = bookDetailsInsertCommentViewHolder.e;
        if (b60Var2 == null || ma0.m(b60Var2.comment)) {
            bookDetailsInsertCommentViewHolder.userLastComment.setVisibility(8);
            bookDetailsInsertCommentViewHolder.userLastComment.setOnClickListener(new in());
        } else {
            bookDetailsInsertCommentViewHolder.userLastComment.setText(bookDetailsInsertCommentViewHolder.e.comment);
            bookDetailsInsertCommentViewHolder.userLastComment.setVisibility(0);
            bookDetailsInsertCommentViewHolder.userLastComment.setOnClickListener(new hn(bookDetailsInsertCommentViewHolder));
        }
        b60 b60Var3 = bookDetailsInsertCommentViewHolder.e;
        bookDetailsInsertCommentViewHolder.sendCommentTextView.setText(bookDetailsInsertCommentViewHolder.b.getResources().getString(b60Var3 != null ? b60Var3.isInEditMode(false) : false ? R.string.edit_review : R.string.write_review));
    }

    @Override // defpackage.f8
    public final void J0() {
        this.userImage.setVisibility(0);
    }

    @Override // defpackage.f8
    public final void a0() {
        this.userImage.setVisibility(4);
    }

    public final void b(float f) {
        b60 b60Var = this.e;
        this.f.b.r0(this.d.getId(), (b60Var == null || ma0.m(b60Var.comment)) ? "" : this.e.comment, f, new c());
    }

    @OnClick({R.id.sendReport})
    @Optional
    public void sendReport() {
        b bVar = new b();
        if (!wv2.l()) {
            this.b.w(bVar);
            return;
        }
        MainActivity mainActivity = this.b;
        int id = this.d.getId();
        String title = this.d.getTitle();
        mainActivity.getClass();
        k73 k73Var = new k73();
        Bundle bundleC = ze.c("BOOK_ID_KEY", id, "BOOK_NAME_KEY", title);
        bundleC.putBoolean("IS_BOOK_REPORT_KEY", true);
        k73Var.setArguments(bundleC);
        mainActivity.V(k73Var);
    }

    @OnClick({R.id.sendCommentLayout})
    @Optional
    public void sendReviewBtnClick() {
        a aVar = new a();
        if (!wv2.l()) {
            this.b.w(aVar);
            return;
        }
        if (this.e == null) {
            this.e = new b60();
        }
        this.e.bookId = this.d.getId();
        this.e.bookType = this.d.getType();
        this.e.bookCoverUri = this.d.getCoverUri();
        this.e.rate = this.insertCommentRatingBar.getRating();
        String str = this.d.isAudioBook() ? "Audio" : "Text";
        int id = this.d.getId();
        int i = this.g.d().id;
        boolean zN = t81.n(this.d, wv2.l(), this.b.g.e());
        xm xmVar = da.e;
        if (xmVar != null) {
            Bundle bundleD = xmVar.d(id, i, str);
            bundleD.putBoolean("is_user_owned", zN);
            xmVar.c("bd_click_writereview", bundleD);
        }
        this.b.Y0(this.e);
    }
}

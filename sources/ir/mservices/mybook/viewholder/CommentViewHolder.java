package ir.mservices.mybook.viewholder;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import carbon.widget.RelativeLayout;
import defpackage.a60;
import defpackage.ap;
import defpackage.b60;
import defpackage.cp;
import defpackage.da;
import defpackage.dk2;
import defpackage.eu3;
import defpackage.f8;
import defpackage.h93;
import defpackage.hl;
import defpackage.ma0;
import defpackage.mc;
import defpackage.mz2;
import defpackage.oi3;
import defpackage.qk2;
import defpackage.qk3;
import defpackage.tf3;
import defpackage.u50;
import defpackage.uv2;
import defpackage.v50;
import defpackage.w50;
import defpackage.wv2;
import defpackage.x50;
import defpackage.xm;
import defpackage.y50;
import defpackage.z50;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.fragments.ProfilePagerFragment;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.views.MyEllipsizeTextView;
import ir.mservices.presentation.views.OverlayCircleView;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes2.dex */
public class CommentViewHolder extends eu3 implements f8 {
    public int b;
    public Context c;

    @Optional
    @InjectView(R.id.itemCommentContent)
    public MyEllipsizeTextView content;

    @Optional
    @InjectView(R.id.commentBookCover)
    public BookCoverImageView cover;
    public b60 d;

    @Optional
    @InjectView(R.id.itemCommentDate)
    public TextView date;

    @Optional
    @InjectView(R.id.imgDeleteComment)
    public ImageView deleteComment;

    @Optional
    @InjectView(R.id.imgDeleteCommentInReply)
    public ImageView deleteCommentInReply;

    @Optional
    @InjectView(R.id.commentDivider)
    public View divider;
    public Runnable e;

    @Optional
    @InjectView(R.id.imgEditComment)
    public ImageView editComment;
    public RelativeLayout f;
    public oi3 g;

    @Optional
    @InjectView(R.id.imgReplycomment)
    public ImageView imgReplyComment;

    @Optional
    @InjectView(R.id.imgVerifiedUser)
    public View imgVerifiedUser;

    @Optional
    @InjectView(R.id.itemCommentNickname)
    public TextView nickname;

    @Optional
    @InjectView(R.id.imgCommentProfile)
    public OverlayCircleView profileImage;

    @Optional
    @InjectView(R.id.itemCommentRatingBar)
    public RatingBar ratingBar;

    @Optional
    @InjectView(R.id.itemCommentRecommendedImage)
    public ImageView recommendationImage;

    @Optional
    @InjectView(R.id.itemCommentRecommendedPanel)
    public View recommendationLayout;

    @Optional
    @InjectView(R.id.itemCommentRecommendedText)
    public ir.mservices.presentation.TextView recommendationText;

    @Optional
    @InjectView(R.id.commentReplyCount)
    public TextView replyCount;

    @Optional
    @InjectView(R.id.commentReplyPanel)
    public View replyPanel;

    @Optional
    @InjectView(R.id.reportComment)
    public View reportComment;

    @Optional
    @InjectView(R.id.gradientRoot)
    public View root;

    @Optional
    @InjectView(R.id.txtUnuseful)
    public TextView txtUnuseful;

    @Optional
    @InjectView(R.id.txtUseful)
    public TextView txtUseful;

    @Optional
    @InjectView(R.id.linearCommentOption)
    public View viewCommentOption;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CommentViewHolder.e(CommentViewHolder.this);
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ b60 a;

        public class a implements dk2 {
            public a() {
            }

            @Override // defpackage.dk2
            public final void b(String str) {
                ((MservicesActivity) CommentViewHolder.this.c).Y();
                if (ma0.m(str)) {
                    return;
                }
                Toast.makeText(CommentViewHolder.this.c, str, 0).show();
            }

            @Override // defpackage.dk2
            public final void c(String str) {
                ((MservicesActivity) CommentViewHolder.this.c).Y();
                if (ma0.m(str)) {
                    return;
                }
                Toast.makeText(CommentViewHolder.this.c, str, 0).show();
            }
        }

        public b(b60 b60Var) {
            this.a = b60Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ((MservicesActivity) CommentViewHolder.this.c).W();
            CommentViewHolder.this.g.b.n(this.a.id, new a());
        }
    }

    public class c implements dk2 {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ boolean b;

        public c(boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            if (this.a) {
                b60 b60Var = CommentViewHolder.this.d;
                b60Var.isLiked = true;
                b60Var.likeCount++;
            }
            if (this.b) {
                b60 b60Var2 = CommentViewHolder.this.d;
                b60Var2.isDisliked = true;
                b60Var2.dislikeCount++;
            }
            CommentViewHolder.this.h();
            if (ma0.m(str)) {
                return;
            }
            Toast.makeText(CommentViewHolder.this.c, str, 0).show();
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            CommentViewHolder.this.d.isLocked = false;
            if (ma0.m(str)) {
                return;
            }
            Toast.makeText(CommentViewHolder.this.c, str, 0).show();
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CommentViewHolder.b(CommentViewHolder.this);
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CommentViewHolder.c(CommentViewHolder.this);
        }
    }

    public class f implements View.OnClickListener {
        public final /* synthetic */ b60 a;

        public f(b60 b60Var) {
            this.a = b60Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CommentViewHolder commentViewHolder = CommentViewHolder.this;
            if (commentViewHolder.b != 4) {
                commentViewHolder.content.setMaxLines(100);
                this.a.setExpanded();
                return;
            }
            String str = this.a.isAudioBookComment() ? "Audio" : "Text";
            int i = this.a.bookId;
            int i2 = CommentViewHolder.this.g.g.d().id;
            xm xmVar = da.e;
            if (xmVar != null) {
                xmVar.c("bd_click_review", xmVar.d(i, i2, str));
            }
            CommentViewHolder.this.replyPanel.callOnClick();
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ b60 a;

        public g(b60 b60Var) {
            this.a = b60Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            CommentViewHolder.this.ratingBar.setRating(this.a.rate);
        }
    }

    public class h implements View.OnClickListener {
        public final /* synthetic */ b60 a;

        public h(b60 b60Var) {
            this.a = b60Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            uv2 uv2Var = new uv2();
            uv2Var.setArguments(this.a.serialize(new Bundle()));
            ((MainActivity) CommentViewHolder.this.c).V(uv2Var);
        }
    }

    public class i implements View.OnClickListener {
        public final /* synthetic */ b60 a;

        public i(b60 b60Var) {
            this.a = b60Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CommentViewHolder commentViewHolder = CommentViewHolder.this;
            ((MainActivity) commentViewHolder.c).J0(this.a.bookId, commentViewHolder.cover, 0);
        }
    }

    public class j implements View.OnClickListener {
        public final /* synthetic */ b60 a;

        public j(b60 b60Var) {
            this.a = b60Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CommentViewHolder commentViewHolder = CommentViewHolder.this;
            if (commentViewHolder.b == 4) {
                da.c(commentViewHolder.g.g.d().id);
            }
            b60 b60Var = this.a;
            int i = b60Var.accountId;
            if (i == -1) {
                return;
            }
            ((MainActivity) CommentViewHolder.this.c).b1(ProfilePagerFragment.C, i, b60Var.profileImageUri, b60Var.nickname, b60Var.verifiedAccount);
        }
    }

    public class k implements View.OnLongClickListener {
        public final /* synthetic */ b60 a;

        public k(b60 b60Var) {
            this.a = b60Var;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            hl hlVar = new hl();
            CommentViewHolder commentViewHolder = CommentViewHolder.this;
            hlVar.y = commentViewHolder;
            hlVar.y2(ap.k(this.a.profileImageUri), ma0.d(this.a.profileImageUri), qk2.p(commentViewHolder.profileImage), true);
            hlVar.show(((MainActivity) CommentViewHolder.this.c).getSupportFragmentManager(), CommentViewHolder.this.f.getResources().getString(R.string.profile));
            return false;
        }
    }

    public class l implements View.OnClickListener {
        public l() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CommentViewHolder.d(CommentViewHolder.this);
        }
    }

    public CommentViewHolder(oi3 oi3Var, RelativeLayout relativeLayout, int i2) {
        super(relativeLayout.getContext());
        this.g = oi3Var;
        this.c = relativeLayout.getContext();
        this.f = relativeLayout;
        this.b = i2;
        ButterKnife.inject(this, relativeLayout);
        mc mcVarB = qk3.b();
        this.content.setTextColor(mcVarB.Q1(this.c));
        this.date.setTextColor(mcVarB.S(this.c));
        DrawableCompat.setTint(DrawableCompat.wrap(this.ratingBar.getProgressDrawable()), mcVarB.A(this.c));
        this.editComment.setColorFilter(mcVarB.Q1(this.c));
        this.deleteComment.setColorFilter(mcVarB.Q1(this.c));
        this.deleteCommentInReply.setColorFilter(mcVarB.Q1(this.c));
        this.nickname.setTextColor(mcVarB.Q1(this.c));
        this.editComment.setColorFilter(mcVarB.Q1(this.c));
        this.imgReplyComment.setColorFilter(mcVarB.Q1(this.c));
        this.replyCount.setTextColor(mcVarB.I1(this.c));
        this.root.setBackground(mcVarB.k0(this.c));
        this.divider.setBackgroundColor(mcVarB.u0(this.c));
        int i3 = this.b;
        if (i3 == 2 || i3 == 3) {
            this.f.setBackgroundColor(qk3.b().S1(this.c));
        } else if (i3 == 4) {
            this.content.setTextColor(qk3.b().S(this.c));
            this.f.setBackgroundColor(qk3.b().O0(this.c));
        }
        if (i2 == 5) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.profileImage.getLayoutParams();
            layoutParams.width = 0;
            layoutParams.setMargins(0, layoutParams.topMargin, layoutParams.rightMargin, layoutParams.bottomMargin);
            return;
        }
        if (i2 == 0) {
            this.cover.setVisibility(8);
            return;
        }
        if (i2 == 1) {
            this.cover.setVisibility(8);
            this.replyPanel.setVisibility(8);
            return;
        }
        if (i2 == 2 || i2 == 3) {
            this.deleteComment.setVisibility(8);
            this.deleteCommentInReply.setVisibility(0);
            this.deleteComment = this.deleteCommentInReply;
            this.cover.setVisibility(8);
            ViewGroup.LayoutParams layoutParams2 = this.profileImage.getLayoutParams();
            double d2 = this.profileImage.getLayoutParams().width;
            Double.isNaN(d2);
            Double.isNaN(d2);
            layoutParams2.width = (int) (d2 / 1.5d);
            this.profileImage.getLayoutParams().height = this.profileImage.getLayoutParams().width;
            this.profileImage.setCornerRadius(r11.getLayoutParams().width / 2);
            this.txtUseful.setVisibility(8);
            this.txtUnuseful.setVisibility(8);
            this.replyPanel.setVisibility(8);
            this.ratingBar.setVisibility(8);
            this.viewCommentOption.getLayoutParams().height = relativeLayout.getResources().getDimensionPixelSize(R.dimen.new_large_padding) + this.viewCommentOption.getLayoutParams().height;
            this.viewCommentOption.setPadding(0, 0, 0, relativeLayout.getResources().getDimensionPixelSize(R.dimen.new_large_padding));
            this.divider.setVisibility(0);
            relativeLayout.setPadding(relativeLayout.getResources().getDimensionPixelSize(R.dimen.new_large_padding), relativeLayout.getResources().getDimensionPixelSize(R.dimen.new_large_padding), relativeLayout.getResources().getDimensionPixelSize(R.dimen.new_large_padding), 0);
            return;
        }
        if (i2 == 4) {
            this.replyPanel.setVisibility(8);
            this.cover.setVisibility(8);
            this.profileImage.setElevation(0.0f);
            this.content.setMaxLines(3);
            this.content.setTextSize(0, relativeLayout.getResources().getDimensionPixelSize(R.dimen.text_size_small));
            this.content.setPadding(0, relativeLayout.getResources().getDimensionPixelSize(R.dimen.new_small_padding), 0, relativeLayout.getResources().getDimensionPixelSize(R.dimen.new_small_padding));
            ((RelativeLayout.LayoutParams) ((RelativeLayout.b) this.content.getLayoutParams())).height = qk2.c(80.0f, relativeLayout.getContext());
            RecyclerView.LayoutParams layoutParams3 = (RecyclerView.LayoutParams) relativeLayout.getLayoutParams();
            Context context = relativeLayout.getContext();
            cp cpVar = ap.g;
            ((ViewGroup.MarginLayoutParams) layoutParams3).width = cpVar != null ? cpVar.h(true, context) : 0;
            if (ap.q()) {
                ((ViewGroup.MarginLayoutParams) layoutParams3).height = qk2.c(225.0f, relativeLayout.getContext());
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams3).height = qk2.c(205.0f, relativeLayout.getContext());
            }
            layoutParams3.setMargins(relativeLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.new_small_padding), relativeLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.new_half_large_padding), relativeLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.new_small_padding), relativeLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.new_large_padding));
            relativeLayout.setPadding(relativeLayout.getResources().getDimensionPixelSize(R.dimen.new_medium_padding), relativeLayout.getResources().getDimensionPixelSize(R.dimen.new_medium_padding), relativeLayout.getResources().getDimensionPixelSize(R.dimen.new_medium_padding), relativeLayout.getResources().getDimensionPixelSize(R.dimen.new_medium_padding));
            h93 shapeModel = relativeLayout.getShapeModel();
            shapeModel.a = new mz2(qk2.c(30.0f, relativeLayout.getContext()));
            shapeModel.c = new mz2(qk2.c(30.0f, relativeLayout.getContext()));
            relativeLayout.setShapeModel(shapeModel);
            relativeLayout.setElevation(qk2.c(4.0f, relativeLayout.getContext()));
        }
    }

    public static void b(CommentViewHolder commentViewHolder) {
        if (commentViewHolder.d.isLocked) {
            return;
        }
        if (!wv2.m()) {
            Context context = commentViewHolder.c;
            Toast.makeText(context, context.getResources().getString(R.string.network_error), 0).show();
        }
        x50 x50Var = new x50(commentViewHolder);
        if (!wv2.l()) {
            ((MainActivity) commentViewHolder.c).w(x50Var);
            return;
        }
        b60 b60Var = commentViewHolder.d;
        if (b60Var.isLiked) {
            commentViewHolder.f();
            return;
        }
        boolean z = b60Var.isDisliked;
        b60Var.isLocked = true;
        b60Var.isLiked = true;
        b60Var.likeCount++;
        if (z) {
            b60Var.isDisliked = false;
            b60Var.dislikeCount--;
        }
        commentViewHolder.h();
        commentViewHolder.g.b.C(commentViewHolder.d.id, new y50(commentViewHolder, z));
    }

    public static void c(CommentViewHolder commentViewHolder) {
        if (commentViewHolder.d.isLocked) {
            return;
        }
        if (!wv2.m()) {
            Context context = commentViewHolder.c;
            Toast.makeText(context, context.getResources().getString(R.string.network_error), 0).show();
        }
        z50 z50Var = new z50(commentViewHolder);
        if (!wv2.l()) {
            ((MainActivity) commentViewHolder.c).w(z50Var);
            return;
        }
        b60 b60Var = commentViewHolder.d;
        if (b60Var.isDisliked) {
            commentViewHolder.f();
            return;
        }
        boolean z = b60Var.isLiked;
        b60Var.isLocked = true;
        b60Var.isDisliked = true;
        b60Var.dislikeCount++;
        if (z) {
            b60Var.isLiked = false;
            b60Var.likeCount--;
        }
        commentViewHolder.h();
        commentViewHolder.g.b.s(commentViewHolder.d.id, new a60(commentViewHolder, z));
    }

    public static void d(CommentViewHolder commentViewHolder) {
        commentViewHolder.getClass();
        if (!wv2.m()) {
            Context context = commentViewHolder.c;
            Toast.makeText(context, context.getResources().getString(R.string.network_error), 0).show();
        }
        u50 u50Var = new u50(commentViewHolder);
        if (!wv2.l()) {
            ((MainActivity) commentViewHolder.c).w(u50Var);
            return;
        }
        MainActivity mainActivity = (MainActivity) commentViewHolder.c;
        b60 b60Var = commentViewHolder.d;
        mainActivity.X0(b60Var.bookId, b60Var.bookCoverUri, b60Var.bookType);
    }

    public static void e(CommentViewHolder commentViewHolder) {
        commentViewHolder.getClass();
        if (!wv2.m()) {
            Context context = commentViewHolder.c;
            Toast.makeText(context, context.getResources().getString(R.string.network_error), 0).show();
        }
        v50 v50Var = new v50(commentViewHolder);
        if (!wv2.l()) {
            ((MainActivity) commentViewHolder.c).w(v50Var);
        } else {
            Context context2 = commentViewHolder.c;
            ((MainActivity) context2).Q(context2.getResources().getString(R.string.remove_comment), commentViewHolder.c.getResources().getString(R.string.remove), commentViewHolder.c.getResources().getString(R.string.cancel), new w50(commentViewHolder));
        }
    }

    @Override // defpackage.f8
    public final void J0() {
        this.profileImage.setVisibility(0);
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.f;
    }

    @Override // defpackage.f8
    public final void a0() {
        this.profileImage.setVisibility(4);
    }

    public final void f() {
        b60 b60Var = this.d;
        if (b60Var.isLocked) {
            return;
        }
        b60Var.isLocked = true;
        boolean z = b60Var.isLiked;
        boolean z2 = b60Var.isDisliked;
        if (z) {
            b60Var.isLiked = false;
            b60Var.likeCount--;
        }
        if (z2) {
            b60Var.isDisliked = false;
            b60Var.dislikeCount--;
        }
        h();
        this.g.b.y(this.d.id, new c(z, z2));
    }

    public final void g(b60 b60Var, Runnable runnable) {
        int i2;
        if (b60Var == null) {
            return;
        }
        this.d = b60Var;
        this.e = runnable;
        h();
        this.txtUseful.setOnClickListener(new d());
        this.txtUnuseful.setOnClickListener(new e());
        this.content.setText(b60Var.comment);
        this.content.setContentDescription(b60Var.comment);
        if (this.b != 4) {
            if (b60Var.isExpanded()) {
                this.content.setMaxLines(100);
            } else {
                this.content.setMaxLines(15);
            }
        }
        this.content.setOnClickListener(new f(b60Var));
        if (b60Var.verifiedAccount) {
            this.nickname.setTextColor(ContextCompat.getColor(this.c, R.color.green));
            this.imgVerifiedUser.setVisibility(0);
        } else {
            this.nickname.setTextColor(qk3.b().A(this.c));
            this.imgVerifiedUser.setVisibility(8);
        }
        if (this.b == 5) {
            String str = b60Var.bookName;
            if (str != null) {
                this.nickname.setText(str);
                this.nickname.setVisibility(0);
            } else {
                this.nickname.setVisibility(8);
            }
        } else {
            String str2 = b60Var.nickname;
            if (str2 != null) {
                this.nickname.setText(str2);
                this.nickname.setVisibility(0);
            } else {
                this.nickname.setVisibility(8);
            }
        }
        this.date.setText(tf3.b(b60Var.creationDate));
        new Handler().post(new g(b60Var));
        if (b60Var.repliesCount != 0) {
            this.replyCount.setText(tf3.b(b60Var.repliesCount + ""));
        } else {
            this.replyCount.setText("");
        }
        this.replyPanel.setOnClickListener(new h(b60Var));
        if (this.b == 5) {
            this.cover.setAudioBookCover(b60Var.isAudioBookComment());
            if (b60Var.isAudioBookComment()) {
                this.cover.getLayoutParams().width = qk2.c(71.04f, this.c);
            } else {
                this.cover.getLayoutParams().width = qk2.c(48.0f, this.c);
            }
            this.cover.z(ap.l(b60Var.isAudioBookComment(), b60Var.bookCoverUri), true);
            this.cover.setOnClickListener(new i(b60Var));
        } else {
            this.profileImage.getCurrentImage().b(ap.k(b60Var.profileImageUri), "", b60Var.accountId, b60Var.nickname, false, false, false, null);
            this.profileImage.setOnClickListener(new j(b60Var));
            this.profileImage.setOnLongClickListener(new k(b60Var));
        }
        int i3 = this.g.g.d().id;
        if (i3 != -1 && i3 == this.d.accountId && (this.c instanceof MainActivity)) {
            ImageView imageView = this.editComment;
            if (imageView == null || (i2 = this.b) == 2 || i2 == 3) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.editComment.setOnClickListener(new l());
            }
            ImageView imageView2 = this.deleteComment;
            if (imageView2 != null && this.b != 1) {
                imageView2.setVisibility(0);
                this.deleteComment.setOnClickListener(new a());
            } else if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            this.reportComment.setVisibility(8);
        } else {
            ImageView imageView3 = this.editComment;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            ImageView imageView4 = this.deleteComment;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            this.reportComment.setVisibility(this.b == 4 ? 8 : 0);
            this.reportComment.setOnClickListener(new b(b60Var));
        }
        View view = this.recommendationLayout;
        if (view != null) {
            int i4 = b60Var.recommendation;
            if (i4 == 0) {
                view.setVisibility(8);
                return;
            }
            if (i4 == 1) {
                view.setVisibility(0);
                this.recommendationText.setText(this.f.getResources().getString(R.string.i_suggest));
                this.recommendationText.setTextColor(ContextCompat.getColor(this.c, R.color.green));
                this.recommendationImage.setImageDrawable(ContextCompat.getDrawable(this.c, R.drawable.ic_circle_checked));
                return;
            }
            if (i4 == 2) {
                view.setVisibility(0);
                this.recommendationText.setText(this.c.getResources().getString(R.string.not_sure));
                this.recommendationText.setTextColor(ContextCompat.getColor(this.c, R.color.blue));
                this.recommendationImage.setImageDrawable(ContextCompat.getDrawable(this.c, R.drawable.ic_maybi));
                return;
            }
            if (i4 != 3) {
                return;
            }
            view.setVisibility(0);
            this.recommendationText.setText(this.f.getResources().getString(R.string.i_dont_suggest));
            this.recommendationText.setTextColor(ContextCompat.getColor(this.c, R.color.red));
            this.recommendationImage.setImageDrawable(ContextCompat.getDrawable(this.c, R.drawable.ic_circle_cancel));
        }
    }

    public final void h() {
        if (this.d.isLiked) {
            this.txtUseful.setTextColor(ContextCompat.getColor(this.c, R.color.green));
            this.txtUseful.setBackground(ContextCompat.getDrawable(this.c, R.drawable.design_btn_green_border_rounded_full));
        } else {
            this.txtUseful.setTextColor(ContextCompat.getColor(this.c, R.color.text_secondary));
            this.txtUseful.setBackground(ContextCompat.getDrawable(this.c, R.drawable.design_btn_gray_border_rounded));
        }
        if (this.d.isDisliked) {
            this.txtUnuseful.setTextColor(ContextCompat.getColor(this.c, R.color.red));
            this.txtUnuseful.setBackground(ContextCompat.getDrawable(this.c, R.drawable.design_btn_red_border_rounded_full));
        } else {
            this.txtUnuseful.setTextColor(ContextCompat.getColor(this.c, R.color.text_secondary));
            this.txtUnuseful.setBackground(ContextCompat.getDrawable(this.c, R.drawable.design_btn_gray_border_rounded));
        }
        if (this.d.likeCount == 0) {
            this.txtUseful.setText(this.c.getText(R.string.useful));
        } else {
            this.txtUseful.setText(String.format(this.c.getText(R.string.usefulWithNum).toString(), tf3.b(String.valueOf(this.d.likeCount))));
        }
        if (this.d.dislikeCount == 0) {
            this.txtUnuseful.setText(this.c.getText(R.string.unUseful));
        } else {
            this.txtUnuseful.setText(String.format(this.c.getText(R.string.unUsefulWithNum).toString(), tf3.b(String.valueOf(this.d.dislikeCount))));
        }
    }
}

package ir.mservices.mybook.viewholder;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.ao2;
import defpackage.ap;
import defpackage.bo2;
import defpackage.co2;
import defpackage.cp;
import defpackage.d70;
import defpackage.da;
import defpackage.do2;
import defpackage.eo2;
import defpackage.eu3;
import defpackage.f5;
import defpackage.f8;
import defpackage.g60;
import defpackage.ha0;
import defpackage.hl;
import defpackage.jn2;
import defpackage.lm;
import defpackage.ma0;
import defpackage.mc;
import defpackage.n1;
import defpackage.oi3;
import defpackage.p12;
import defpackage.qk2;
import defpackage.qk3;
import defpackage.sy;
import defpackage.t6;
import defpackage.tf3;
import defpackage.un2;
import defpackage.vn2;
import defpackage.wn2;
import defpackage.wu1;
import defpackage.wv2;
import defpackage.xn2;
import defpackage.yn2;
import defpackage.zn2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.fragments.ProfilePagerFragment;
import ir.mservices.mybook.viewholder.QuoteViewHolder;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ActionBarPopupWindow;
import ir.mservices.presentation.views.MyEllipsizeTextView;
import ir.mservices.presentation.views.ProfileImageView;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes2.dex */
public class QuoteViewHolder extends eu3 implements f8 {
    public View b;

    @Optional
    @InjectView(R.id.quoteBookCover)
    public BookCoverImageView bookCover;
    public Activity c;

    @Optional
    @InjectView(R.id.quoteCommentCount)
    public TextView commentCount;

    @Optional
    @InjectView(R.id.quoteCommentPanel)
    public View commentPanel;
    public int d;

    @Optional
    @InjectView(R.id.quoteDate)
    public TextView date;

    @Optional
    @InjectView(R.id.quoteDetailsLayout)
    public View detailsLayout;

    @Optional
    @InjectView(R.id.quoteDivider)
    public View divider;
    public GestureDetector e;
    public Runnable f;
    public Runnable g;
    public Runnable h;
    public Runnable i;
    public int j;
    public boolean k;
    public boolean l;

    @Optional
    @InjectView(R.id.quoteLikeCount)
    public TextView likeCount;

    @Optional
    @InjectView(R.id.quoteLikeImage)
    public ImageView likeImage;

    @Optional
    @InjectView(R.id.quoteLikeLayout)
    public View likeLayout;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;

    @Optional
    @InjectView(R.id.QuoteProfileImage)
    public ProfileImageView profileImage;
    public boolean q;

    @Optional
    @InjectView(R.id.quoteBodyText)
    public MyEllipsizeTextView quoteBodyText;

    @Optional
    @InjectView(R.id.quoteLayout)
    public View quoteLayout;

    @Optional
    @InjectView(R.id.quoteReply)
    public ImageView quoteReply;

    @Optional
    @InjectView(R.id.quoteTitleText)
    public carbon.widget.TextView quoteTitleText;

    @Optional
    @InjectView(R.id.quoteUserCommentLayout)
    public LinearLayout quoteUserCommentLayout;
    public boolean r;

    @Optional
    @InjectView(R.id.reportComment)
    public TextView reportComment;

    @Optional
    @InjectView(R.id.reportQuote)
    public ImageView reportQuote;
    public oi3 s;

    @Optional
    @InjectView(R.id.quoteShare)
    public ImageView shareImage;

    @Optional
    @InjectView(R.id.quoteUserComment)
    public MyEllipsizeTextView userComment;

    @Optional
    @InjectView(R.id.quoteUsername)
    public TextView username;
    public g60 y;
    public boolean z;

    public class a implements View.OnClickListener {
        public final /* synthetic */ eo2 a;

        public a(eo2 eo2Var) {
            this.a = eo2Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            QuoteViewHolder quoteViewHolder = QuoteViewHolder.this;
            MservicesActivity mservicesActivity = (MservicesActivity) quoteViewHolder.c;
            eo2 eo2Var = this.a;
            ActionBarPopupWindow actionBarPopupWindow = new ActionBarPopupWindow();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(mservicesActivity);
            ActionBarPopupWindow.ActionBarPopupWindowLayout actionBarPopupWindowLayout = new ActionBarPopupWindow.ActionBarPopupWindowLayout(mservicesActivity);
            Rect rect = new Rect();
            DropDownMenueHolder dropDownMenueHolder = new DropDownMenueHolder(layoutInflaterFrom.inflate(R.layout.item_drop_down_menu, (ViewGroup) null, false));
            String string = quoteViewHolder.b.getContext().getString(R.string.delete);
            ContextCompat.getColor(mservicesActivity, R.color.red);
            dropDownMenueHolder.title.setText(string);
            dropDownMenueHolder.image.setImageResource(R.drawable.ic_garbage_red);
            dropDownMenueHolder.b.setOnClickListener(new un2(quoteViewHolder, actionBarPopupWindow, mservicesActivity, eo2Var));
            DropDownMenueHolder dropDownMenueHolder2 = new DropDownMenueHolder(layoutInflaterFrom.inflate(R.layout.item_drop_down_menu, (ViewGroup) null, false));
            dropDownMenueHolder2.b(mservicesActivity.getResources().getString(R.string.remove_commenting), R.drawable.ic_turn_off_commnet);
            dropDownMenueHolder2.b.setOnClickListener(new vn2(quoteViewHolder, actionBarPopupWindow, mservicesActivity, eo2Var));
            DropDownMenueHolder dropDownMenueHolder3 = new DropDownMenueHolder(layoutInflaterFrom.inflate(R.layout.item_drop_down_menu, (ViewGroup) null, false));
            dropDownMenueHolder3.b(mservicesActivity.getResources().getString(R.string.open_commenting), R.drawable.ic_turn_on_commnet);
            dropDownMenueHolder3.b.setOnClickListener(new wn2(quoteViewHolder, actionBarPopupWindow, mservicesActivity, eo2Var));
            if (eo2Var.showComment) {
                actionBarPopupWindowLayout.addView(dropDownMenueHolder2.b);
            } else {
                actionBarPopupWindowLayout.addView(dropDownMenueHolder3.b);
            }
            actionBarPopupWindowLayout.addView(dropDownMenueHolder.b);
            actionBarPopupWindowLayout.setBackgroundColor(qk3.b().S1(mservicesActivity));
            actionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindowLayout.setOnTouchListener(new xn2(actionBarPopupWindow, rect));
            actionBarPopupWindowLayout.setDispatchKeyEventListener(new yn2(actionBarPopupWindow));
            actionBarPopupWindowLayout.setShowedFromBotton(false);
            actionBarPopupWindow.setContentView(actionBarPopupWindowLayout);
            actionBarPopupWindow.b = false;
            actionBarPopupWindow.setAnimationStyle(R.style.PopupAnimation);
            actionBarPopupWindow.setOutsideTouchable(true);
            actionBarPopupWindow.setClippingEnabled(true);
            actionBarPopupWindow.setInputMethodMode(2);
            actionBarPopupWindow.setSoftInputMode(0);
            actionBarPopupWindow.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(qk2.c(1000.0f, view.getContext()), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(qk2.c(1000.0f, view.getContext()), Integer.MIN_VALUE));
            actionBarPopupWindow.setFocusable(true);
            actionBarPopupWindow.showAsDropDown(view, 0, -view.getHeight());
            if (actionBarPopupWindow.b && actionBarPopupWindow.a == null) {
                ActionBarPopupWindow.ActionBarPopupWindowLayout actionBarPopupWindowLayout2 = (ActionBarPopupWindow.ActionBarPopupWindowLayout) actionBarPopupWindow.getContentView();
                actionBarPopupWindowLayout2.setTranslationY(0.0f);
                actionBarPopupWindowLayout2.setAlpha(1.0f);
                actionBarPopupWindowLayout2.setPivotX(actionBarPopupWindowLayout2.getMeasuredWidth());
                actionBarPopupWindowLayout2.setPivotY(0.0f);
                int itemsCount = actionBarPopupWindowLayout2.getItemsCount();
                actionBarPopupWindowLayout2.h.clear();
                int i = 0;
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    View viewA = actionBarPopupWindowLayout2.a(i2);
                    if (viewA.getVisibility() == 0) {
                        actionBarPopupWindowLayout2.h.put(viewA, Integer.valueOf(i));
                        viewA.setAlpha(0.0f);
                        i++;
                    }
                }
                if (actionBarPopupWindowLayout2.f) {
                    actionBarPopupWindowLayout2.e = itemsCount - 1;
                } else {
                    actionBarPopupWindowLayout2.e = 0;
                }
                AnimatorSet animatorSet = new AnimatorSet();
                actionBarPopupWindow.a = animatorSet;
                animatorSet.playTogether(ObjectAnimator.ofFloat(actionBarPopupWindowLayout2, "backScaleY", 0.0f, 1.0f), ObjectAnimator.ofInt(actionBarPopupWindowLayout2, "backAlpha", 0, 255));
                actionBarPopupWindow.a.setDuration((i * 16) + 150);
                actionBarPopupWindow.a.addListener(new n1(actionBarPopupWindow));
                actionBarPopupWindow.a.start();
            }
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ eo2 a;

        public b(eo2 eo2Var) {
            this.a = eo2Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            QuoteViewHolder.e(QuoteViewHolder.this.c, this.a);
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ eo2 a;

        public c(eo2 eo2Var) {
            this.a = eo2Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            QuoteViewHolder quoteViewHolder = QuoteViewHolder.this;
            ((MainActivity) quoteViewHolder.c).J0(this.a.bookId, quoteViewHolder.bookCover, 3);
        }
    }

    public class d implements View.OnLongClickListener {
        public final /* synthetic */ eo2 a;

        public d(eo2 eo2Var) {
            this.a = eo2Var;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            QuoteViewHolder quoteViewHolder = QuoteViewHolder.this;
            BookCoverImageView bookCoverImageView = quoteViewHolder.bookCover;
            String str = this.a.coverUri;
            hl hlVar = new hl();
            hlVar.y = bookCoverImageView;
            ha0 ha0VarP = qk2.p(bookCoverImageView);
            ha0VarP.d -= qk2.c(9.0f, quoteViewHolder.c);
            hlVar.y2(ap.l(false, str), ma0.e(str, 0, 800), ha0VarP, false);
            hlVar.show(((MainActivity) quoteViewHolder.c).getSupportFragmentManager(), (String) null);
            return true;
        }
    }

    public class e implements View.OnClickListener {
        public final /* synthetic */ eo2 a;

        public e(eo2 eo2Var) {
            this.a = eo2Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            QuoteViewHolder quoteViewHolder = QuoteViewHolder.this;
            if (t6.b(quoteViewHolder.d) == 3) {
                da.c(quoteViewHolder.y.d().id);
            }
            MainActivity mainActivity = (MainActivity) QuoteViewHolder.this.c;
            int i = ProfilePagerFragment.B;
            eo2 eo2Var = this.a;
            mainActivity.b1(i, eo2Var.accountId, eo2Var.profileImageUri, eo2Var.nickname, eo2Var.verifiedAccount);
        }
    }

    public class f implements View.OnLongClickListener {
        public final /* synthetic */ eo2 a;

        public f(eo2 eo2Var) {
            this.a = eo2Var;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            hl hlVar = new hl();
            QuoteViewHolder quoteViewHolder = QuoteViewHolder.this;
            hlVar.y = quoteViewHolder;
            hlVar.y2(ap.k(this.a.profileImageUri), ma0.d(this.a.profileImageUri), qk2.p(quoteViewHolder.profileImage), true);
            hlVar.show(((MainActivity) QuoteViewHolder.this.c).getSupportFragmentManager(), "Profile");
            return false;
        }
    }

    public class g implements View.OnClickListener {
        public final /* synthetic */ eo2 a;

        public g(eo2 eo2Var) {
            this.a = eo2Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ((MainActivity) QuoteViewHolder.this.c).R0(this.a);
        }
    }

    public class h implements View.OnClickListener {
        public final /* synthetic */ eo2 a;

        public h(eo2 eo2Var) {
            this.a = eo2Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            QuoteViewHolder.b(QuoteViewHolder.this, this.a, false);
        }
    }

    public class i implements Runnable {
        public final /* synthetic */ eo2 a;

        public i(eo2 eo2Var) {
            this.a = eo2Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            QuoteViewHolder.b(QuoteViewHolder.this, this.a, true);
        }
    }

    public QuoteViewHolder(Activity activity, oi3 oi3Var, View view, int i2) {
        int dimensionPixelSize;
        int iH;
        int i3;
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        this.c = activity;
        this.s = oi3Var;
        this.y = oi3Var.g;
        this.b = view;
        this.d = i2;
        ButterKnife.inject(this, view);
        mc mcVarB = qk3.b();
        this.quoteLayout.setBackgroundColor(mcVarB.O0(this.c));
        this.quoteBodyText.setTextColor(mcVarB.Q1(this.c));
        this.username.setTextColor(mcVarB.I1(this.c));
        this.quoteTitleText.setTextColor(mcVarB.I1(this.c));
        this.likeImage.setColorFilter(mcVarB.S(this.c));
        this.likeCount.setTextColor(mcVarB.S(this.c));
        this.shareImage.setColorFilter(mcVarB.S(this.c));
        this.quoteReply.setColorFilter(mcVarB.S(this.c));
        this.reportQuote.setColorFilter(mcVarB.S(this.c));
        this.divider.setBackgroundColor(mcVarB.u0(this.c));
        this.userComment.setTextColor(mcVarB.Q1(this.c));
        this.reportComment.setTextColor(mcVarB.S(this.c));
        if (t6.b(this.d) == 3) {
            this.quoteBodyText.setTextColor(mcVarB.S(this.c));
        }
        this.b.setClickable(true);
        if (i2 == 0) {
            throw null;
        }
        int i4 = i2 - 1;
        if (i4 == 0) {
            this.k = true;
            this.l = false;
            this.m = true;
            this.n = true;
            this.o = true;
            this.p = true;
            this.q = true;
            this.r = true;
        } else if (i4 == 1) {
            this.k = true;
            this.l = true;
            this.m = false;
            this.n = true;
            this.o = true;
            this.p = true;
            this.q = true;
            this.r = true;
        } else if (i4 == 2) {
            this.k = true;
            this.l = true;
            this.m = true;
            this.n = true;
            this.o = true;
            this.p = true;
            this.q = true;
            this.r = true;
        } else if (i4 == 3) {
            this.k = true;
            this.l = false;
            this.m = true;
            this.n = true;
            this.o = false;
            this.p = false;
            this.q = false;
            this.r = false;
            this.date.setVisibility(8);
        } else if (i4 == 4) {
            this.k = false;
            this.l = true;
            this.m = true;
            this.n = true;
            this.o = false;
            this.p = true;
            this.q = false;
            this.r = true;
        } else if (i4 == 5) {
            this.k = false;
            this.l = false;
            this.m = false;
            this.n = false;
            this.o = false;
            this.p = true;
            this.q = false;
            this.r = false;
        }
        if (this.l) {
            this.bookCover.setVisibility(0);
            this.quoteTitleText.setVisibility(0);
        } else {
            this.bookCover.setVisibility(8);
            this.quoteTitleText.setVisibility(8);
        }
        if (this.m) {
            this.profileImage.setVisibility(0);
            this.username.setVisibility(0);
        } else {
            this.profileImage.setVisibility(8);
            this.username.setVisibility(8);
        }
        if (this.n) {
            this.detailsLayout.setVisibility(0);
        } else {
            this.detailsLayout.setVisibility(8);
        }
        if (this.r) {
            this.shareImage.setVisibility(0);
        } else {
            this.shareImage.setVisibility(8);
        }
        int dimensionPixelSize2 = activity.getResources().getDimensionPixelSize(R.dimen.new_large_padding);
        int dimensionPixelSize3 = activity.getResources().getDimensionPixelSize(R.dimen.new_small_padding);
        if (i2 == 4) {
            this.b.setPadding(dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3);
        } else {
            int i5 = dimensionPixelSize2 / 2;
            this.b.setPadding(i5, dimensionPixelSize2, i5, dimensionPixelSize2);
        }
        boolean z = i2 == 4;
        cp cpVar = ap.g;
        if (cpVar == null) {
            i3 = 0;
        } else {
            if (z) {
                iH = cpVar.h(z, cpVar.a);
                dimensionPixelSize = cpVar.a.getResources().getDimensionPixelSize(R.dimen.new_small_padding);
            } else {
                int iH2 = cpVar.h(z, cpVar.a);
                dimensionPixelSize = cpVar.a.getResources().getDimensionPixelSize(R.dimen.new_large_padding);
                iH = iH2;
            }
            i3 = (dimensionPixelSize * 2) + iH;
        }
        this.b.setLayoutParams(new LinearLayout.LayoutParams(i3, -2));
        int iC = this.l ? qk2.c(92.0f, activity) : dimensionPixelSize3;
        int iC2 = this.m ? qk2.c(33.0f, activity) : dimensionPixelSize2;
        boolean z2 = i2 == 4;
        cp cpVar2 = ap.g;
        this.j = cpVar2 == null ? 0 : cpVar2.h(z2, activity);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.quoteLayout.getLayoutParams();
        layoutParams.setMargins(0, iC, 0, dimensionPixelSize3);
        int i6 = this.j;
        layoutParams.width = i6;
        layoutParams.height = i6;
        this.quoteLayout.setLayoutParams(layoutParams);
        this.quoteLayout.setPadding(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, iC2);
        if (i2 != 4) {
            this.detailsLayout.getLayoutParams().width = this.j;
            this.userComment.getLayoutParams().width = this.j;
        }
        this.e = new GestureDetector(activity, new co2(this));
        this.quoteLayout.setOnTouchListener(new do2(this));
    }

    public static void b(QuoteViewHolder quoteViewHolder, eo2 eo2Var, boolean z) {
        quoteViewHolder.getClass();
        boolean z2 = eo2Var.isLiked;
        if (z2 && !z && !eo2Var.isLocked) {
            if (wv2.l()) {
                eo2Var.isLiked = false;
                int iMax = Math.max(0, eo2Var.likeCount - 1);
                eo2Var.likeCount = iMax;
                quoteViewHolder.likeCount.setText(tf3.a(iMax));
                qk2.f(quoteViewHolder.c).m(Integer.valueOf(R.drawable.ic_like)).l(R.drawable.ic_liked).B(quoteViewHolder.likeImage);
                eo2Var.isLocked = true;
                quoteViewHolder.s.b.c(eo2Var.id, new zn2(quoteViewHolder, eo2Var));
                return;
            }
            return;
        }
        if (z2 || eo2Var.isLocked || !wv2.l()) {
            return;
        }
        eo2Var.isLiked = true;
        int i2 = eo2Var.likeCount + 1;
        eo2Var.likeCount = i2;
        quoteViewHolder.likeCount.setText(tf3.a(i2));
        qk2.f(quoteViewHolder.c).m(Integer.valueOf(R.drawable.ic_liked)).l(R.drawable.ic_like).B(quoteViewHolder.likeImage);
        eo2Var.isLocked = true;
        quoteViewHolder.s.b.G(eo2Var.id, new ao2(quoteViewHolder, eo2Var));
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.3f, 1.0f, 1.3f, quoteViewHolder.likeImage.getWidth() / 2, quoteViewHolder.likeImage.getHeight() / 2);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setDuration(150L);
        scaleAnimation.setAnimationListener(new bo2(quoteViewHolder));
        quoteViewHolder.likeImage.startAnimation(scaleAnimation);
    }

    public static void e(Context context, eo2 eo2Var) {
        String str;
        String string;
        StaticLayout staticLayoutB;
        lm lmVar = new lm(eo2Var.bookName, eo2Var.authorName, eo2Var.publisherName, eo2Var.data.quote, (int) context.getResources().getDimension(R.dimen.epub_horizontal_padding));
        StringBuilder sbA = p12.a("https://taaghche.ir/quotes/");
        sbA.append(eo2Var.id);
        lmVar.l = sbA.toString();
        if (!lmVar.c(context, 32)) {
            Toast.makeText(context, context.getString(R.string.too_much_to_share), 1).show();
            return;
        }
        if (lmVar.c(context, 48)) {
            lmVar.c = 48;
        } else if (lmVar.c(context, 42)) {
            lmVar.c = 42;
        } else if (lmVar.c(context, 36)) {
            lmVar.c = 36;
        } else {
            lmVar.c = 32;
        }
        boolean z = false;
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(900, 900, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            bitmapCreateBitmap.eraseColor(-1646651);
            Paint paint = new Paint(1);
            paint.setTextSize(28);
            paint.setTypeface(lmVar.b);
            paint.setColor(-10535645);
            TextPaint textPaint = new TextPaint(paint);
            int i2 = lmVar.h / 2;
            if (ma0.m(lmVar.j)) {
                str = lmVar.i;
            } else {
                str = lmVar.i + "  |  " + lmVar.j;
            }
            StaticLayout staticLayoutB2 = lmVar.b(str, textPaint);
            if (staticLayoutB2.getLineCount() > 1) {
                if (!str.equals(lmVar.i)) {
                    str = lmVar.i;
                    staticLayoutB2 = lmVar.b(str, textPaint);
                }
                if (staticLayoutB2.getLineCount() > 1) {
                    staticLayoutB2 = lmVar.b(str.substring(0, staticLayoutB2.getLineEnd(0)), textPaint);
                }
            }
            int iA = lmVar.a(str, staticLayoutB2, canvas, paint, i2, true);
            paint.setTextSize(lmVar.c);
            paint.setColor(ViewCompat.MEASURED_STATE_MASK);
            TextPaint textPaint2 = new TextPaint(paint);
            StaticLayout staticLayoutB3 = lmVar.b(lmVar.a, textPaint2);
            int height = staticLayoutB3.getHeight();
            int i3 = lmVar.g;
            if (height > i3) {
                staticLayoutB3 = lmVar.b(lmVar.a.subSequence(0, staticLayoutB3.getLineEnd(staticLayoutB3.getLineForVertical(i3) - 1)), textPaint2);
            }
            lmVar.a(lmVar.a, staticLayoutB3, canvas, paint, iA + (lmVar.h / 2), false);
            paint.setTextSize(24);
            paint.setColor(-10535645);
            TextPaint textPaint3 = new TextPaint(paint);
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.ic_epub_share_logo);
            int i4 = lmVar.f;
            int i5 = 900 - i4;
            canvas.drawBitmap(bitmapDecodeResource, new Rect(0, 0, bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight()), new Rect(i5 / 2, i5, (i5 / 2) + i4, 900), textPaint3);
            if (ma0.m(lmVar.k)) {
                string = context.getString(R.string.share_footer);
            } else {
                string = lmVar.k + " | " + context.getString(R.string.share_footer);
            }
            StaticLayout staticLayoutB4 = lmVar.b(string, textPaint3);
            if (staticLayoutB4.getLineCount() > 1) {
                string = context.getString(R.string.share_footer);
                staticLayoutB = lmVar.b(string, textPaint3);
            } else {
                staticLayoutB = staticLayoutB4;
            }
            lmVar.a(string, staticLayoutB, canvas, paint, ((900 - staticLayoutB.getHeight()) - lmVar.f) - (lmVar.h / 3), true);
            boolean zE = lmVar.e(context, bitmapCreateBitmap);
            bitmapCreateBitmap.recycle();
            bitmapDecodeResource.recycle();
            z = zE;
        } catch (Exception unused) {
        }
        if (!z) {
            Toast.makeText(context, context.getString(R.string.share_failed), 1).show();
            return;
        }
        f5 f5VarA = f5.a(context);
        context.getResources().getString(R.string.quote_item);
        context.getResources().getString(R.string.share);
        f5VarA.getClass();
    }

    @Override // defpackage.f8
    public final void J0() {
        this.profileImage.setVisibility(0);
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.b;
    }

    @Override // defpackage.f8
    public final void a0() {
        this.profileImage.setVisibility(4);
    }

    public final void c(boolean z) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.quoteLayout.getLayoutParams();
        layoutParams.height = -2;
        if (z) {
            this.quoteLayout.setLayoutParams(layoutParams);
        }
        ((LinearLayout.LayoutParams) this.quoteBodyText.getLayoutParams()).weight = 0.0f;
        ((LinearLayout.LayoutParams) this.quoteBodyText.getLayoutParams()).height = -2;
    }

    public final void d(final eo2 eo2Var, Runnable runnable, Runnable runnable2) {
        if (eo2Var == null) {
            return;
        }
        this.h = runnable;
        this.i = runnable2;
        int i2 = 2;
        this.quoteTitleText.setText(ma0.m(eo2Var.authorName) ? eo2Var.bookName : String.format("%s | %s", eo2Var.bookName, eo2Var.authorName));
        jn2 jn2Var = eo2Var.data;
        if (jn2Var != null) {
            this.quoteBodyText.setText(jn2Var.quote);
        } else {
            this.quoteBodyText.setText("");
        }
        if (this.l) {
            this.bookCover.z(ap.l(false, eo2Var.coverUri), true);
            this.bookCover.setOnClickListener(new c(eo2Var));
            this.bookCover.setOnLongClickListener(new d(eo2Var));
        }
        if (this.m) {
            this.profileImage.U.b(ap.k(eo2Var.profileImageUri), "", eo2Var.accountId, eo2Var.nickname, false, false, false, null);
            this.profileImage.setOnClickListener(new e(eo2Var));
            this.profileImage.setOnLongClickListener(new f(eo2Var));
            this.username.setText(eo2Var.nickname);
        }
        if (this.o && eo2Var.showComment) {
            this.commentPanel.setVisibility(0);
            this.commentPanel.setOnClickListener(new g(eo2Var));
            this.commentCount.setText(tf3.a(eo2Var.commentCount));
        } else {
            this.commentPanel.setVisibility(8);
        }
        if (this.n) {
            this.date.setText(tf3.b(eo2Var.creationDate));
            this.likeCount.setText(tf3.b(String.valueOf(eo2Var.likeCount)));
            if (eo2Var.isLiked) {
                qk2.f(this.c).m(Integer.valueOf(R.drawable.ic_liked)).B(this.likeImage);
            } else {
                qk2.f(this.c).m(Integer.valueOf(R.drawable.ic_like)).B(this.likeImage);
            }
        }
        if (!this.p || ma0.m(eo2Var.description)) {
            this.quoteUserCommentLayout.setVisibility(8);
            this.userComment.setVisibility(8);
            this.divider.setVisibility(8);
            if (this.q) {
                this.reportComment.setVisibility(0);
            } else {
                this.reportComment.setVisibility(8);
            }
        } else {
            this.quoteUserCommentLayout.setVisibility(0);
            this.userComment.setVisibility(0);
            if (this.q) {
                this.reportComment.setVisibility(0);
            } else {
                this.reportComment.setVisibility(8);
            }
            this.divider.setVisibility(0);
            this.userComment.setText(eo2Var.description);
            this.userComment.setMovementMethod(LinkMovementMethod.getInstance());
            if (this.d == 6) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(350L);
                this.userComment.startAnimation(alphaAnimation);
            }
        }
        this.userComment.setOnClickListener(new View.OnClickListener() { // from class: tn2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuoteViewHolder quoteViewHolder = this.a;
                eo2 eo2Var2 = eo2Var;
                quoteViewHolder.getClass();
                eo2Var2.isCaptionExpanded = true;
                quoteViewHolder.userComment.setMaxLines(100);
            }
        });
        this.reportComment.setOnClickListener(new sy(this, 10));
        this.likeLayout.setOnClickListener(new h(eo2Var));
        this.f = new i(eo2Var);
        if ((this.y.d().id != -1 && this.y.d().id == eo2Var.accountId) && this.k) {
            this.reportQuote.setVisibility(0);
            this.reportQuote.setOnClickListener(new a(eo2Var));
        } else {
            this.reportQuote.setVisibility(8);
        }
        this.shareImage.setOnClickListener(new b(eo2Var));
        int i3 = this.d;
        int i4 = 5;
        if (i3 == 5) {
            new Handler().post(new d70(this, i4));
        } else if (i3 != 4) {
            if (eo2Var.isExpanded) {
                c(false);
            } else {
                ((RelativeLayout.LayoutParams) this.quoteLayout.getLayoutParams()).height = this.j;
                ((LinearLayout.LayoutParams) this.quoteBodyText.getLayoutParams()).weight = 1.0f;
                ((LinearLayout.LayoutParams) this.quoteBodyText.getLayoutParams()).height = 0;
            }
            if (eo2Var.isCaptionExpanded) {
                this.userComment.setMaxLines(100);
            } else {
                this.userComment.setMaxLines(5);
            }
        }
        this.g = new wu1(this, eo2Var, i2);
    }
}

package ir.mservices.mybook.adapters.content;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.ap;
import defpackage.b21;
import defpackage.eu3;
import defpackage.ew2;
import defpackage.f8;
import defpackage.h0;
import defpackage.hl;
import defpackage.iq;
import defpackage.jp;
import defpackage.ma0;
import defpackage.mc;
import defpackage.p12;
import defpackage.pc0;
import defpackage.qk2;
import defpackage.qk3;
import defpackage.tf3;
import defpackage.vn;
import defpackage.xx2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.CustomTypefaceSpan;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.MyEllipsizeTextView;
import ir.mservices.presentation.views.RatingBar;

/* JADX INFO: loaded from: classes2.dex */
public class ContentBoxBookViewHolder extends eu3 implements f8 {

    @Optional
    @InjectView(R.id.bookContentAutor)
    public TextView author;
    public MainActivity b;

    @Optional
    @InjectView(R.id.bookContentBeforeOffPrice)
    public TextView beforeOffPrice;
    public View c;

    @Optional
    @InjectView(R.id.bookContentCallToAction)
    public TextView callToActionPanel;

    @Optional
    @InjectView(R.id.bookContentCover)
    public BookCoverImageView cover;
    public vn d;

    @Optional
    @InjectView(R.id.bookContentDes)
    public MyEllipsizeTextView des;
    public xx2 e;

    @Optional
    @InjectView(R.id.bookContentRateCount)
    public TextView rateCount;

    @Optional
    @InjectView(R.id.bookContentRatingBar)
    public RatingBar ratingBar;

    @Optional
    @InjectView(R.id.bookContentTitle)
    public TextView title;

    public class a implements View.OnClickListener {
        public final /* synthetic */ iq a;

        public a(iq iqVar) {
            this.a = iqVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.getContentConfig().isCollapsed = false;
            ContentBoxBookViewHolder.this.des.setMaxLines(1000);
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ jp a;

        public b(jp jpVar) {
            this.a = jpVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ContentBoxBookViewHolder contentBoxBookViewHolder = ContentBoxBookViewHolder.this;
            contentBoxBookViewHolder.b.I0(this.a, contentBoxBookViewHolder.cover);
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ jp a;

        public c(jp jpVar) {
            this.a = jpVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ContentBoxBookViewHolder contentBoxBookViewHolder = ContentBoxBookViewHolder.this;
            contentBoxBookViewHolder.b.I0(this.a, contentBoxBookViewHolder.cover);
        }
    }

    public class d implements View.OnLongClickListener {
        public final /* synthetic */ jp a;

        public d(jp jpVar) {
            this.a = jpVar;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            hl hlVar = new hl();
            ContentBoxBookViewHolder contentBoxBookViewHolder = ContentBoxBookViewHolder.this;
            hlVar.y = contentBoxBookViewHolder;
            hlVar.y2(ap.l(this.a.isAudioBook(), this.a.getCoverUri()), ma0.d(this.a.getCoverUri()), qk2.p(contentBoxBookViewHolder.cover), false);
            hlVar.show(ContentBoxBookViewHolder.this.b.getSupportFragmentManager(), "safdfdsad");
            return true;
        }
    }

    public class e extends pc0<Bitmap> {
        public String d;

        public e(String str) {
            this.d = str;
        }

        @Override // defpackage.mj3
        public final void e(@NonNull Object obj) {
            Bitmap bitmap = (Bitmap) obj;
            vn vnVar = ContentBoxBookViewHolder.this.d;
            if (vnVar == null || !this.d.equalsIgnoreCase(vnVar.icon)) {
                return;
            }
            ContentBoxBookViewHolder contentBoxBookViewHolder = ContentBoxBookViewHolder.this;
            contentBoxBookViewHolder.des.setText(contentBoxBookViewHolder.b(contentBoxBookViewHolder.d, bitmap, true));
        }

        @Override // defpackage.pc0, defpackage.mj3
        public final void g(@Nullable Drawable drawable) {
            ContentBoxBookViewHolder contentBoxBookViewHolder = ContentBoxBookViewHolder.this;
            contentBoxBookViewHolder.des.setText(contentBoxBookViewHolder.b(contentBoxBookViewHolder.d, null, false));
        }

        @Override // defpackage.mj3
        public final void j(@Nullable Drawable drawable) {
        }
    }

    public ContentBoxBookViewHolder(MainActivity mainActivity, View view) {
        this.b = mainActivity;
        this.e = mainActivity.g;
        this.c = view;
        ButterKnife.inject(this, view);
        mc mcVarB = qk3.b();
        this.c.setBackground(mcVarB.L(this.b));
        this.title.setTextColor(mcVarB.A(this.b));
        this.author.setTextColor(mcVarB.S(this.b));
        this.rateCount.setTextColor(mcVarB.A(this.b));
        DrawableCompat.setTint(DrawableCompat.wrap(this.ratingBar.getProgressDrawable()), mcVarB.A(this.b));
        this.des.setTextColor(mcVarB.S(this.b));
        this.callToActionPanel.setTextColor(mcVarB.A(this.b));
        this.callToActionPanel.setBackground(mcVarB.N0(this.b));
        this.beforeOffPrice.setTextColor(mcVarB.S(this.b));
        this.c.setClickable(true);
        TextView textView = this.beforeOffPrice;
        textView.setPaintFlags(textView.getPaintFlags() | 16);
    }

    @Override // defpackage.f8
    public final void J0() {
        this.cover.setVisibility(0);
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.c;
    }

    @Override // defpackage.f8
    public final void a0() {
        this.cover.setVisibility(4);
    }

    public final SpannableString b(vn vnVar, Bitmap bitmap, boolean z) {
        String strA = z ? h0.a(p12.a("  "), vnVar.title, ": ") : h0.a(new StringBuilder(), vnVar.title, ": ");
        StringBuilder sbA = p12.a(strA);
        sbA.append(vnVar.description);
        SpannableString spannableString = new SpannableString(sbA.toString());
        spannableString.setSpan(new ForegroundColorSpan(ma0.o(vnVar.color)), 0, strA.length(), 33);
        spannableString.setSpan(new CustomTypefaceSpan(b21.a(this.b, "NazanintarB")), 0, strA.length(), 33);
        if (!z) {
            return spannableString;
        }
        Drawable bitmapDrawable = bitmap != null ? new BitmapDrawable(this.b.getResources(), bitmap) : ContextCompat.getDrawable(this.b, R.drawable.ic_circle_white);
        bitmapDrawable.setBounds(0, 0, qk2.c(17.0f, this.b), qk2.c(17.0f, this.b));
        spannableString.setSpan(new ImageSpan(bitmapDrawable, 1), 0, 1, 17);
        return spannableString;
    }

    public final void c(iq iqVar) {
        StringBuilder sb;
        String str;
        if (iqVar == null || iqVar.getContentConfig().getBooks().length == 0) {
            return;
        }
        jp jpVar = iqVar.getContentConfig().getBooks()[0];
        this.cover.z(ap.l(jpVar.isAudioBook(), jpVar.getCoverUri()), jpVar.isShowOverlay());
        BookCoverImageView bookCoverImageView = this.cover;
        if (jpVar.isAudioBook()) {
            sb = new StringBuilder();
            str = "کتاب صوتی ";
        } else {
            sb = new StringBuilder();
            str = "کتاب متنی ";
        }
        sb.append(str);
        sb.append(jpVar.getTitle());
        bookCoverImageView.setContentDescription(sb.toString());
        this.cover.setAudioBookCover(jpVar.isAudioBook());
        if (ma0.m(jpVar.getTitle())) {
            this.title.setVisibility(8);
        } else {
            this.title.setText(jpVar.getTitle());
            this.title.setVisibility(0);
        }
        if (ma0.m(jpVar.getBookDetailsAuthorsStatement())) {
            this.author.setVisibility(8);
        } else {
            this.author.setText(jpVar.getBookDetailsAuthorsStatement());
            this.author.setVisibility(0);
        }
        if (jpVar.getRatesCounts().length > 5) {
            this.ratingBar.setRating(jpVar.getRating());
            TextView textView = this.rateCount;
            StringBuilder sbA = p12.a("(");
            sbA.append(Integer.toString(jpVar.getRatesCounts()[5]));
            sbA.append(")");
            textView.setText(tf3.b(sbA.toString()));
            this.ratingBar.setVisibility(0);
            this.rateCount.setVisibility(0);
        } else {
            this.ratingBar.setVisibility(8);
            this.rateCount.setVisibility(8);
        }
        if (jpVar.getReviews() == null || jpVar.getReviews().size() == 0 || ma0.m(jpVar.getReviews().get(0).description)) {
            this.d = null;
            this.des.setVisibility(8);
        } else {
            vn vnVar = jpVar.getReviews().get(0);
            this.d = vnVar;
            if (ma0.m(vnVar.icon)) {
                this.des.setText(b(vnVar, null, false));
            } else {
                this.des.setText(b(vnVar, null, true));
                ew2<Bitmap> ew2VarB = qk2.f(this.b).b();
                String str2 = vnVar.icon;
                ew2VarB.K = str2;
                ew2VarB.M = true;
                ew2VarB.z(new e(str2));
            }
            this.des.setVisibility(0);
            if (iqVar.getContentConfig().isCollapsed) {
                this.des.setMaxLines(5);
            } else {
                this.des.setMaxLines(1000);
            }
            this.des.setOnClickListener(new a(iqVar));
        }
        TextView textView2 = this.callToActionPanel;
        float currentPrice = jpVar.getCurrentPrice(this.e.e());
        boolean zE = this.e.e();
        String strA = this.e.a();
        MainActivity mainActivity = this.b;
        textView2.setSpannableStringBuilder(tf3.e(currentPrice, zE, strA, mainActivity, mainActivity.getResources().getDimensionPixelSize(R.dimen.text_size_micro)));
        if (ma0.m(jpVar.getSticker())) {
            this.cover.s();
        } else {
            this.cover.setOffLabel(jpVar.getSticker());
        }
        if (jpVar.getCurrentBeforeOffPrice(this.e.e()) != 0.0f) {
            this.beforeOffPrice.setVisibility(0);
            TextView textView3 = this.beforeOffPrice;
            float currentBeforeOffPrice = jpVar.getCurrentBeforeOffPrice(this.e.e());
            boolean zE2 = this.e.e();
            String strA2 = this.e.a();
            MainActivity mainActivity2 = this.b;
            textView3.setSpannableStringBuilder(tf3.e(currentBeforeOffPrice, zE2, strA2, mainActivity2, mainActivity2.getResources().getDimensionPixelSize(R.dimen.text_size_micro)));
        } else {
            this.beforeOffPrice.setVisibility(8);
        }
        this.callToActionPanel.setOnClickListener(new b(jpVar));
        this.cover.setOnClickListener(new c(jpVar));
        this.cover.setOnLongClickListener(new d(jpVar));
    }
}

package ir.mservices.mybook.viewholder;

import android.view.View;
import androidx.core.content.ContextCompat;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.ap;
import defpackage.eu3;
import defpackage.f8;
import defpackage.jo;
import defpackage.jp;
import defpackage.ma0;
import defpackage.mc;
import defpackage.qk3;
import defpackage.tf3;
import defpackage.uf3;
import defpackage.xx2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.viewholder.RowViewHolder;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.RatingBar;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class RowViewHolder extends eu3 implements f8 {
    public MainActivity b;

    @Optional
    @InjectView(R.id.book_item_before_off_price_text)
    public TextView beforeOffPrice;

    @Optional
    @InjectView(R.id.book_item_author)
    public TextView bookAuthor;

    @Optional
    @InjectView(R.id.book_item_cover)
    public BookCoverImageView bookCover;

    @Optional
    @InjectView(R.id.book_item_price_text)
    public TextView bookPrice;

    @Optional
    @InjectView(R.id.book_item_publishe)
    public TextView bookPublisher;

    @Optional
    @InjectView(R.id.bookItemRatingBar)
    public RatingBar bookRatingBar;

    @Optional
    @InjectView(R.id.book_item_title)
    public TextView bookTitle;
    public View c;
    public String d;

    @Optional
    @InjectView(R.id.row_book_divider)
    public View divider;
    public xx2 e;

    public RowViewHolder(View view, MainActivity mainActivity) {
        this.b = mainActivity;
        this.e = mainActivity.g;
        this.c = view;
        ButterKnife.inject(this, view);
        mc mcVarB = qk3.b();
        this.bookTitle.setTextColor(mcVarB.Q1(this.b));
        this.divider.setBackgroundColor(mcVarB.u0(this.b));
        this.c.setBackground(mcVarB.f1(this.b));
    }

    @Override // defpackage.f8
    public final void J0() {
        this.bookCover.setVisibility(0);
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.c;
    }

    @Override // defpackage.f8
    public final void a0() {
        this.bookCover.setVisibility(4);
    }

    public final void b(final jp jpVar, String str, final jo joVar) {
        StringBuilder sb;
        String str2;
        if (str == null) {
            str = "";
        }
        this.d = str;
        this.bookCover.setAudioBookCover(jpVar.isAudioBook());
        this.bookCover.z(ap.l(jpVar.isAudioBook(), jpVar.getCoverUri()), jpVar.isShowOverlay());
        BookCoverImageView bookCoverImageView = this.bookCover;
        if (jpVar.isAudioBook()) {
            sb = new StringBuilder();
            str2 = "کتاب صوتی ";
        } else {
            sb = new StringBuilder();
            str2 = "کتاب متنی ";
        }
        sb.append(str2);
        sb.append(jpVar.getTitle());
        bookCoverImageView.setContentDescription(sb.toString());
        if (ma0.m(jpVar.getSticker())) {
            this.bookCover.s();
        } else {
            this.bookCover.setOffLabel(jpVar.getSticker());
        }
        if (jpVar.getTitle() != null) {
            this.bookTitle.setText(jpVar.getTitle());
            this.bookTitle.setVisibility(0);
        } else {
            this.bookTitle.setVisibility(8);
        }
        if (jpVar.getBookDetailsAuthorsStatement() != null) {
            this.bookAuthor.setText(jpVar.getBookDetailsAuthorsStatement());
            this.bookAuthor.setVisibility(0);
        } else {
            this.bookAuthor.setVisibility(8);
        }
        if (jpVar.getPublisher() == null || jpVar.isAudioBook()) {
            this.bookPublisher.setVisibility(8);
        } else {
            this.bookPublisher.setText(jpVar.getPublisher());
            this.bookPublisher.setVisibility(0);
        }
        if ((this.b.A.getSelectedItemId() == R.id.bottom_navigation_unlimited) && jpVar.isSubscriptionAvailable()) {
            this.beforeOffPrice.setVisibility(8);
            this.bookPrice.setVisibility(8);
        } else {
            if (jpVar.getCurrentBeforeOffPrice(this.e.e()) != 0.0f) {
                uf3 uf3Var = new uf3();
                StringBuilder sb2 = new StringBuilder();
                xx2 xx2Var = this.e;
                sb2.append(xx2Var.b(jpVar.getCurrentBeforeOffPrice(xx2Var.e())));
                sb2.append(" ");
                sb2.append(this.e.a());
                uf3Var.a(tf3.c(sb2.toString(), this.e.e()), ContextCompat.getColor(this.b, R.color.text_secondary), (int) this.b.getResources().getDimension(R.dimen.text_size_mini));
                this.beforeOffPrice.setSpannableStringBuilder(uf3Var.c());
                this.beforeOffPrice.setVisibility(0);
            } else {
                this.beforeOffPrice.setVisibility(8);
            }
            this.bookPrice.setVisibility(0);
            uf3 uf3Var2 = new uf3();
            if (jpVar.getCurrentPrice(this.e.e()) == 0.0f) {
                uf3Var2.b(this.b.getResources().getString(R.string.free), !ma0.m(jpVar.getPriceColor()) ? ma0.o(jpVar.getPriceColor()) : ContextCompat.getColor(this.b, R.color.green), (int) this.b.getResources().getDimension(R.dimen.text_size_small));
            } else {
                xx2 xx2Var2 = this.e;
                uf3Var2.b(tf3.c(xx2Var2.b(jpVar.getCurrentPrice(xx2Var2.e())), this.e.e()), !ma0.m(jpVar.getPriceColor()) ? ma0.o(jpVar.getPriceColor()) : ContextCompat.getColor(this.b, R.color.green), (int) this.b.getResources().getDimension(R.dimen.text_size_medium));
                uf3Var2.b(" ", ContextCompat.getColor(this.b, R.color.transparent), (int) this.b.getResources().getDimension(R.dimen.text_size_mini));
                uf3Var2.b(this.e.a(), !ma0.m(jpVar.getPriceColor()) ? ma0.o(jpVar.getPriceColor()) : ContextCompat.getColor(this.b, R.color.green), (int) (this.e.e() ? this.b.getResources().getDimension(R.dimen.text_size_medium) : this.b.getResources().getDimension(R.dimen.text_size_mini)));
            }
            this.bookPrice.setSpannableStringBuilder(uf3Var2.c());
        }
        this.bookRatingBar.setRating(jpVar.getRating());
        this.c.setOnClickListener(new View.OnClickListener() { // from class: vz2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RowViewHolder rowViewHolder = this.a;
                jp jpVar2 = jpVar;
                jo joVar2 = joVar;
                rowViewHolder.getClass();
                String str3 = jpVar2.isAudioBook() ? "Audio" : jpVar2.getHasPhysicalEdition() ? "Text physical" : "Text";
                ArrayList arrayList = new ArrayList();
                Iterator<hy> it = jpVar2.getCategories().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().title);
                }
                t81.t(String.valueOf(jpVar2.getId()), jpVar2.getTitle(), arrayList, jpVar2.getPublisher(), jpVar2.getPrice(), str3, rowViewHolder.d, String.valueOf(rowViewHolder.b.e.d().id));
                rowViewHolder.b.T0(jpVar2, rowViewHolder.bookCover, joVar2);
            }
        });
        this.c.setOnLongClickListener(new View.OnLongClickListener() { // from class: wz2
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                RowViewHolder rowViewHolder = this.a;
                jp jpVar2 = jpVar;
                rowViewHolder.getClass();
                hl hlVar = new hl();
                hlVar.y = rowViewHolder;
                hlVar.y2(ap.l(jpVar2.isAudioBook(), jpVar2.getCoverUri()), ma0.d(jpVar2.getCoverUri()), qk2.p(rowViewHolder.bookCover), false);
                hlVar.show(rowViewHolder.b.getSupportFragmentManager(), "safdfdsad");
                return true;
            }
        });
    }
}

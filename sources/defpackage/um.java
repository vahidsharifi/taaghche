package defpackage;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import defpackage.wm;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.FragmentAudioBookDetailsTopBinding;
import ir.mservices.mybook.databinding.FragmentTextBookDetailsTopBinding;
import ir.mservices.mybook.databinding.ItemBookdetailsErrorBinding;
import ir.mservices.mybook.fragments.bookDetails.viewHolders.BookDetailsCommentViewHolder;
import ir.mservices.mybook.fragments.bookDetails.viewHolders.BookDetailsDesViewHolder;
import ir.mservices.mybook.fragments.bookDetails.viewHolders.BookDetailsHorizontalMetadataViewHolder;
import ir.mservices.mybook.fragments.bookDetails.viewHolders.BookDetailsInsertCommentViewHolder;
import ir.mservices.mybook.fragments.bookDetails.viewHolders.BookDetailsQuoteViewHolder;
import ir.taaghche.generics.base.MservicesActivity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class um extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final MainActivity a;
    public tm b;
    public LayoutInflater c;
    public jp e;
    public wm f;
    public int g;
    public int h;
    public oi3 i;
    public rm0 j;
    public boolean k = false;
    public ArrayList<d> d = new ArrayList<>();

    public class a extends BookDetailsCommentViewHolder {
        public a(MservicesActivity mservicesActivity, View view, oi3 oi3Var) {
            super(mservicesActivity, view, oi3Var);
        }

        @Override // ir.mservices.mybook.fragments.bookDetails.viewHolders.BookDetailsCommentViewHolder
        public final void a(int i) {
            um.this.g += i;
        }
    }

    public class b extends BookDetailsQuoteViewHolder {
        public b(MservicesActivity mservicesActivity, View view, oi3 oi3Var) {
            super(mservicesActivity, view, oi3Var);
        }

        @Override // ir.mservices.mybook.fragments.bookDetails.viewHolders.BookDetailsQuoteViewHolder
        public final void a(int i) {
            um.this.h += i;
        }
    }

    public class c implements wm.a {
        public c() {
        }

        @Override // wm.a
        public final void o() {
            um umVar = um.this;
            umVar.b();
            umVar.d.add(new d(26));
            umVar.notifyDataSetChanged();
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0083  */
        @Override // wm.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void p(defpackage.fo r11) {
            /*
                Method dump skipped, instruction units count: 388
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: um.c.p(fo):void");
        }
    }

    public um(MainActivity mainActivity, jp jpVar) {
        this.c = (LayoutInflater) mainActivity.getSystemService("layout_inflater");
        this.a = mainActivity;
        this.i = mainActivity.a;
        this.j = mainActivity.c;
        this.e = jpVar;
        this.f = new wm(this.i, jpVar.getId(), jpVar.getRefId());
        this.b = new tm(jpVar.getTitle());
        jp jpVarP = ((he0) this.i.c).p(this.e.getId());
        if (jpVarP != null) {
            jpVarP.copyServerObject(this.e);
            this.e = jpVarP;
        } else {
            this.e.clearDbFiles();
        }
        if (this.k) {
            return;
        }
        b();
        this.d.add(new d(25));
    }

    public final void b() {
        this.d.clear();
        if (this.e.isAudioBook()) {
            this.d.add(new d(PsExtractor.AUDIO_STREAM));
        } else {
            this.d.add(new d(191));
        }
    }

    public final void c() {
        if (this.k) {
            return;
        }
        if (wv2.m()) {
            b();
            this.d.add(new d(25));
            this.f.a(new c());
        } else {
            b();
            this.d.add(new d(26));
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.d.get(i).a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        Resources resources;
        int i2;
        String string;
        int i3;
        int size;
        d dVar = this.d.get(i);
        int itemViewType = getItemViewType(i);
        int i4 = 0;
        int i5 = 3;
        int i6 = 2;
        if (itemViewType == 191) {
            final dk3 dk3Var = (dk3) viewHolder;
            jp jpVar = this.e;
            wm wmVar = this.f;
            dk3Var.k = jpVar;
            dk3Var.l = wmVar;
            dk3Var.r.bookDetailsBookCover.y(dk3Var.d.b(jpVar.isAudioBook(), jpVar.getId(), jpVar.getCoverUri()), jpVar.isShowOverlay());
            dk3Var.r.bookDetailsBookCover.setContentDescription(jpVar.getTitle());
            dk3Var.r.bookDetailsBookCover.setOnClickListener(new tq1(dk3Var, i6));
            dk3Var.r.bookDetailsBookCover.getLayoutParams().width = dk3Var.j.getResources().getDimensionPixelSize(R.dimen.width_book_details_cover);
            if (jpVar.getTitle() != null) {
                dk3Var.r.bookDetailsTitle.setText(jpVar.getTitle());
            } else {
                dk3Var.r.bookDetailsTitle.setVisibility(8);
            }
            dk3Var.r.bookDetailsAuthorLinearLayout.removeAllViews();
            for (int i7 = 0; i7 < Math.min(dk3Var.k.getAuthorList().size(), 2); i7++) {
                final bg bgVar = dk3Var.k.getAuthorList().get(i7);
                TextView textViewO = qk2.o(dk3Var.j, bgVar.getFullName());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(dk3Var.j.getResources().getDimensionPixelSize(R.dimen.new_micro_padding), 0, 0, 0);
                textViewO.setLayoutParams(layoutParams);
                textViewO.setTextSize(0, dk3Var.j.getResources().getDimensionPixelSize(R.dimen.text_size_small));
                textViewO.setTextColor(qk3.b().I1(dk3Var.j));
                textViewO.setOnClickListener(new View.OnClickListener() { // from class: ak3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        dk3Var.e(bgVar);
                    }
                });
                dk3Var.r.bookDetailsAuthorLinearLayout.addView(textViewO, 0);
            }
            if (dk3Var.k.getAuthorList().size() > 2) {
                MainActivity mainActivity = dk3Var.j;
                TextView textViewO2 = qk2.o(mainActivity, mainActivity.getString(R.string.more));
                textViewO2.setTextColor(qk3.b().I1(dk3Var.j));
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams2.setMargins(dk3Var.j.getResources().getDimensionPixelSize(R.dimen.new_micro_padding), 0, 0, 0);
                textViewO2.setLayoutParams(layoutParams2);
                textViewO2.setOnClickListener(new x10(dk3Var, 3));
                dk3Var.r.bookDetailsAuthorLinearLayout.addView(textViewO2, 0);
            }
            dk3Var.r.bookDetailsAuthorScroll.post(new my1(dk3Var, 1));
            dk3Var.m = new p62<>(dk3Var.j, dk3Var.c, dk3Var.e, dk3Var.h, dk3Var.r.bookDetailsBuyOriginTextBtn, 1);
            dk3Var.p = new p62<>(dk3Var.j, dk3Var.c, dk3Var.e, dk3Var.h, dk3Var.r.textBookDetailsInfinityDownloadBtnInUserSubscription, 1);
            dk3Var.o = new p62<>(dk3Var.j, dk3Var.c, dk3Var.e, dk3Var.h, dk3Var.r.textBookDetailsDownloadSampleTextBtn, 1);
            dk3Var.n = new p62<>(dk3Var.j, dk3Var.c, dk3Var.e, dk3Var.h, dk3Var.r.textBookDetailsBuyInfinityBtn, 1);
            dk3Var.q = new p62<>(dk3Var.j, dk3Var.c, dk3Var.e, dk3Var.h, dk3Var.r.textBookDetailsInfinityDownloadBtnInUserNotSubscription, 1);
            dk3Var.r.bookDetailsBuyOriginTextBtn.setOnClickListener(new sy(dk3Var, 5));
            dk3Var.r.textBookDetailsInfinityDownloadBtnInUserSubscription.setOnClickListener(new yy(dk3Var, 8));
            dk3Var.r.textBookDetailsDownloadSampleTextBtn.setOnClickListener(new xy(dk3Var, i6));
            dk3Var.r.textBookDetailsBuyInfinityBtn.setOnClickListener(new uq1(dk3Var, 1));
            dk3Var.r.textBookDetailsInfinityDownloadBtnInUserNotSubscription.setOnClickListener(new xo(dk3Var, i5));
            dk3Var.l(jpVar);
            mc mcVarB = qk3.b();
            int originFileTypeOnServer = dk3Var.k.getOriginFileTypeOnServer();
            if (originFileTypeOnServer == 1) {
                dk3Var.r.shareAndRatingBarPanel.divider1.setVisibility(0);
                dk3Var.r.shareAndRatingBarPanel.bookDetailsTypeImage.setVisibility(0);
                dk3Var.r.shareAndRatingBarPanel.bookDetailsDurationPanel.setVisibility(8);
                dk3Var.r.shareAndRatingBarPanel.bookDetailsTypeImage.setImageDrawable(mcVarB.B0(dk3Var.j));
            } else if (originFileTypeOnServer == 3) {
                dk3Var.r.shareAndRatingBarPanel.divider1.setVisibility(0);
                dk3Var.r.shareAndRatingBarPanel.bookDetailsTypeImage.setVisibility(0);
                dk3Var.r.shareAndRatingBarPanel.bookDetailsDurationPanel.setVisibility(8);
                dk3Var.r.shareAndRatingBarPanel.bookDetailsTypeImage.setImageDrawable(mcVarB.D(dk3Var.j));
            } else if (originFileTypeOnServer == 0) {
                dk3Var.r.shareAndRatingBarPanel.divider1.setVisibility(8);
                dk3Var.r.shareAndRatingBarPanel.bookDetailsTypeImage.setVisibility(8);
                dk3Var.r.shareAndRatingBarPanel.bookDetailsDurationPanel.setVisibility(8);
            }
            dk3Var.r.shareAndRatingBarPanel.bookDetailsRatingBar.setRating(dk3Var.k.getRating());
            ir.mservices.presentation.TextView textView = dk3Var.r.shareAndRatingBarPanel.bookDetailsCommentNumber;
            StringBuilder sb = new StringBuilder();
            sb.append(tf3.b(dk3Var.j.getResources().getString(R.string.from_space) + String.format("%d", Integer.valueOf(dk3Var.k.getRatesCounts()[5]))));
            sb.append(dk3Var.j.getResources().getString(R.string.comment));
            textView.setText(sb.toString());
            if (dk3Var.r.correspondingPanel.getChildCount() > 1) {
                LinearLayout linearLayout = dk3Var.r.correspondingPanel;
                linearLayout.removeViews(1, linearLayout.getChildCount() - 1);
            }
            if (dk3Var.k.getCorrespondingBooks() == null || dk3Var.k.getCorrespondingBooks().size() == 0) {
                dk3Var.r.dividerUnderBtns.setVisibility(0);
            } else {
                for (int i8 = 0; i8 < dk3Var.k.getCorrespondingBooks().size(); i8++) {
                    if (i8 == 0) {
                        View view = new View(dk3Var.j);
                        view.setLayoutParams(new LinearLayout.LayoutParams(-1, dk3Var.j.getResources().getDimensionPixelSize(R.dimen.height_divider)));
                        view.setBackgroundColor(qk3.b().u0(dk3Var.j));
                        dk3Var.r.correspondingPanel.addView(view);
                        dk3Var.r.dividerUnderBtns.setVisibility(8);
                    }
                    an anVar = dk3Var.k.getCorrespondingBooks().get(i8);
                    View viewInflate = dk3Var.a.inflate(R.layout.layout_bookdetails_corresponding, (ViewGroup) null, false);
                    ((ir.mservices.presentation.TextView) viewInflate.findViewById(R.id.layout_corresponding_title)).setText(anVar.title);
                    qk2.f(dk3Var.j).n(anVar.icon).B((ImageView) viewInflate.findViewById(R.id.layout_corresponding_image));
                    ((ImageView) viewInflate.findViewById(R.id.leftArrow)).setColorFilter(ContextCompat.getColor(dk3Var.j, R.color.green));
                    viewInflate.setOnClickListener(new zj3(dk3Var, anVar, 0));
                    dk3Var.r.correspondingPanel.addView(viewInflate, new LinearLayout.LayoutParams(-1, qk2.c(65.0f, dk3Var.j)));
                    View view2 = new View(dk3Var.j);
                    view2.setLayoutParams(new LinearLayout.LayoutParams(-1, dk3Var.j.getResources().getDimensionPixelSize(R.dimen.height_divider)));
                    view2.setBackgroundColor(qk3.b().u0(dk3Var.j));
                    dk3Var.r.correspondingPanel.addView(view2);
                }
            }
            if (!ma0.m(dk3Var.k.getSticker())) {
                dk3Var.r.bookDetailsBookCover.setOffLabel(dk3Var.k.getSticker());
                return;
            }
            dk3Var.r.bookDetailsBookCover.s();
        }
        int i9 = 4;
        if (itemViewType == 192) {
            je jeVar = (je) viewHolder;
            jp jpVar2 = this.e;
            wm wmVar2 = this.f;
            jeVar.j = jpVar2;
            jeVar.k = wmVar2;
            jeVar.q.bookDetailsBookCover.y(jeVar.d.b(jpVar2.isAudioBook(), jpVar2.getId(), jpVar2.getCoverUri()), jpVar2.isShowOverlay());
            jeVar.q.bookDetailsBookCover.setContentDescription(jpVar2.getTitle());
            jeVar.q.bookDetailsBookCover.setOnClickListener(new ty(jeVar, 4));
            jeVar.q.bookDetailsAudioMainButton.setIsSample(false);
            jeVar.q.bookDetailsBookCover.setAudioBookCover(true);
            jeVar.q.bookDetailsBookCover.getLayoutParams().width = jeVar.i.getResources().getDimensionPixelSize(R.dimen.width_audio_book_details_cover);
            jeVar.q.bookDetailsBookCover.postDelayed(new ny1(jeVar, 1), 300L);
            if (jpVar2.getTitle() != null) {
                jeVar.q.bookDetailsTitle.setText(jpVar2.getTitle());
            } else {
                jeVar.q.bookDetailsTitle.setVisibility(8);
            }
            jeVar.q.bookDetailsAuthorLinearLayout.removeAllViews();
            for (int i10 = 0; i10 < Math.min(jeVar.j.getAuthorList().size(), 2); i10++) {
                bg bgVar2 = jeVar.j.getAuthorList().get(i10);
                TextView textViewO3 = qk2.o(jeVar.i, bgVar2.getFullName());
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams3.setMargins(jeVar.i.getResources().getDimensionPixelSize(R.dimen.new_micro_padding), 0, 0, 0);
                textViewO3.setLayoutParams(layoutParams3);
                textViewO3.setTextSize(0, jeVar.i.getResources().getDimensionPixelSize(R.dimen.text_size_small));
                textViewO3.setTextColor(qk3.b().I1(jeVar.i));
                textViewO3.setOnClickListener(new ko0(jeVar, bgVar2, 2));
                jeVar.q.bookDetailsAuthorLinearLayout.addView(textViewO3, 0);
            }
            if (jeVar.j.getAuthorList().size() > 2) {
                MainActivity mainActivity2 = jeVar.i;
                TextView textViewO4 = qk2.o(mainActivity2, mainActivity2.getString(R.string.more));
                textViewO4.setTextColor(qk3.b().I1(jeVar.i));
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams4.setMargins(jeVar.i.getResources().getDimensionPixelSize(R.dimen.new_micro_padding), 0, 0, 0);
                textViewO4.setLayoutParams(layoutParams4);
                textViewO4.setOnClickListener(new yy(jeVar, 6));
                jeVar.q.bookDetailsAuthorLinearLayout.addView(textViewO4, 0);
            }
            jeVar.q.bookDetailsAuthorScroll.post(new ud2(jeVar, 5));
            jeVar.e();
            jpVar2.getTitle();
            jeVar.u(jpVar2);
            int originFileTypeOnServer2 = jeVar.j.getOriginFileTypeOnServer();
            if (originFileTypeOnServer2 == 8) {
                jeVar.q.shareAndRatingBarPanel.divider1.setVisibility(0);
                jeVar.q.shareAndRatingBarPanel.bookDetailsDurationPanel.setVisibility(0);
                long totalDuration = jeVar.j.getTotalDuration(false) / 1000;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                int hours = (int) timeUnit.toHours(totalDuration);
                int minutes = (int) (timeUnit.toMinutes(totalDuration) - TimeUnit.HOURS.toMinutes(hours));
                jeVar.q.shareAndRatingBarPanel.durationHourValue.setText(tf3.a(hours));
                jeVar.q.shareAndRatingBarPanel.durationMinuteValue.setText(tf3.a(minutes));
            } else if (originFileTypeOnServer2 == 0) {
                jeVar.q.shareAndRatingBarPanel.divider1.setVisibility(8);
                jeVar.q.shareAndRatingBarPanel.bookDetailsDurationPanel.setVisibility(8);
            }
            jeVar.q.shareAndRatingBarPanel.bookDetailsRatingBar.setRating(jeVar.j.getRating());
            ir.mservices.presentation.TextView textView2 = jeVar.q.shareAndRatingBarPanel.bookDetailsCommentNumber;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tf3.b(jeVar.i.getResources().getString(R.string.from_space) + String.format("%d", Integer.valueOf(jeVar.j.getRatesCounts()[5]))));
            sb2.append(jeVar.i.getResources().getString(R.string.comment));
            textView2.setText(sb2.toString());
            if (jeVar.q.correspondingPanel.getChildCount() > 1) {
                LinearLayout linearLayout2 = jeVar.q.correspondingPanel;
                linearLayout2.removeViews(1, linearLayout2.getChildCount() - 1);
            }
            if (jeVar.j.getCorrespondingBooks() == null || jeVar.j.getCorrespondingBooks().size() == 0) {
                jeVar.q.dividerUnderBtns.setVisibility(0);
            } else {
                for (int i11 = 0; i11 < jeVar.j.getCorrespondingBooks().size(); i11++) {
                    if (i11 == 0) {
                        View view3 = new View(jeVar.i);
                        view3.setLayoutParams(new LinearLayout.LayoutParams(-1, jeVar.i.getResources().getDimensionPixelSize(R.dimen.height_divider)));
                        view3.setBackgroundColor(qk3.b().u0(jeVar.i));
                        jeVar.q.correspondingPanel.addView(view3);
                        jeVar.q.dividerUnderBtns.setVisibility(8);
                    }
                    an anVar2 = jeVar.j.getCorrespondingBooks().get(i11);
                    View viewInflate2 = jeVar.a.inflate(R.layout.layout_bookdetails_corresponding, (ViewGroup) null, false);
                    ((ir.mservices.presentation.TextView) viewInflate2.findViewById(R.id.layout_corresponding_title)).setText(anVar2.title);
                    qk2.f(jeVar.i).n(anVar2.icon).B((ImageView) viewInflate2.findViewById(R.id.layout_corresponding_image));
                    ((ImageView) viewInflate2.findViewById(R.id.leftArrow)).setColorFilter(ContextCompat.getColor(jeVar.i, R.color.green));
                    viewInflate2.setOnClickListener(new mn(jeVar, anVar2, 1));
                    jeVar.q.correspondingPanel.addView(viewInflate2, new LinearLayout.LayoutParams(-1, qk2.c(65.0f, jeVar.i)));
                    View view4 = new View(jeVar.i);
                    view4.setLayoutParams(new LinearLayout.LayoutParams(-1, jeVar.i.getResources().getDimensionPixelSize(R.dimen.height_divider)));
                    view4.setBackgroundColor(qk3.b().u0(jeVar.i));
                    jeVar.q.correspondingPanel.addView(view4);
                }
            }
            if (ma0.m(jeVar.j.getSticker())) {
                jeVar.q.bookDetailsBookCover.s();
                return;
            } else {
                jeVar.q.bookDetailsBookCover.setOffLabel(jeVar.j.getSticker());
                return;
            }
        }
        switch (itemViewType) {
            case 20:
                final BookDetailsDesViewHolder bookDetailsDesViewHolder = (BookDetailsDesViewHolder) viewHolder;
                final jp jpVar3 = this.e;
                final vn vnVar = dVar.b;
                bookDetailsDesViewHolder.getClass();
                if (vnVar != null) {
                    if (ma0.m(vnVar.title)) {
                        bookDetailsDesViewHolder.title.setText(R.string.introduction_book);
                        bookDetailsDesViewHolder.title.setTextColor(qk3.b().A(bookDetailsDesViewHolder.b));
                        bookDetailsDesViewHolder.icon.setVisibility(8);
                    } else {
                        bookDetailsDesViewHolder.title.setText(vnVar.title);
                        bookDetailsDesViewHolder.title.setTextColor(ma0.o(vnVar.color));
                        if (ma0.m(vnVar.icon)) {
                            bookDetailsDesViewHolder.icon.setVisibility(8);
                        } else {
                            bookDetailsDesViewHolder.icon.setVisibility(0);
                        }
                        qk2.f(bookDetailsDesViewHolder.b).n(vnVar.icon).B(bookDetailsDesViewHolder.icon);
                    }
                    if (vnVar.isCollapsed()) {
                        bookDetailsDesViewHolder.descTextView.setMaxLines(5);
                    } else {
                        bookDetailsDesViewHolder.descTextView.setMaxLines(1000);
                    }
                    bookDetailsDesViewHolder.descTextView.setText(vnVar.description);
                    bookDetailsDesViewHolder.descTextView.setContentDescription(vnVar.description);
                    bookDetailsDesViewHolder.descTextView.setOnClickListener(new View.OnClickListener() { // from class: bn
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            BookDetailsDesViewHolder bookDetailsDesViewHolder2 = bookDetailsDesViewHolder;
                            jp jpVar4 = jpVar3;
                            vn vnVar2 = vnVar;
                            int i12 = BookDetailsDesViewHolder.d;
                            bookDetailsDesViewHolder2.getClass();
                            String str = jpVar4.isAudioBook() ? "Audio" : "Text";
                            int id = jpVar4.getId();
                            int i13 = bookDetailsDesViewHolder2.b.e.d().id;
                            xm xmVar = da.e;
                            if (xmVar != null) {
                                xmVar.c("bd_click_desc_more", xmVar.d(id, i13, str));
                            }
                            vnVar2.setExpanded();
                            bookDetailsDesViewHolder2.descTextView.setMaxLines(1000);
                        }
                    });
                    break;
                }
                break;
            case 21:
                BookDetailsHorizontalMetadataViewHolder bookDetailsHorizontalMetadataViewHolder = (BookDetailsHorizontalMetadataViewHolder) viewHolder;
                jp jpVar4 = this.e;
                bookDetailsHorizontalMetadataViewHolder.d = jpVar4;
                ArrayList<on> arrayList = new ArrayList<>();
                if (!jpVar4.hasOwner() && (size = jpVar4.getAudioFileOnServer().size()) != 0 && jpVar4.isAudioBook()) {
                    arrayList.add(new on(null, tf3.b(bookDetailsHorizontalMetadataViewHolder.b.getString(R.string.table_of_content)), "", new SpannableString(tf3.b(String.valueOf(size))), R.drawable.index, true));
                }
                if (jpVar4.getCategoryList() != null && jpVar4.getCategoryList().size() != 0) {
                    ry0 ry0Var = new ry0();
                    for (w61 w61Var : jpVar4.getCategoryList()) {
                        if (w61Var.getType() == i9) {
                            w61Var.setType(1);
                        } else if (w61Var.getType() == 2) {
                            w61Var.setType(i9);
                        }
                        ry0Var.addItem(w61Var.getType(), w61Var.getTagID(), w61Var.getTag());
                        i9 = 4;
                    }
                    arrayList.add(new on(ry0Var, bookDetailsHorizontalMetadataViewHolder.b.getString(R.string.category), ry0Var.list.get(0).tag, ry0Var.list.size() > 1 ? qk2.k(bookDetailsHorizontalMetadataViewHolder.b, tf3.a(ry0Var.list.size() - 1) + bookDetailsHorizontalMetadataViewHolder.b.getResources().getString(R.string.other_category)) : new SpannableString(""), 0, false));
                }
                if (!ma0.m(jpVar4.getRecommendation())) {
                    arrayList.add(new on(null, bookDetailsHorizontalMetadataViewHolder.b.getString(R.string.user_recommended), "", new SpannableString(jpVar4.getRecommendation()), R.drawable.ic_recommended, false));
                }
                if (jpVar4.getPhysicalPrice() > 0) {
                    arrayList.add(new on(null, jpVar4.isAudioBook() ? bookDetailsHorizontalMetadataViewHolder.b.getString(R.string.audio_physical_price) : bookDetailsHorizontalMetadataViewHolder.b.getString(R.string.physical_price), tf3.b(String.format("%,d", Integer.valueOf(jpVar4.getPhysicalPrice()))), new SpannableString(bookDetailsHorizontalMetadataViewHolder.b.getResources().getString(R.string.toman)), 0, false));
                }
                ry0 ry0Var2 = new ry0();
                ry0Var2.addItem(3, jpVar4.getPublisherID(), jpVar4.getPublisher());
                arrayList.add(new on(ry0Var2, bookDetailsHorizontalMetadataViewHolder.b.getString(R.string.publisher), jpVar4.getPublisher(), new SpannableString(""), 0, false));
                if (bookDetailsHorizontalMetadataViewHolder.a() != null) {
                    String string2 = bookDetailsHorizontalMetadataViewHolder.b.getString(R.string.size);
                    String strA = bookDetailsHorizontalMetadataViewHolder.a();
                    MainActivity mainActivity3 = bookDetailsHorizontalMetadataViewHolder.b;
                    long fileSizeOnServer = jpVar4.getFileSizeOnServer(false);
                    Pattern pattern = tf3.a;
                    AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan((int) mainActivity3.getResources().getDimension(R.dimen.text_size_small));
                    if (fileSizeOnServer < 1024) {
                        string = mainActivity3.getResources().getString(R.string.size_byte);
                        i3 = 4;
                    } else {
                        if (fileSizeOnServer < 1048576) {
                            string = mainActivity3.getResources().getString(R.string.size_kilobyte);
                        } else {
                            if (fileSizeOnServer < 1073741824) {
                                string = mainActivity3.getResources().getString(R.string.size_megabyte);
                            } else if (fileSizeOnServer < 1099511627776L) {
                                string = mainActivity3.getResources().getString(R.string.size_gigabyte);
                            } else {
                                string = fileSizeOnServer < 1125899906842624L ? mainActivity3.getResources().getString(R.string.size_terabyte) : mainActivity3.getResources().getString(R.string.size_petabyte);
                            }
                            i3 = 7;
                        }
                        i3 = 8;
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tf3.b(string).replace('.', (char) 1643));
                    spannableStringBuilder.setSpan(absoluteSizeSpan, spannableStringBuilder.length() - i3, spannableStringBuilder.length(), 18);
                    arrayList.add(new on(null, string2, strA, new SpannableString(String.valueOf(spannableStringBuilder)), 0, false));
                }
                if (jpVar4.getNumberOfPages() != 0) {
                    arrayList.add(new on(null, bookDetailsHorizontalMetadataViewHolder.b.getString(R.string.pages_num), tf3.b(String.format("%d", Integer.valueOf(jpVar4.getNumberOfPages()))), new SpannableString(bookDetailsHorizontalMetadataViewHolder.b.getString(R.string.page)), 0, false));
                }
                String strQ = je0.q(jpVar4.getPublishDate(), BookDetailsHorizontalMetadataViewHolder.g, BookDetailsHorizontalMetadataViewHolder.h);
                if (strQ != null) {
                    String string3 = bookDetailsHorizontalMetadataViewHolder.b.getString(R.string.publish_date);
                    String publishDate = jpVar4.getPublishDate();
                    SimpleDateFormat simpleDateFormat = BookDetailsHorizontalMetadataViewHolder.g;
                    SimpleDateFormat simpleDateFormat2 = BookDetailsHorizontalMetadataViewHolder.h;
                    String string4 = bookDetailsHorizontalMetadataViewHolder.b.getString(R.string.publish_date_hejri);
                    String string5 = bookDetailsHorizontalMetadataViewHolder.b.getString(R.string.publish_date_miladi);
                    String strQ2 = je0.q(publishDate, simpleDateFormat, simpleDateFormat2);
                    strQ2.getClass();
                    if (Integer.valueOf(strQ2.substring(0, 2)).intValue() > 14) {
                        string4 = string5;
                    }
                    arrayList.add(new on(null, string3, strQ, new SpannableString(string4), 0, false));
                }
                if (jpVar4.isAudioBook()) {
                    int i12 = jpVar4.isEncrypted() ? R.drawable.ic_encrypted : R.drawable.ic_decrypted;
                    if (jpVar4.isEncrypted()) {
                        resources = bookDetailsHorizontalMetadataViewHolder.b.getResources();
                        i2 = R.string.doesnt_have;
                    } else {
                        resources = bookDetailsHorizontalMetadataViewHolder.b.getResources();
                        i2 = R.string.has;
                    }
                    arrayList.add(new on(null, bookDetailsHorizontalMetadataViewHolder.b.getString(R.string.transfer_ability), "", new SpannableString(resources.getString(i2)), i12, false));
                }
                if (bookDetailsHorizontalMetadataViewHolder.b() != null) {
                    arrayList.add(new on(null, bookDetailsHorizontalMetadataViewHolder.b.getString(R.string.isbn), bookDetailsHorizontalMetadataViewHolder.b(), new SpannableString(""), 0, false));
                }
                nn nnVar = bookDetailsHorizontalMetadataViewHolder.e;
                nnVar.c = arrayList;
                nnVar.b = jpVar4;
                nnVar.notifyDataSetChanged();
                break;
            case 22:
                final BookDetailsInsertCommentViewHolder bookDetailsInsertCommentViewHolder = (BookDetailsInsertCommentViewHolder) viewHolder;
                final jp jpVar5 = this.e;
                bookDetailsInsertCommentViewHolder.d = jpVar5;
                if (wv2.l()) {
                    g1 g1VarD = bookDetailsInsertCommentViewHolder.g.d();
                    if (g1VarD.hasNickname) {
                        bookDetailsInsertCommentViewHolder.username.setText(g1VarD.nickname);
                    } else {
                        bookDetailsInsertCommentViewHolder.username.setText(g1VarD.getUsername());
                    }
                    bookDetailsInsertCommentViewHolder.userImage.r(ma0.m(g1VarD.profileImageUri) ? "" : ap.k(g1VarD.profileImageUri), g1VarD.id, g1VarD.nickname, true, true);
                    bookDetailsInsertCommentViewHolder.username.setVisibility(0);
                    bookDetailsInsertCommentViewHolder.userImage.setVisibility(0);
                    ((FrameLayout.LayoutParams) bookDetailsInsertCommentViewHolder.insertCommentCart.getLayoutParams()).setMargins(0, bookDetailsInsertCommentViewHolder.b.getResources().getDimensionPixelOffset(R.dimen.profile_image_size_half), 0, bookDetailsInsertCommentViewHolder.b.getResources().getDimensionPixelOffset(R.dimen.new_large_padding));
                    bookDetailsInsertCommentViewHolder.insertCommentLoading.setVisibility(0);
                    bookDetailsInsertCommentViewHolder.insertCommentRatingBar.setVisibility(8);
                    bookDetailsInsertCommentViewHolder.sendReport.setVisibility(8);
                    bookDetailsInsertCommentViewHolder.sendCommentLayout.setVisibility(8);
                    bookDetailsInsertCommentViewHolder.userLastComment.setVisibility(8);
                    bookDetailsInsertCommentViewHolder.f.b.J(bookDetailsInsertCommentViewHolder.d.getId(), new gn(bookDetailsInsertCommentViewHolder));
                    bookDetailsInsertCommentViewHolder.userImage.setOnClickListener(new w51(bookDetailsInsertCommentViewHolder, g1VarD, 4));
                    bookDetailsInsertCommentViewHolder.userImage.setOnLongClickListener(new en(bookDetailsInsertCommentViewHolder, g1VarD));
                } else {
                    bookDetailsInsertCommentViewHolder.userLastComment.setVisibility(8);
                    bookDetailsInsertCommentViewHolder.username.setVisibility(8);
                    bookDetailsInsertCommentViewHolder.userImage.setVisibility(8);
                    ((FrameLayout.LayoutParams) bookDetailsInsertCommentViewHolder.insertCommentCart.getLayoutParams()).setMargins(0, 0, 0, bookDetailsInsertCommentViewHolder.b.getResources().getDimensionPixelOffset(R.dimen.new_large_padding));
                }
                bookDetailsInsertCommentViewHolder.insertCommentRatingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() { // from class: dn
                    @Override // android.widget.RatingBar.OnRatingBarChangeListener
                    public final void onRatingChanged(RatingBar ratingBar, float f, boolean z) {
                        BookDetailsInsertCommentViewHolder bookDetailsInsertCommentViewHolder2 = bookDetailsInsertCommentViewHolder;
                        jp jpVar6 = jpVar5;
                        int i13 = BookDetailsInsertCommentViewHolder.h;
                        bookDetailsInsertCommentViewHolder2.getClass();
                        if (z) {
                            fn fnVar = new fn(bookDetailsInsertCommentViewHolder2, f);
                            if (!wv2.l()) {
                                bookDetailsInsertCommentViewHolder2.b.w(fnVar);
                                return;
                            }
                            String str = jpVar6.isAudioBook() ? "Audio" : "Text";
                            int id = jpVar6.getId();
                            int i14 = bookDetailsInsertCommentViewHolder2.g.d().id;
                            boolean zN = t81.n(jpVar6, wv2.l(), bookDetailsInsertCommentViewHolder2.b.g.e());
                            xm xmVar = da.e;
                            if (xmVar != null) {
                                Bundle bundleD = xmVar.d(id, i14, str);
                                bundleD.putBoolean("is_user_owned", zN);
                                xmVar.c("bd_click_star", bundleD);
                            }
                            bookDetailsInsertCommentViewHolder2.b(f);
                        }
                    }
                });
                break;
            case 23:
                BookDetailsCommentViewHolder bookDetailsCommentViewHolder = (BookDetailsCommentViewHolder) viewHolder;
                jp jpVar6 = this.e;
                int i13 = dVar.g;
                ArrayList<b60> arrayList2 = dVar.d;
                tu1 tu1Var = new tu1(this, dVar, 3);
                bookDetailsCommentViewHolder.e = jpVar6;
                if (arrayList2 != null && arrayList2.size() != 0) {
                    zm zmVar = bookDetailsCommentViewHolder.f;
                    zmVar.b = arrayList2;
                    zmVar.c = tu1Var;
                    zmVar.notifyDataSetChanged();
                    ir.mservices.presentation.TextView textView3 = bookDetailsCommentViewHolder.moreComments;
                    MservicesActivity mservicesActivity = bookDetailsCommentViewHolder.b;
                    textView3.setTextNormally(qk2.m(mservicesActivity, mservicesActivity.getResources().getString(R.string.more), tf3.a(i13), bookDetailsCommentViewHolder.b.getResources().getDimensionPixelSize(R.dimen.text_size_micro)));
                    if (arrayList2.isEmpty() || jpVar6 == null) {
                        bookDetailsCommentViewHolder.moreComments.setVisibility(8);
                    } else {
                        bookDetailsCommentViewHolder.moreComments.setOnClickListener(new mn(bookDetailsCommentViewHolder, jpVar6, i6));
                        bookDetailsCommentViewHolder.moreComments.setVisibility(0);
                    }
                }
                ((LinearLayoutManager) bookDetailsCommentViewHolder.comment_recycler_view.getLayoutManager()).scrollToPositionWithOffset(0, this.g);
                break;
            case 24:
                BookDetailsQuoteViewHolder bookDetailsQuoteViewHolder = (BookDetailsQuoteViewHolder) viewHolder;
                jp jpVar7 = this.e;
                ArrayList<eo2> arrayList3 = dVar.e;
                int i14 = dVar.f;
                su1 su1Var = new su1(this, dVar, 4);
                bookDetailsQuoteViewHolder.d = jpVar7;
                if (arrayList3 != null && arrayList3.size() != 0) {
                    sn snVar = bookDetailsQuoteViewHolder.e;
                    boolean zIsAudioBook = jpVar7.isAudioBook();
                    snVar.b = arrayList3;
                    snVar.f = zIsAudioBook;
                    snVar.d = su1Var;
                    bookDetailsQuoteViewHolder.e.notifyDataSetChanged();
                    ir.mservices.presentation.TextView textView4 = bookDetailsQuoteViewHolder.moreQuotes;
                    MservicesActivity mservicesActivity2 = bookDetailsQuoteViewHolder.b;
                    textView4.setTextNormally(qk2.m(mservicesActivity2, mservicesActivity2.getResources().getString(R.string.more), tf3.a(i14), bookDetailsQuoteViewHolder.b.getResources().getDimensionPixelSize(R.dimen.text_size_micro)));
                    bookDetailsQuoteViewHolder.moreQuotes.setOnClickListener(new pn(bookDetailsQuoteViewHolder, jpVar7, i4));
                }
                ((LinearLayoutManager) bookDetailsQuoteViewHolder.quote_recycler_view.getLayoutManager()).scrollToPositionWithOffset(0, this.h);
                break;
            case 25:
            case 26:
                break;
            default:
                try {
                    this.b.r(((un) viewHolder).b, i, itemViewType, dVar.c, null, null, null);
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i == 191) {
            return new dk3(this.a, FragmentTextBookDetailsTopBinding.inflate(this.c));
        }
        if (i == 192) {
            return new je(this.a, FragmentAudioBookDetailsTopBinding.inflate(this.c));
        }
        switch (i) {
            case 20:
                return new BookDetailsDesViewHolder(this.a, this.c.inflate(R.layout.layout_bookdetails_des, viewGroup, false));
            case 21:
                return new BookDetailsHorizontalMetadataViewHolder(this.a, this.c.inflate(R.layout.fragment_book_details_horisontal_metadata, viewGroup, false));
            case 22:
                return new BookDetailsInsertCommentViewHolder(this.a, this.c.inflate(R.layout.layout_insert_comment, viewGroup, false));
            case 23:
                return new a(this.a, this.c.inflate(R.layout.layout_comments, viewGroup, false), this.i);
            case 24:
                return new b(this.a, this.c.inflate(R.layout.layout_quotes, viewGroup, false), this.i);
            case 25:
                return new ln(this.c.inflate(R.layout.row_loading_small_dark, viewGroup, false));
            case 26:
                ItemBookdetailsErrorBinding itemBookdetailsErrorBindingInflate = ItemBookdetailsErrorBinding.inflate(this.c, viewGroup, false);
                itemBookdetailsErrorBindingInflate.image.setOnClickListener(new kg3(this, 4));
                return new cn(itemBookdetailsErrorBindingInflate);
            default:
                return new un(this.b.s(viewGroup, i));
        }
    }

    public class d {
        public int a;
        public vn b;
        public vt1 c;
        public ArrayList<b60> d;
        public ArrayList<eo2> e;
        public int f;
        public int g;

        public d(int i) {
            this.a = i;
        }

        public d(vt1 vt1Var) {
            iq iqVar = vt1Var.c;
            if (iqVar != null) {
                this.a = iqVar.listType;
            } else if (vt1Var.b != null) {
                this.a = 7;
            }
            this.c = vt1Var;
        }

        public d(ArrayList<b60> arrayList, int i) {
            this.a = 23;
            this.d = arrayList;
            this.g = i;
        }

        public d(um umVar, int i, ArrayList<eo2> arrayList, int i2) {
            this.a = 24;
            this.e = arrayList;
            this.f = i2;
        }

        public d(vn vnVar) {
            this.a = 20;
            this.b = vnVar;
        }
    }
}

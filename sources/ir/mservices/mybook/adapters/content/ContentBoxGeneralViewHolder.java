package ir.mservices.mybook.adapters.content;

import android.view.View;
import android.widget.ImageView;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.ap;
import defpackage.eu3;
import defpackage.f8;
import defpackage.jp;
import defpackage.mc;
import defpackage.qk2;
import defpackage.qk3;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.MyEllipsizeTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ContentBoxGeneralViewHolder extends eu3 {
    public MainActivity b;

    @Optional
    @InjectView(R.id.generalContentBookPanel)
    public View bookPanel;
    public View c;

    @Optional
    @InjectView(R.id.generalContentCallToActionPanel)
    public TextView callToActionPanel;

    @Optional
    @InjectView(R.id.generalContentCircleImage)
    public ImageView circleImage;
    public a d;

    @Optional
    @InjectView(R.id.generalContentDes)
    public MyEllipsizeTextView des;
    public a e;
    public a f;
    public a g;
    public a h;

    @Optional
    @InjectView(R.id.generalContentSquareImage)
    public ImageView squareImage;

    @Optional
    @InjectView(R.id.generalContentTitle)
    public TextView title;

    public class a implements f8 {
        public BookCoverImageView a;
        public BookCoverImageView b;

        public a(BookCoverImageView bookCoverImageView) {
            this.b = bookCoverImageView;
            this.a = bookCoverImageView;
            bookCoverImageView.setElevation(qk2.c(6.0f, ContentBoxGeneralViewHolder.this.b));
        }

        public static void a(a aVar, jp jpVar) {
            StringBuilder sb;
            String str;
            aVar.b.setAudioBookCover(jpVar.isAudioBook());
            aVar.b.z(ap.l(jpVar.isAudioBook(), jpVar.getCoverUri()), jpVar.isShowOverlay());
            BookCoverImageView bookCoverImageView = aVar.b;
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
            aVar.b.setOnClickListener(new ir.mservices.mybook.adapters.content.a(aVar, jpVar));
            aVar.b.setClickable(false);
            aVar.b.setOnLongClickListener(new b(aVar, jpVar));
        }

        @Override // defpackage.f8
        public final void J0() {
            this.b.setVisibility(0);
        }

        @Override // defpackage.f8
        public final void a0() {
            this.b.setVisibility(4);
        }
    }

    public ContentBoxGeneralViewHolder(MainActivity mainActivity, View view) {
        this.b = mainActivity;
        this.c = view;
        ButterKnife.inject(this, view);
        mc mcVarB = qk3.b();
        this.title.setTextColor(mcVarB.A(this.b));
        this.des.setTextColor(mcVarB.S(this.b));
        this.callToActionPanel.setBackground(mcVarB.N0(this.b));
        this.callToActionPanel.setTextColor(mcVarB.A(this.b));
        this.c.setClickable(true);
        this.d = new a((BookCoverImageView) view.findViewById(R.id.generalContentBook1));
        this.e = new a((BookCoverImageView) view.findViewById(R.id.generalContentBook2));
        this.f = new a((BookCoverImageView) view.findViewById(R.id.generalContentBook3));
        this.g = new a((BookCoverImageView) view.findViewById(R.id.generalContentBook4));
        this.h = new a((BookCoverImageView) view.findViewById(R.id.generalContentBook5));
        this.d.a.getLayoutParams().width = ap.j();
        this.e.a.getLayoutParams().width = ap.j();
        this.f.a.getLayoutParams().width = ap.j();
        this.g.a.getLayoutParams().width = ap.j();
        this.h.a.getLayoutParams().width = ap.j();
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.c;
    }
}

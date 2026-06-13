package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class ch0 implements hq0 {
    public View a;
    public ImageView b;
    public TextView c;
    public TextView d;

    @Override // defpackage.hq0
    public final void a(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_library_empty, (ViewGroup) null, false);
        this.a = viewInflate;
        viewInflate.setBackgroundColor(qk3.b().S1(context));
        this.b = (ImageView) this.a.findViewById(R.id.imgNoBooks);
        this.c = (TextView) this.a.findViewById(R.id.title);
        this.d = (TextView) this.a.findViewById(R.id.subTitle);
        c(context);
    }

    @Override // defpackage.hq0
    public final void b(Context context, mc mcVar) {
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setImageResource(mcVar.P0());
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(mcVar.Q1(context));
            this.d.setTextColor(mcVar.S(context));
        }
    }

    public void c(Context context) {
        this.c.setText(context.getString(R.string.empty_book));
        this.d.setText(context.getString(R.string.refer_free_book));
    }

    @Override // defpackage.hq0
    public final View getView() {
        return this.a;
    }
}

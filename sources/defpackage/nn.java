package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.TextView;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.generics.base.d;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class nn extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final MainActivity a;
    public jp b;
    public ArrayList<on> c;

    public class a extends RecyclerView.ViewHolder implements View.OnClickListener {
        public final TextView a;
        public final TextView b;
        public final ImageView c;
        public on d;

        public a(@NonNull View view) {
            super(view);
            TextView textView = (TextView) view.findViewById(R.id.panelTitle);
            this.a = textView;
            TextView textView2 = (TextView) view.findViewById(R.id.panelBottomText);
            this.b = textView2;
            ImageView imageView = (ImageView) view.findViewById(R.id.panelImage);
            this.c = imageView;
            view.setOnClickListener(this);
            view.getLayoutParams().width = ap.b();
            mc mcVarB = qk3.b();
            textView.setTextColor(mcVarB.I1(nn.this.a));
            textView2.setTextColor(mcVarB.A(nn.this.a));
            imageView.setColorFilter(mcVarB.A(nn.this.a));
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            nn.b(nn.this, this.d);
        }
    }

    public class b extends RecyclerView.ViewHolder implements View.OnClickListener {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public on d;

        public b(@NonNull View view) {
            super(view);
            TextView textView = (TextView) view.findViewById(R.id.panelTitle);
            this.a = textView;
            TextView textView2 = (TextView) view.findViewById(R.id.panelCenterText);
            this.c = textView2;
            TextView textView3 = (TextView) view.findViewById(R.id.panelBottomText);
            this.b = textView3;
            view.setOnClickListener(this);
            view.getLayoutParams().width = ap.b();
            mc mcVarB = qk3.b();
            textView.setTextColor(mcVarB.I1(nn.this.a));
            textView2.setTextColor(mcVarB.A(nn.this.a));
            textView3.setTextColor(mcVarB.A(nn.this.a));
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            nn.b(nn.this, this.d);
        }
    }

    public nn(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    public static void b(nn nnVar, on onVar) {
        ArrayList<qy0> arrayList;
        nnVar.getClass();
        if (onVar.f) {
            nnVar.a.i.d(new fb3(nnVar.b));
            return;
        }
        ry0 ry0Var = onVar.a;
        if (ry0Var == null || (arrayList = ry0Var.list) == null || arrayList.size() == 0) {
            return;
        }
        int i = 0;
        if (onVar.a.list.size() == 1) {
            nnVar.c(onVar.a.list.get(0));
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < onVar.a.list.size(); i2++) {
            qy0 qy0Var = onVar.a.list.get(i2);
            arrayList2.add(new d.e(qy0Var.tag, new mn(nnVar, qy0Var, i)));
        }
        nnVar.a.P(arrayList2);
    }

    public final void c(qy0 qy0Var) {
        String str;
        int i = qy0Var.type;
        if (i == 1) {
            str = this.b.isAudioBook() ? "Audio" : "Text";
            int id = this.b.getId();
            int i2 = this.a.e.d().id;
            xm xmVar = da.e;
            if (xmVar != null) {
                Bundle bundleD = xmVar.d(id, i2, str);
                bundleD.putString("tag_type", jp.COL_CATEGORIES);
                xmVar.c("bd_click_tags", bundleD);
            }
        } else if (i == 3) {
            str = this.b.isAudioBook() ? "Audio" : "Text";
            int id2 = this.b.getId();
            int i3 = this.a.e.d().id;
            xm xmVar2 = da.e;
            if (xmVar2 != null) {
                Bundle bundleD2 = xmVar2.d(id2, i3, str);
                bundleD2.putString("tag_type", jp.COL_PUBLISHER);
                xmVar2.c("bd_click_tags", bundleD2);
            }
        }
        this.a.a1(new ry0(qy0Var), 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList<on> arrayList = this.c;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        ArrayList<on> arrayList = this.c;
        if (arrayList == null || arrayList.size() <= i || this.c.get(i).e == 0) {
            return 1;
        }
        return this.c.get(i).f ? 3 : 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        if (getItemViewType(i) != 1) {
            a aVar = (a) viewHolder;
            on onVar = this.c.get(i);
            aVar.d = onVar;
            aVar.a.setText(onVar.b);
            aVar.b.setText(onVar.d);
            aVar.c.setImageResource(onVar.e);
            return;
        }
        b bVar = (b) viewHolder;
        on onVar2 = this.c.get(i);
        bVar.d = onVar2;
        bVar.a.setText(onVar2.b);
        bVar.b.setText(onVar2.d);
        bVar.c.setText(onVar2.c);
        if (onVar2.d.length() == 0) {
            bVar.b.setVisibility(8);
            bVar.c.setMaxLines(2);
        } else {
            bVar.b.setVisibility(0);
            bVar.c.setMaxLines(1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return i != 1 ? i != 3 ? new a(LayoutInflater.from(this.a).inflate(R.layout.item_panel_with_image, viewGroup, false)) : new a(LayoutInflater.from(this.a).inflate(R.layout.item_panel_audio_toc, viewGroup, false)) : new b(LayoutInflater.from(this.a).inflate(R.layout.item_panel_simple, viewGroup, false));
    }
}

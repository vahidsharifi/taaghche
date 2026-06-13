package com.google.android.material.datepicker;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends RecyclerView.OnScrollListener {
    public final /* synthetic */ g a;
    public final /* synthetic */ MaterialButton b;
    public final /* synthetic */ b c;

    public c(b bVar, g gVar, MaterialButton materialButton) {
        this.c = bVar;
        this.a = gVar;
        this.b = materialButton;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
        if (i == 0) {
            recyclerView.announceForAccessibility(this.b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
        int iFindFirstVisibleItemPosition = i < 0 ? this.c.v2().findFirstVisibleItemPosition() : this.c.v2().findLastVisibleItemPosition();
        this.c.e = this.a.b(iFindFirstVisibleItemPosition);
        MaterialButton materialButton = this.b;
        g gVar = this.a;
        materialButton.setText(gVar.b(iFindFirstVisibleItemPosition).h(gVar.a));
    }
}

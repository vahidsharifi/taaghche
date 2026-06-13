package com.radaee.annotui;

import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import com.radaee.pdf.Page;
import com.radaee.util.ComboList;
import com.radaee.viewlib.R;

/* JADX INFO: loaded from: classes2.dex */
public class UIAnnotPopCombo extends UIAnnotPop {
    private ComboList m_combo;
    private int m_combo_item;

    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            UIAnnotPopCombo.this.m_combo_item = i;
            UIAnnotPopCombo.this.dismiss();
        }
    }

    public UIAnnotPopCombo(View view) {
        super(LayoutInflater.from(view.getContext()).inflate(R.layout.pop_combo, (ViewGroup) null));
        this.m_combo = (ComboList) findView(R.id.annot_combo);
    }

    public int getSelItem() {
        return this.m_combo_item;
    }

    public void update(Page.Annotation annotation, float[] fArr) {
        int iGetComboItemCount = annotation.GetComboItemCount();
        String[] strArr = new String[iGetComboItemCount];
        for (int i = 0; i < iGetComboItemCount; i++) {
            strArr[i] = annotation.GetComboItem(i);
        }
        setFocusable(true);
        setTouchable(true);
        setBackgroundDrawable(new ColorDrawable(0));
        setWidth((int) (fArr[2] - fArr[0]));
        if (((fArr[3] - fArr[1]) - 4.0f) * iGetComboItemCount > 250.0f) {
            setHeight(250);
        } else {
            setHeight(((int) ((fArr[3] - fArr[1]) - 4.0f)) * iGetComboItemCount);
        }
        this.m_combo.set_opts(strArr);
        this.m_combo_item = -1;
        this.m_combo.setOnItemClickListener(new a());
    }
}

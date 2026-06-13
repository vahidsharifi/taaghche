package com.radaee.util;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.radaee.pdf.Document;
import com.radaee.viewlib.R;

/* JADX INFO: loaded from: classes2.dex */
public class OutlineListAdt implements ListAdapter {
    private Context m_ctx;
    private b m_cur;
    private Document m_doc;
    private outline_ui_item[] m_items;
    private DataSetObserver m_obs = null;

    public class b {
        public b a;
        public Document.Outline b;
    }

    public OutlineListAdt(Context context) {
        this.m_ctx = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refresh() {
        this.m_items = null;
        b bVar = this.m_cur;
        int i = 0;
        if (bVar == null) {
            int i2 = 0;
            for (Document.Outline outlineGetOutlines = this.m_doc.GetOutlines(); outlineGetOutlines != null; outlineGetOutlines = outlineGetOutlines.GetNext()) {
                i2++;
            }
            if (i2 > 0) {
                this.m_items = new outline_ui_item[i2];
                for (Document.Outline outlineGetOutlines2 = this.m_doc.GetOutlines(); outlineGetOutlines2 != null; outlineGetOutlines2 = outlineGetOutlines2.GetNext()) {
                    this.m_items[i] = new outline_ui_item(this.m_ctx, outlineGetOutlines2);
                    i++;
                }
            }
        } else {
            int i3 = 1;
            for (Document.Outline outlineGetChild = bVar.b.GetChild(); outlineGetChild != null; outlineGetChild = outlineGetChild.GetNext()) {
                i3++;
            }
            outline_ui_item[] outline_ui_itemVarArr = new outline_ui_item[i3];
            this.m_items = outline_ui_itemVarArr;
            outline_ui_itemVarArr[0] = new outline_ui_item(this.m_ctx, 0, "<parent>");
            int i4 = 1;
            for (Document.Outline outlineGetChild2 = this.m_cur.b.GetChild(); outlineGetChild2 != null; outlineGetChild2 = outlineGetChild2.GetNext()) {
                this.m_items[i4] = new outline_ui_item(this.m_ctx, outlineGetChild2);
                i4++;
            }
        }
        DataSetObserver dataSetObserver = this.m_obs;
        if (dataSetObserver != null) {
            dataSetObserver.onChanged();
        }
    }

    @Override // android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return true;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        outline_ui_item[] outline_ui_itemVarArr = this.m_items;
        if (outline_ui_itemVarArr == null) {
            return 0;
        }
        return outline_ui_itemVarArr.length;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.m_items[i];
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        return this.m_items[i].m_layout;
    }

    @Override // android.widget.Adapter
    public int getViewTypeCount() {
        return 1;
    }

    @Override // android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.Adapter
    public boolean isEmpty() {
        outline_ui_item[] outline_ui_itemVarArr = this.m_items;
        return outline_ui_itemVarArr == null || outline_ui_itemVarArr.length <= 0;
    }

    @Override // android.widget.ListAdapter
    public boolean isEnabled(int i) {
        return true;
    }

    @Override // android.widget.Adapter
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        this.m_obs = dataSetObserver;
    }

    public void set_outlines(Document document) {
        this.m_doc = document;
        this.m_cur = null;
        refresh();
    }

    @Override // android.widget.Adapter
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.m_obs = null;
    }

    public class outline_ui_item implements View.OnClickListener {
        private ImageView btn_goto;
        private RelativeLayout m_layout;
        private Document.Outline m_outline;
        private int m_type;
        private TextView txt_name;

        public int GetPageNO() {
            Document.Outline outline = this.m_outline;
            if (outline != null) {
                return outline.GetDest();
            }
            return -1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == this.btn_goto) {
                OutlineListAdt outlineListAdt = OutlineListAdt.this;
                b bVar = new b();
                bVar.b = this.m_outline;
                bVar.a = outlineListAdt.m_cur;
                OutlineListAdt.this.m_cur = bVar;
                OutlineListAdt.this.refresh();
                return;
            }
            if (view != this.m_layout || OutlineListAdt.this.m_cur == null) {
                return;
            }
            OutlineListAdt outlineListAdt2 = OutlineListAdt.this;
            outlineListAdt2.m_cur = outlineListAdt2.m_cur.a;
            OutlineListAdt.this.refresh();
        }

        private outline_ui_item(Context context, Document.Outline outline) {
            this.m_type = 1;
            this.m_outline = outline;
            RelativeLayout relativeLayout = (RelativeLayout) LayoutInflater.from(context).inflate(R.layout.item_outline, (ViewGroup) null);
            this.m_layout = relativeLayout;
            TextView textView = (TextView) relativeLayout.findViewById(R.id.txt_name);
            this.txt_name = textView;
            textView.setText(outline.GetTitle());
            this.btn_goto = (ImageView) this.m_layout.findViewById(R.id.btn_goto);
            if (outline.GetChild() != null) {
                this.btn_goto.setVisibility(0);
                this.btn_goto.setOnClickListener(this);
            } else {
                this.btn_goto.setVisibility(4);
            }
        }

        private outline_ui_item(Context context, int i, String str) {
            this.m_type = i == 1 ? 0 : i;
            this.m_outline = null;
            RelativeLayout relativeLayout = (RelativeLayout) LayoutInflater.from(context).inflate(R.layout.item_outline, (ViewGroup) null);
            this.m_layout = relativeLayout;
            TextView textView = (TextView) relativeLayout.findViewById(R.id.txt_name);
            this.txt_name = textView;
            textView.setText(str);
            ImageView imageView = (ImageView) this.m_layout.findViewById(R.id.btn_goto);
            this.btn_goto = imageView;
            imageView.setVisibility(4);
            this.m_layout.setOnClickListener(this);
        }
    }
}

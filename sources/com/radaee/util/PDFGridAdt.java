package com.radaee.util;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.io.File;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class PDFGridAdt extends BaseAdapter {
    public static int clr_back = -3355444;
    public static int clr_text = -16777148;
    private Context m_context;
    private Handler m_hand_ui = new a();
    private Vector<SnatchItem> m_items = new Vector<>();
    private PDFGridThread m_thread;

    public class SnatchItem {
        public PDFGridItem m_item;
        public String m_name;
        public String m_path;

        public SnatchItem() {
        }
    }

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ((PDFGridItem) message.obj).page_set();
            PDFGridAdt.this.notifyDataSetChanged();
            super.handleMessage(message);
        }
    }

    public PDFGridAdt(Context context) {
        this.m_context = context;
        PDFGridThread pDFGridThread = new PDFGridThread(this.m_hand_ui);
        this.m_thread = pDFGridThread;
        pDFGridThread.start();
    }

    private void insert_item(SnatchItem snatchItem) {
        int i;
        int size = this.m_items.size() - 1;
        int i2 = 0;
        if (snatchItem.m_item.is_dir()) {
            while (i2 <= size) {
                i = (i2 + size) >> 1;
                SnatchItem snatchItem2 = this.m_items.get(i);
                if (snatchItem2.m_item.is_dir()) {
                    int iCompareToIgnoreCase = snatchItem.m_name.compareToIgnoreCase(snatchItem2.m_name);
                    if (iCompareToIgnoreCase == 0) {
                        i2 = i;
                        break;
                    } else if (iCompareToIgnoreCase > 0) {
                        i2 = i + 1;
                    }
                }
                size = i - 1;
            }
        } else {
            while (i2 <= size) {
                i = (i2 + size) >> 1;
                SnatchItem snatchItem3 = this.m_items.get(i);
                if (!snatchItem3.m_item.is_dir()) {
                    int iCompareToIgnoreCase2 = snatchItem.m_name.compareToIgnoreCase(snatchItem3.m_name);
                    if (iCompareToIgnoreCase2 == 0) {
                        i2 = i;
                        break;
                    } else if (iCompareToIgnoreCase2 <= 0) {
                        size = i - 1;
                    }
                }
                i2 = i + 1;
            }
        }
        this.m_items.insertElementAt(snatchItem, i2);
    }

    public void destroy() {
        int size = this.m_items.size();
        for (int i = 0; i < size; i++) {
            this.m_items.get(i).m_item.page_destroy();
        }
        this.m_thread.destroy();
        this.m_items.clear();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.m_items.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.m_items.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        return this.m_items.get(i).m_item;
    }

    public void set_dir(File file, boolean z) {
        int size = this.m_items.size();
        for (int i = 0; i < size; i++) {
            this.m_items.get(i).m_item.page_destroy();
        }
        this.m_items.clear();
        SnatchItem snatchItem = new SnatchItem();
        snatchItem.m_name = ".";
        snatchItem.m_path = null;
        PDFGridItem pDFGridItem = new PDFGridItem(this.m_context, null);
        snatchItem.m_item = pDFGridItem;
        pDFGridItem.set_dir(snatchItem.m_name, snatchItem.m_path);
        insert_item(snatchItem);
        if (z) {
            SnatchItem snatchItem2 = new SnatchItem();
            snatchItem2.m_name = "..";
            snatchItem2.m_path = null;
            PDFGridItem pDFGridItem2 = new PDFGridItem(this.m_context, null);
            snatchItem2.m_item = pDFGridItem2;
            pDFGridItem2.set_dir(snatchItem2.m_name, snatchItem2.m_path);
            insert_item(snatchItem2);
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            notifyDataSetChanged();
            return;
        }
        int length = fileArrListFiles.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (!fileArrListFiles[i2].isHidden()) {
                if (fileArrListFiles[i2].isFile()) {
                    String name = fileArrListFiles[i2].getName();
                    if (name.length() > 4 && name.substring(name.length() - 4).compareToIgnoreCase(".pdf") == 0) {
                        SnatchItem snatchItem3 = new SnatchItem();
                        snatchItem3.m_name = fileArrListFiles[i2].getName();
                        snatchItem3.m_path = fileArrListFiles[i2].getPath();
                        PDFGridItem pDFGridItem3 = new PDFGridItem(this.m_context, null);
                        snatchItem3.m_item = pDFGridItem3;
                        pDFGridItem3.set_file(this.m_thread, snatchItem3.m_name, snatchItem3.m_path);
                        insert_item(snatchItem3);
                    }
                }
                if (fileArrListFiles[i2].isDirectory()) {
                    SnatchItem snatchItem4 = new SnatchItem();
                    snatchItem4.m_name = fileArrListFiles[i2].getName();
                    snatchItem4.m_path = fileArrListFiles[i2].getPath();
                    PDFGridItem pDFGridItem4 = new PDFGridItem(this.m_context, null);
                    snatchItem4.m_item = pDFGridItem4;
                    pDFGridItem4.set_dir(snatchItem4.m_name, snatchItem4.m_path);
                    insert_item(snatchItem4);
                }
            }
        }
        notifyDataSetChanged();
    }
}

package com.radaee.util;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.widget.GridView;
import android.widget.ListAdapter;
import defpackage.th3;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class PDFGridView extends GridView {
    private PDFGridAdt m_adt;
    private String m_cur;
    private String m_root;

    public PDFGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m_adt = new PDFGridAdt(context);
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        if (displayMetrics.widthPixels > displayMetrics.heightPixels) {
            setNumColumns(5);
        } else {
            setNumColumns(3);
        }
        setBackgroundColor(-12303292);
        setAdapter((ListAdapter) this.m_adt);
    }

    public void PDFGotoSubdir(String str) {
        String strA = this.m_cur;
        if (str != ".") {
            if (str == "..") {
                int iLastIndexOf = strA.lastIndexOf(47);
                if (iLastIndexOf < 0) {
                    return;
                } else {
                    strA = strA.substring(0, iLastIndexOf);
                }
            } else {
                strA = th3.a(th3.a(strA, "/"), str);
            }
        }
        File file = new File(strA);
        if (file.exists() && file.isDirectory()) {
            this.m_adt.notifyDataSetInvalidated();
            this.m_cur = strA;
            this.m_adt.set_dir(file, strA.compareTo(this.m_root) != 0);
        }
    }

    public void PDFSetRootPath(String str) {
        this.m_root = str;
        this.m_cur = str;
        File file = new File(this.m_cur);
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 && height <= 0) {
            DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
            if (displayMetrics.widthPixels > displayMetrics.heightPixels) {
                setNumColumns(5);
            } else {
                setNumColumns(3);
            }
        } else if (width > height) {
            setNumColumns(5);
        } else {
            setNumColumns(3);
        }
        if (file.exists() && file.isDirectory()) {
            this.m_adt.set_dir(file, false);
        }
    }

    public void close() {
        PDFGridAdt pDFGridAdt = this.m_adt;
        if (pDFGridAdt != null) {
            pDFGridAdt.destroy();
            this.m_adt = null;
        }
    }

    public void finalize() throws Throwable {
        close();
        super.finalize();
    }

    public String getPath() {
        return this.m_cur;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = configuration.orientation;
        if (i == 1) {
            setNumColumns(3);
        } else if (i == 2) {
            setNumColumns(5);
        }
    }
}

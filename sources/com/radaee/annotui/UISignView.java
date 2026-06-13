package com.radaee.annotui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.radaee.pdf.Document;
import com.radaee.pdf.Matrix;
import com.radaee.pdf.Page;
import com.radaee.pdf.PageContent;

/* JADX INFO: loaded from: classes2.dex */
public class UISignView extends View {
    private Paint m_paint;
    private Paint m_paint_border;
    private Path m_path_a;
    private com.radaee.pdf.Path m_path_r;

    public UISignView(Context context) {
        super(context);
        init();
    }

    private void init() {
        this.m_path_r = new com.radaee.pdf.Path();
        this.m_path_a = new Path();
        Paint paint = new Paint();
        this.m_paint = paint;
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.m_paint.setStyle(Paint.Style.STROKE);
        this.m_paint.setStrokeWidth(2.0f);
        this.m_paint.setStrokeJoin(Paint.Join.ROUND);
        this.m_paint.setStrokeCap(Paint.Cap.ROUND);
        Paint paint2 = new Paint();
        this.m_paint_border = paint2;
        paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.m_paint_border.setStyle(Paint.Style.STROKE);
        this.m_paint_border.setStrokeWidth(1.0f);
    }

    public Bitmap SignGetBmp() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public com.radaee.pdf.Path SignGetPath() {
        return this.m_path_r;
    }

    public Document.DocForm SignMakeForm(Document document, Page.Annotation annotation) {
        if (this.m_path_a.isEmpty()) {
            return null;
        }
        Document.DocForm docFormNewForm = document.NewForm();
        PageContent pageContent = new PageContent();
        int width = getWidth();
        int height = getHeight();
        pageContent.Create();
        pageContent.GSSave();
        float f = height;
        Matrix matrix = new Matrix(1.0f, -1.0f, 0.0f, f);
        pageContent.GSSetMatrix(matrix);
        matrix.Destroy();
        pageContent.SetStrokeCap(1);
        pageContent.SetStrokeJoin(1);
        pageContent.SetStrokeWidth(this.m_paint.getStrokeWidth());
        pageContent.SetStrokeColor(this.m_paint.getColor());
        pageContent.StrokePath(this.m_path_r);
        pageContent.GSRestore();
        docFormNewForm.SetContent(pageContent, 0.0f, 0.0f, width, f);
        pageContent.Destroy();
        return docFormNewForm;
    }

    public void SignSetParameter(int i, float f) {
        Paint paint = new Paint();
        this.m_paint = paint;
        paint.setColor(i);
        this.m_paint.setStyle(Paint.Style.STROKE);
        this.m_paint.setStrokeWidth(f);
        this.m_paint.setStrokeJoin(Paint.Join.ROUND);
        this.m_paint.setStrokeCap(Paint.Cap.ROUND);
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.m_path_a == null) {
            return;
        }
        canvas.drawColor(-1);
        canvas.drawPath(this.m_path_a, this.m_paint);
        canvas.drawRect(1.0f, 1.0f, getWidth(), getHeight(), this.m_paint_border);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.m_path_r.MoveTo(x, y);
            this.m_path_a.moveTo(x, y);
        } else if (actionMasked == 1 || actionMasked == 2 || actionMasked == 3) {
            this.m_path_r.LineTo(x, y);
            this.m_path_a.lineTo(x, y);
            invalidate();
        }
        return true;
    }

    public UISignView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }
}

package com.radaee.reader;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class GLCanvas extends View {
    private CanvasListener m_listener;

    public interface CanvasListener {
        void drawLayer(Canvas canvas);
    }

    public GLCanvas(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    private void init(Context context) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
        CanvasListener canvasListener = this.m_listener;
        if (canvasListener != null) {
            canvasListener.drawLayer(canvas);
        }
    }

    public void vOpen(CanvasListener canvasListener) {
        this.m_listener = canvasListener;
    }

    public GLCanvas(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public GLCanvas(Context context) {
        super(context);
        init(context);
    }
}

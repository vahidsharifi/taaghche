package com.radaee.view;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class GLLayoutVert extends GLLayout {
    public static final int ALIGN_CENTER = 0;
    public static final int ALIGN_LEFT = 1;
    public static final int ALIGN_RIGHT = 2;
    private int m_align;
    private boolean m_same_width;

    public GLLayoutVert(Context context, int i, boolean z) {
        super(context);
        this.m_same_width = z;
        this.m_align = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085 A[SYNTHETIC] */
    @Override // com.radaee.view.GLLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gl_layout(float r8, boolean r9) {
        /*
            r7 = this;
            int r0 = r7.m_vw
            if (r0 <= 0) goto L9c
            int r0 = r7.m_vh
            if (r0 > 0) goto La
            goto L9c
        La:
            com.radaee.pdf.Document r0 = r7.m_doc
            float[] r0 = r0.GetPagesMaxSize()
            int r1 = r7.m_vw
            int r2 = r7.m_page_gap
            int r1 = r1 - r2
            float r1 = (float) r1
            r3 = 0
            r4 = r0[r3]
            float r1 = r1 / r4
            r7.m_scale_min = r1
            float r4 = com.radaee.view.GLLayout.m_max_zoom
            float r4 = r4 * r1
            int r5 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r5 >= 0) goto L25
            r8 = r1
        L25:
            int r1 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r1 <= 0) goto L2a
            goto L2b
        L2a:
            r4 = r8
        L2b:
            float r8 = r7.m_scale
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 != 0) goto L32
            return
        L32:
            r7.m_scale = r4
            r8 = r0[r3]
            float r8 = r8 * r4
            int r8 = (int) r8
            int r8 = r8 + r2
            r7.m_layw = r8
            r8 = 1
            int r1 = r2 >> 1
            r2 = 0
        L40:
            int r4 = r7.m_page_cnt
            if (r2 >= r4) goto L95
            float r4 = r7.m_scale
            com.radaee.pdf.Document r5 = r7.m_doc
            float r5 = r5.GetPageWidth(r2)
            boolean r6 = r7.m_same_width
            if (r6 == 0) goto L57
            float r4 = r7.m_scale
            r6 = r0[r3]
            float r4 = r4 * r6
            float r4 = r4 / r5
        L57:
            int r5 = r7.m_align
            if (r5 == r8) goto L72
            r6 = 2
            if (r5 == r6) goto L6b
            int r5 = r7.m_layw
            com.radaee.pdf.Document r6 = r7.m_doc
            float r6 = r6.GetPageWidth(r2)
            float r6 = r6 * r4
            int r6 = (int) r6
            int r5 = r5 - r6
            goto L74
        L6b:
            int r5 = r7.m_layw
            int r6 = r7.m_page_gap
            int r6 = r6 >> r8
            int r5 = r5 - r6
            goto L75
        L72:
            int r5 = r7.m_page_gap
        L74:
            int r5 = r5 >> r8
        L75:
            com.radaee.view.GLPage[] r6 = r7.m_pages
            r6 = r6[r2]
            r6.gl_layout(r5, r1, r4)
            if (r9 != 0) goto L85
            com.radaee.view.GLPage[] r5 = r7.m_pages
            r5 = r5[r2]
            r5.gl_alloc()
        L85:
            com.radaee.pdf.Document r5 = r7.m_doc
            float r5 = r5.GetPageHeight(r2)
            float r5 = r5 * r4
            int r4 = (int) r5
            int r5 = r7.m_page_gap
            int r4 = r4 + r5
            int r1 = r1 + r4
            int r2 = r2 + 1
            goto L40
        L95:
            int r9 = r7.m_page_gap
            int r8 = r9 >> 1
            int r1 = r1 - r8
            r7.m_layh = r1
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.view.GLLayoutVert.gl_layout(float, boolean):void");
    }

    @Override // com.radaee.view.GLLayout
    public int vGetPage(int i, int i2) {
        if (this.m_vw <= 0 || this.m_vh <= 0) {
            return -1;
        }
        int iVGetY = vGetY() + i2;
        int i3 = this.m_page_cnt - 1;
        int i4 = this.m_page_gap >> 1;
        int i5 = 0;
        while (i3 >= i5) {
            int i6 = (i5 + i3) >> 1;
            GLPage gLPage = this.m_pages[i6];
            if (iVGetY < gLPage.GetTop() - i4) {
                i3 = i6 - 1;
            } else {
                if (iVGetY < gLPage.GetBottom() + i4) {
                    return i6;
                }
                i5 = i6 + 1;
            }
        }
        if (i3 < 0) {
            return 0;
        }
        return i3;
    }
}

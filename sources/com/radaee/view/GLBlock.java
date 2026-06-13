package com.radaee.view;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.radaee.pdf.DIB;
import com.radaee.pdf.Document;
import com.radaee.pdf.Matrix;
import com.radaee.pdf.Page;
import defpackage.wc0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes2.dex */
public class GLBlock {
    public static int m_cell_size = 0;
    private static final int m_shadow_base = 100;
    private static final int m_shadow_factor = 4;
    private static IntBuffer m_text = create_buf(new int[]{0, 0, 65536, 0, 0, 65536, 65536, 65536});
    private DIB m_dib_tmp;
    private Document m_doc;
    private int m_draw_cnt;
    private int m_h;
    private int m_pageno;
    private int m_ph;
    private float m_scale;
    private int m_texture_tmp;
    private int m_w;
    private int m_x;
    private int m_y;
    private IntBuffer m_vect = create_buf(new int[]{0, 0, 65536, 0, 0, 65536, 65536, 65536});
    private Page m_page = null;
    private DIB m_dib = null;
    private int m_texture = 0;
    private int m_status = 0;

    public GLBlock(GLBlock gLBlock, Document document) {
        this.m_doc = document;
        this.m_pageno = gLBlock.m_pageno;
        this.m_scale = gLBlock.m_scale;
        this.m_x = gLBlock.m_x;
        this.m_y = gLBlock.m_y;
        this.m_w = gLBlock.m_w;
        this.m_h = gLBlock.m_h;
        this.m_ph = gLBlock.m_ph;
    }

    public static IntBuffer create_buf(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iArr.length << 2);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        IntBuffer intBufferAsIntBuffer = byteBufferAllocateDirect.asIntBuffer();
        intBufferAsIntBuffer.put(iArr);
        intBufferAsIntBuffer.position(0);
        return intBufferAsIntBuffer;
    }

    private void drawLT(GL10 gl10, int i, int i2, int i3, int i4, int i5) {
        double d;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        GL10 gl102;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        int[] iArr2;
        int i14;
        GLBlock gLBlock = this;
        gl10.glBindTexture(3553, i);
        int i15 = gLBlock.m_w;
        int i16 = (i15 + i2) >> 1;
        int i17 = (i3 + 0) >> 1;
        int i18 = (i16 + i2) >> 1;
        int i19 = (i17 + i3) >> 1;
        if (i3 <= 0) {
            d = -100000.0d;
        } else {
            double d2 = i15 - i2;
            double d3 = 0 - i3;
            Double.isNaN(d2);
            Double.isNaN(d3);
            d = d2 / d3;
        }
        double d4 = d;
        double d5 = i17 + 0;
        double d6 = i15 - i16;
        Double.isNaN(d6);
        Double.isNaN(d5);
        double d7 = d5 - (d6 * d4);
        double d8 = i19 + 0;
        double d9 = i15 - i18;
        Double.isNaN(d9);
        Double.isNaN(d8);
        double d10 = d8 - (d9 * d4);
        int i20 = (int) (d7 + FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        int i21 = ((int) (d7 / d4)) + i15;
        int i22 = (int) (FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE + d10);
        int i23 = ((int) (d10 / d4)) + i15;
        int i24 = (i15 + i2) >> 1;
        int i25 = (i20 + i3) >> 1;
        int i26 = (i21 + i2) >> 1;
        int i27 = ((i15 + i24) + (i15 << 1)) >> 2;
        int i28 = ((i22 + i25) + (i20 << 1)) >> 2;
        int i29 = ((i26 + i23) + (i21 << 1)) >> 2;
        int i30 = i17 + 0;
        int i31 = (i30 + 0) >> 2;
        if (d4 < -99999.0d || i22 > i15 + 30000) {
            int i32 = gLBlock.m_h;
            drawQuad(gl10, 0, 0, i2, 0, 0, i32, i2, i32);
            gl10.glBindTexture(3553, i4);
            int i33 = ((gLBlock.m_w - i2) * 3) / 8;
            int iB = wc0.b(i33, 2, 3, i2);
            int i34 = iB << 16;
            int i35 = gLBlock.m_h;
            int iB2 = wc0.b(i33, 4, 3, i2) << 16;
            drawQuadFixed(gl10, i34, 0, i34, i35 << 16, iB2, 0, iB2, i35 << 16, 0, 0, 65536, 0, 0, 65536, 65536, 65536);
            int i36 = i2 << 16;
            int i37 = gLBlock.m_h;
            drawQuadColor(gl10, i5, i36, 0, i34, 0, i36, i37 << 16, i34, i37 << 16, 1.0f, 1.0f, 0.8f);
            int i38 = i33 / 3;
            int i39 = 0;
            while (i39 < 32) {
                int iB3 = wc0.b(i38, i39, 32, iB) << 16;
                int i40 = i39 + 1;
                int iB4 = wc0.b(i38, i40, 32, iB) << 16;
                int i41 = gLBlock.m_h;
                int i42 = i41 << 16;
                int i43 = i41 << 16;
                float f = i39;
                float f2 = 32 - i39;
                float f3 = ((1.0f * f2) + (0.5f * f)) / 32.0f;
                drawQuadColor(gl10, i5, iB3, 0, iB4, 0, iB3, i42, iB4, i43, f3, f3, ((f2 * 0.8f) + (f * 0.4f)) / 32.0f);
                i39 = i40;
            }
            gl10.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            gl10.glBindTexture(3553, i4);
            int i44 = gLBlock.m_w;
            int i45 = gLBlock.m_h;
            int i46 = (i44 - (((i44 - i2) * 104) / 100)) << 16;
            drawQuadFixed(gl10, i36, 0, i36, i45 << 16, i46, 0, i46, i45 << 16, 0, 32768, 65536, 32768, 0, 65536, 65536, 65536);
            gl10.glBindTexture(3553, 0);
            return;
        }
        if (i2 == i15 || i23 < -30000) {
            int i47 = gLBlock.m_h;
            drawQuad(gl10, 0, i3, i15, i3, 0, i47, i15, i47);
            gl10.glBindTexture(3553, i4);
            int i48 = (i3 * 3) / 8;
            int i49 = i3 - i48;
            int i50 = i3 >> 3;
            int i51 = (i49 + i50) << 16;
            int i52 = gLBlock.m_w;
            int i53 = (i49 - i50) << 16;
            drawQuadFixed(gl10, 0, i51, i52 << 16, i51, 0, i53, i52 << 16, i53, 0, 0, 65536, 0, 0, 65536, 65536, 65536);
            int i54 = i3 << 16;
            int i55 = gLBlock.m_w;
            int i56 = i49 << 16;
            drawQuadColor(gl10, i5, 0, i54, i55 << 16, i54, 0, i56, i55 << 16, i56, 1.0f, 1.0f, 0.8f);
            int i57 = i48 / 3;
            int i58 = 0;
            while (i58 < 32) {
                int iB5 = wc0.b(i57, i58, 32, i49) << 16;
                int i59 = gLBlock.m_w;
                int i60 = i59 << 16;
                int i61 = i58 + 1;
                int iB6 = wc0.b(i57, i61, 32, i49) << 16;
                int i62 = i59 << 16;
                float f4 = 32 - i58;
                float f5 = i58;
                float f6 = ((1.0f * f5) + (0.5f * f4)) / 32.0f;
                float f7 = ((f5 * 0.8f) + (f4 * 0.4f)) / 32.0f;
                i58 = i61;
                drawQuadColor(gl10, i5, 0, iB5, i60, iB5, 0, iB6, i62, iB6, f6, f6, f7);
            }
            gl10.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            gl10.glBindTexture(3553, i4);
            int i63 = gLBlock.m_w;
            int i64 = ((i3 * 104) / 100) << 16;
            drawQuadFixed(gl10, 0, i54, i63 << 16, i54, 0, i64, i63 << 16, i64, 0, 32768, 65536, 32768, 0, 65536, 65536, 65536);
            gl10.glBindTexture(3553, 0);
            return;
        }
        int i65 = i15 - i2;
        int i66 = i3 + 0;
        if (i66 > i65) {
            i7 = (i66 * 3) / (i65 * 2);
            i6 = 1;
        } else {
            i6 = (i65 * 3) / (i66 * 2);
            i7 = 1;
        }
        int i67 = (i15 + i15) >> 1;
        int i68 = (i22 + i20) >> 1;
        int i69 = (i23 + i21) >> 1;
        int i70 = gLBlock.m_h;
        if (i22 > i70 && i23 < 0) {
            i8 = i20;
            gl102 = gl10;
            i9 = i15;
            i10 = i4;
        } else if (i22 > i70) {
            double d11 = i15;
            double d12 = i70 - i22;
            Double.isNaN(d12);
            Double.isNaN(d11);
            i8 = i20;
            drawQuad(gl10, 0, 0, i23, 0, 0, i70, (int) (d11 - (d12 / d4)), i70);
            gl10.glBindTexture(3553, i4);
            int i71 = i15;
            drawQuadFixed(gl10, i23 << 16, 0, i71 << 16, i22 << 16, i21 << 16, 0, i71 << 16, i8 << 16, 0, 0, 65536, 0, 0, 65536, 65536, 65536);
            gl10.glBindTexture(3553, i);
            int i72 = gLBlock.m_w;
            double d13 = i72;
            int i73 = gLBlock.m_h;
            double d14 = i22 - i73;
            Double.isNaN(d14);
            Double.isNaN(d13);
            double d15 = d13 + (d14 / d4);
            int i74 = i73;
            double d16 = (i72 - i23) / 80;
            int i75 = (int) d15;
            int i76 = i75 - i23;
            int[] iArr3 = new int[66];
            iArr3[0] = i23;
            iArr3[1] = 0;
            int i77 = i29 - i7;
            flate_bezier2(iArr3[0], iArr3[1], i69, 0, i77, i31, 5, iArr3, 2);
            int[] iArr4 = new int[66];
            iArr4[0] = i75;
            iArr4[1] = gLBlock.m_h;
            flate_bezier2(iArr4[0], iArr4[1], i69 + i76, 0 + i74, i77 + i76, i31 + i74, 5, iArr4, 2);
            int[] iArr5 = new int[66];
            iArr5[0] = i71;
            iArr5[1] = i22;
            flate_bezier2(iArr5[0], iArr5[1], i67, i68, i27, i28 - i6, 5, iArr5, 2);
            int i78 = 0;
            int i79 = 64;
            double d17 = d15;
            double d18 = i23;
            while (i78 < i79) {
                int i80 = i78 + 1;
                if (iArr5[i80] > gLBlock.m_h) {
                    int i81 = iArr4[i78] << 16;
                    int i82 = iArr4[i80] << 16;
                    int i83 = i78 + 2;
                    int i84 = iArr4[i83] << 16;
                    int i85 = i78 + 3;
                    int i86 = iArr4[i85] << 16;
                    int i87 = iArr3[i78] << 16;
                    int i88 = iArr3[i80] << 16;
                    int i89 = iArr3[i83] << 16;
                    int i90 = iArr3[i85] << 16;
                    int i91 = gLBlock.m_w;
                    Double.isNaN(d16);
                    i13 = i71;
                    iArr2 = iArr4;
                    Double.isNaN(d16);
                    drawQuadFixed(gl10, i81, i82, i84, i86, i87, i88, i89, i90, ((int) (d17 * 65536.0d)) / i91, 65536, ((int) ((d17 + d16) * 65536.0d)) / i91, 65536, ((int) (d18 * 65536.0d)) / i91, 0, ((int) ((d18 + d16) * 65536.0d)) / i91, 0);
                    i14 = i74;
                } else {
                    i13 = i71;
                    iArr2 = iArr4;
                    int i92 = iArr5[i78] << 16;
                    int i93 = iArr5[i80] << 16;
                    int i94 = i78 + 2;
                    int i95 = iArr5[i94] << 16;
                    int i96 = i78 + 3;
                    int i97 = iArr5[i96] << 16;
                    int i98 = iArr3[i78] << 16;
                    int i99 = iArr3[i80] << 16;
                    int i100 = iArr3[i94] << 16;
                    int i101 = iArr3[i96] << 16;
                    int i102 = ((iArr5[i80] - iArr3[i80]) << 16) / i74;
                    int i103 = ((iArr5[i96] - iArr3[i96]) << 16) / i74;
                    int i104 = gLBlock.m_w;
                    i14 = i74;
                    double d19 = i104;
                    Double.isNaN(d19);
                    Double.isNaN(d16);
                    double d20 = i104;
                    Double.isNaN(d20);
                    drawQuadFixed(gl10, i92, i93, i95, i97, i98, i99, i100, i101, 65536, i102, 65536, i103, (int) ((d18 * 65536.0d) / d19), 0, (int) (((d18 + d16) * 65536.0d) / d20), 0);
                }
                Double.isNaN(d16);
                d17 += d16;
                Double.isNaN(d16);
                d18 += d16;
                i78 += 2;
                i79 = 64;
                i74 = i14;
                iArr4 = iArr2;
                i71 = i13;
            }
            i10 = i4;
            i9 = i71;
            gl102 = gl10;
        } else {
            i8 = i20;
            if (i23 < 0) {
                double d21 = i23;
                Double.isNaN(d21);
                double d22 = d21 * d4;
                int i105 = (int) d22;
                drawQuad(gl10, 0, i105, i15, i22, 0, i70, i15, i70);
                gl10.glBindTexture(3553, i4);
                int i106 = i15;
                int i107 = 64;
                drawQuadFixed(gl10, i23 << 16, 0, i106 << 16, i22 << 16, i21 << 16, 0, i106 << 16, i8 << 16, 0, 0, 65536, 0, 0, 65536, 65536, 65536);
                gl10.glBindTexture(3553, i);
                double d23 = i22;
                double d24 = i22 / 80;
                int i108 = -i106;
                Double.isNaN(d23);
                int i109 = (int) (d22 - d23);
                int[] iArr6 = new int[66];
                iArr6[0] = 0;
                iArr6[1] = i105;
                int i110 = i28 - i6;
                flate_bezier2(iArr6[0], iArr6[1], i67 + i108, i68 + i109, i27 + i108, i110 + i109, 5, iArr6, 2);
                int[] iArr7 = new int[66];
                iArr7[0] = i23;
                iArr7[1] = 0;
                flate_bezier2(iArr7[0], iArr7[1], i69, 0, i29 - i7, i31, 5, iArr7, 2);
                int[] iArr8 = new int[66];
                iArr8[0] = i106;
                iArr8[1] = i22;
                flate_bezier2(iArr8[0], iArr8[1], i67, i68, i27, i110, 5, iArr8, 2);
                int i111 = 0;
                double d25 = d22;
                double d26 = d23;
                while (i111 < i107) {
                    if (iArr7[i111] < iArr6[i111]) {
                        int i112 = iArr8[i111] << 16;
                        int i113 = i111 + 1;
                        int i114 = iArr8[i113] << 16;
                        int i115 = i111 + 2;
                        int i116 = iArr8[i115] << 16;
                        int i117 = i111 + 3;
                        int i118 = iArr8[i117] << 16;
                        int i119 = iArr6[i111] << 16;
                        int i120 = iArr6[i113] << 16;
                        int i121 = iArr6[i115] << 16;
                        int i122 = iArr6[i117] << 16;
                        int i123 = this.m_h;
                        Double.isNaN(d24);
                        i11 = i108;
                        Double.isNaN(d24);
                        drawQuadFixed(gl10, i112, i114, i116, i118, i119, i120, i121, i122, 65536, ((int) (d26 * 65536.0d)) / i123, 65536, ((int) ((d26 - d24) * 65536.0d)) / i123, 0, ((int) (d25 * 65536.0d)) / i123, 0, ((int) ((d25 - d24) * 65536.0d)) / i123);
                        i12 = i106;
                        iArr = iArr8;
                    } else {
                        i11 = i108;
                        int i124 = iArr8[i111] << 16;
                        int i125 = i111 + 1;
                        int i126 = iArr8[i125] << 16;
                        int i127 = i111 + 2;
                        int i128 = iArr8[i127] << 16;
                        int i129 = i111 + 3;
                        int i130 = iArr8[i129] << 16;
                        int i131 = iArr7[i111] << 16;
                        int i132 = iArr7[i125] << 16;
                        int i133 = iArr7[i127] << 16;
                        int i134 = iArr7[i129] << 16;
                        i12 = i106;
                        int i135 = this.m_h;
                        Double.isNaN(d24);
                        iArr = iArr8;
                        int i136 = ((iArr6[i127] - iArr7[i127]) << 16) / i11;
                        Double.isNaN(d24);
                        drawQuadFixed(gl10, i124, i126, i128, i130, i131, i132, i133, i134, 65536, ((int) (d26 * 65536.0d)) / i135, 65536, ((int) ((d26 - d24) * 65536.0d)) / i135, ((iArr6[i111] - iArr7[i111]) << 16) / i11, ((int) (d25 * 65536.0d)) / i135, i136, ((int) ((d25 - d24) * 65536.0d)) / i135);
                    }
                    Double.isNaN(d24);
                    d26 -= d24;
                    Double.isNaN(d24);
                    d25 -= d24;
                    i111 += 2;
                    i107 = 64;
                    iArr8 = iArr;
                    i108 = i11;
                    i106 = i12;
                }
                gLBlock = this;
                gl102 = gl10;
                i10 = i4;
                i9 = i106;
            } else {
                i9 = i15;
                drawTrangle(gl10, 0, 0, 0, i70, i9, i70);
                drawQuad(gl10, 0, 0, i23, 0, gLBlock.m_w, gLBlock.m_h, i9, i22);
                gl10.glBindTexture(3553, i4);
                i10 = i4;
                int i137 = i22 << 16;
                gl102 = gl10;
                int i138 = 0;
                drawQuadFixed(gl10, i23 << 16, 0, i9 << 16, i137, i21 << 16, 0, i9 << 16, i8 << 16, 0, 0, 65536, 0, 0, 65536, 65536, 65536);
                gl102.glBindTexture(3553, i);
                int i139 = gLBlock.m_w;
                double d27 = i139;
                int i140 = gLBlock.m_h;
                double d28 = i22 - i140;
                Double.isNaN(d28);
                Double.isNaN(d27);
                double d29 = (d28 / d4) + d27;
                double d30 = i23;
                double d31 = (i139 - i23) / 80;
                int i141 = (int) d29;
                int i142 = i141 - i23;
                int[] iArr9 = new int[66];
                iArr9[0] = i23;
                iArr9[1] = 0;
                int i143 = i29 - i7;
                flate_bezier2(iArr9[0], iArr9[1], i69, 0, i143, i31, 5, iArr9, 2);
                int[] iArr10 = new int[66];
                iArr10[0] = i141;
                iArr10[1] = gLBlock.m_h;
                flate_bezier2(iArr10[0], iArr10[1], i69 + i142, i140 + 0, i143 + i142, i31 + i140, 5, iArr10, 2);
                int[] iArr11 = new int[66];
                iArr11[0] = i9;
                iArr11[1] = i22;
                flate_bezier2(iArr11[0], iArr11[1], i67, i68, i27, i28 - i6, 5, iArr11, 2);
                int i144 = 64;
                while (i138 < i144) {
                    int i145 = iArr11[i138] << 16;
                    double d32 = d31;
                    int i146 = i138 + 1;
                    int i147 = iArr11[i146] << 16;
                    int i148 = i138 + 2;
                    int i149 = iArr11[i148] << 16;
                    int i150 = i138 + 3;
                    int i151 = iArr11[i150] << 16;
                    int i152 = iArr9[i138] << 16;
                    int i153 = iArr9[i146] << 16;
                    int i154 = iArr9[i148] << 16;
                    int i155 = iArr9[i150] << 16;
                    int i156 = ((iArr11[i146] - iArr9[i146]) << 16) / i140;
                    int i157 = ((iArr11[i150] - iArr9[i150]) << 16) / i140;
                    int i158 = gLBlock.m_w;
                    int i159 = i140;
                    double d33 = i158;
                    Double.isNaN(d33);
                    int i160 = (int) ((d30 * 65536.0d) / d33);
                    Double.isNaN(d32);
                    d30 += d32;
                    int[] iArr12 = iArr11;
                    double d34 = i158;
                    Double.isNaN(d34);
                    drawQuadFixed(gl10, i145, i147, i149, i151, i152, i153, i154, i155, 65536, i156, 65536, i157, i160, 0, (int) ((d30 * 65536.0d) / d34), 0);
                    i144 = 64;
                    d31 = d32;
                    i138 = i148;
                    i140 = i159;
                    iArr11 = iArr12;
                }
            }
        }
        int i161 = (i24 + i9) >> 1;
        int i162 = (i25 + i8) >> 1;
        int i163 = (i26 + i21) >> 1;
        int i164 = i30 >> 1;
        int[] iArr13 = new int[66];
        iArr13[0] = i29;
        iArr13[1] = i31;
        flate_bezier2(iArr13[0], iArr13[1], i163, i164, i26, i17, 5, iArr13, 2);
        int[] iArr14 = new int[66];
        int i165 = 0;
        iArr14[0] = i27;
        iArr14[1] = i28;
        flate_bezier2(iArr14[0], iArr14[1], i161, i162, i24, i25, 5, iArr14, 2);
        while (i165 < 64) {
            float f8 = 64 - i165;
            float f9 = i165;
            float f10 = ((1.0f * f9) + (0.5f * f8)) / 64.0f;
            float f11 = ((f9 * 0.8f) + (f8 * 0.4f)) / 64.0f;
            int i166 = i165 + 1;
            int i167 = i165 + 2;
            int i168 = i165 + 3;
            drawQuadColor(gl10, i5, iArr14[i165] << 16, iArr14[i166] << 16, iArr14[i167] << 16, iArr14[i168] << 16, iArr13[i165] << 16, iArr13[i166] << 16, iArr13[i167] << 16, iArr13[i168] << 16, f10, f10, f11);
            i165 = i167;
        }
        gl102.glBindTexture(3553, i5);
        gl102.glColor4f(1.0f, 1.0f, 0.8f, 1.0f);
        int i169 = i24 << 16;
        int i170 = i25 << 16;
        int i171 = i2 << 16;
        int i172 = i3 << 16;
        int i173 = i26 << 16;
        int i174 = i17 << 16;
        gl102.glVertexPointer(2, 5132, 0, create_buf(new int[]{i169, i170, i171, i172, i173, i174}));
        gl102.glDrawArrays(5, 0, 3);
        gl102.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        gl102.glBindTexture(3553, i10);
        int i175 = gLBlock.m_w;
        int i176 = i175 - (((i175 - i2) * 104) / 100);
        int i177 = i175 - (((i175 - i24) * 104) / 100);
        int i178 = (i25 * 104) / 100;
        int i179 = i175 - (((i175 - i26) * 104) / 100);
        int i180 = (i17 * 104) / 100;
        int[] iArr15 = new int[66];
        iArr15[0] = i29;
        iArr15[1] = i31;
        flate_bezier2(iArr15[0], iArr15[1], i175 - (((i175 - i163) * 102) / 100), (i164 * 102) / 100, i179, i180, 5, iArr15, 2);
        int[] iArr16 = new int[66];
        iArr16[0] = i27;
        iArr16[1] = i28;
        flate_bezier2(iArr16[0], iArr16[1], i175 - (((i175 - i161) * 102) / 100), (i162 * 102) / 100, i177, i178, 5, iArr16, 2);
        int i181 = i176 << 16;
        int i182 = ((i3 * 104) / 100) << 16;
        drawQuadFixed(gl10, i171, i172, i173, i174, i181, i182, i179 << 16, i180 << 16, 0, 32768, 65536, 32768, 0, 65536, 65536, 65536);
        drawQuadFixed(gl10, i171, i172, i169, i170, i181, i182, i177 << 16, i178 << 16, 0, 32768, 65536, 32768, 0, 65536, 65536, 65536);
        int i183 = 0;
        while (i183 < 64) {
            int i184 = i183 + 1;
            int i185 = i183 + 2;
            int i186 = i183 + 3;
            drawQuadFixed(gl10, iArr13[i183] << 16, iArr13[i184] << 16, iArr13[i185] << 16, iArr13[i186] << 16, iArr15[i183] << 16, iArr15[i184] << 16, iArr15[i185] << 16, iArr15[i186] << 16, 0, 32768, 65536, 32768, 0, 65536, 65536, 65536);
            drawQuadFixed(gl10, iArr14[i183] << 16, iArr14[i184] << 16, iArr14[i185] << 16, iArr14[i186] << 16, iArr16[i183] << 16, iArr16[i184] << 16, iArr16[i185] << 16, iArr16[i186] << 16, 0, 32768, 65536, 32768, 0, 65536, 65536, 65536);
            i183 = i185;
        }
        gl102.glBindTexture(3553, 0);
        gl102.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void drawQuad(GL10 gl10, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int[] iArr = {i << 16, i2 << 16, i3 << 16, i4 << 16, i5 << 16, i6 << 16, i7 << 16, i8 << 16};
        int i9 = iArr[0];
        int i10 = this.m_w;
        int i11 = iArr[1];
        int i12 = this.m_h;
        int[] iArr2 = {i9 / i10, i11 / i12, iArr[2] / i10, iArr[3] / i12, iArr[4] / i10, iArr[5] / i12, iArr[6] / i10, iArr[7] / i12};
        gl10.glVertexPointer(2, 5132, 0, create_buf(iArr));
        gl10.glTexCoordPointer(2, 5132, 0, create_buf(iArr2));
        gl10.glDrawArrays(5, 0, 4);
    }

    public static void drawQuadColor(GL10 gl10, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f, float f2, float f3) {
        gl10.glTexCoordPointer(2, 5132, 0, m_text);
        gl10.glVertexPointer(2, 5132, 0, create_buf(new int[]{i2, i3, i4, i5, i6, i7, i8, i9}));
        gl10.glColor4f(f, f2, f3, 1.0f);
        gl10.glBindTexture(3553, i);
        gl10.glDrawArrays(5, 0, 4);
        gl10.glBindTexture(3553, 0);
    }

    public static void drawQuadFixed(GL10 gl10, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        gl10.glVertexPointer(2, 5132, 0, create_buf(new int[]{i, i2, i3, i4, i5, i6, i7, i8}));
        gl10.glTexCoordPointer(2, 5132, 0, create_buf(new int[]{i9, i10, i11, i12, i13, i14, i15, i16}));
        gl10.glDrawArrays(5, 0, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0709 A[LOOP:0: B:47:0x0705->B:49:0x0709, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0884 A[LOOP:1: B:51:0x0882->B:52:0x0884, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void drawRB(javax.microedition.khronos.opengles.GL10 r62, int r63, int r64, int r65, int r66, int r67) {
        /*
            Method dump skipped, instruction units count: 2820
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.view.GLBlock.drawRB(javax.microedition.khronos.opengles.GL10, int, int, int, int, int):void");
    }

    private void drawTrangle(GL10 gl10, int i, int i2, int i3, int i4, int i5, int i6) {
        int[] iArr = {i << 16, i2 << 16, i3 << 16, i4 << 16, i5 << 16, i6 << 16};
        int i7 = iArr[0];
        int i8 = this.m_w;
        int i9 = iArr[1];
        int i10 = this.m_h;
        int[] iArr2 = {i7 / i8, i9 / i10, iArr[2] / i8, iArr[3] / i10, iArr[4] / i8, iArr[5] / i10};
        gl10.glVertexPointer(2, 5132, 0, create_buf(iArr));
        gl10.glTexCoordPointer(2, 5132, 0, create_buf(iArr2));
        gl10.glDrawArrays(5, 0, 3);
    }

    private static int flate_bezier2(int i, int i2, int i3, int i4, int i5, int i6, int i7, int[] iArr, int i8) {
        if (i7 < 1) {
            iArr[i8] = i5;
            iArr[i8 + 1] = i6;
            return i8 + 2;
        }
        int i9 = (((i3 << 1) + i) + i5) >> 2;
        int i10 = (((i4 << 1) + i2) + i6) >> 2;
        if (i7 >= 2) {
            int i11 = i7 - 1;
            return flate_bezier2(i9, i10, (i3 + i5) >> 1, (i4 + i6) >> 1, i5, i6, i11, iArr, flate_bezier2(i, i2, (i + i3) >> 1, (i2 + i4) >> 1, i9, i10, i11, iArr, i8));
        }
        iArr[i8] = i9;
        iArr[i8 + 1] = i10;
        iArr[i8 + 2] = i5;
        iArr[i8 + 3] = i6;
        return i8 + 4;
    }

    public final int GetBottom() {
        return this.m_y + this.m_h;
    }

    public final int GetH() {
        return this.m_h;
    }

    public final int GetPageNo() {
        return this.m_pageno;
    }

    public final int GetRight() {
        return this.m_x + this.m_w;
    }

    public final int GetW() {
        return this.m_w;
    }

    public final int GetX() {
        return this.m_x;
    }

    public final int GetY() {
        return this.m_y;
    }

    public final void bk_destroy() {
        Page page = this.m_page;
        if (page != null) {
            page.Close();
            this.m_page = null;
        }
        DIB dib = this.m_dib;
        if (dib != null) {
            this.m_dib = null;
            dib.Free();
        }
        this.m_status = 0;
    }

    public final void bk_render() {
        int i;
        if (this.m_status != 1) {
            return;
        }
        this.m_page = this.m_doc.GetPage(this.m_pageno);
        DIB dib = new DIB();
        dib.CreateOrResize(this.m_w, this.m_h);
        this.m_page.RenderPrepare(dib);
        this.m_dib_tmp = dib;
        if (this.m_status != 1) {
            return;
        }
        int iGetPageWidth = (int) (this.m_doc.GetPageWidth(this.m_pageno) * this.m_scale);
        float fGetPageHeight = this.m_doc.GetPageHeight(this.m_pageno);
        float f = this.m_scale;
        int i2 = (int) (fGetPageHeight * f);
        if (iGetPageWidth > this.m_w || i2 > (i = this.m_h)) {
            Matrix matrix = new Matrix(f, -f, -this.m_x, this.m_ph - this.m_y);
            this.m_page.Render(dib, matrix);
            matrix.Destroy();
        } else {
            Matrix matrix2 = new Matrix(f, -f, (r5 - iGetPageWidth) >> 1, (i + i2) >> 1);
            this.m_page.Render(dib, matrix2);
            matrix2.Destroy();
        }
        this.m_dib_tmp = null;
        if (this.m_status != 1) {
            dib.Free();
        } else {
            this.m_dib = dib;
            this.m_status = 2;
        }
    }

    public void finalize() throws Throwable {
        bk_destroy();
        super.finalize();
    }

    public final void gl_draw(GL10 gl10, int i, int i2, int i3, int i4, int i5) {
        int i6 = this.m_texture;
        int i7 = this.m_draw_cnt + 1;
        this.m_draw_cnt = i7;
        if (i6 == 0) {
            DIB dib = this.m_dib_tmp;
            if (dib != null && (i7 & 7) == 0) {
                int i8 = this.m_texture_tmp;
                if (i8 != 0) {
                    gl10.glDeleteTextures(1, new int[]{i8}, 0);
                }
                this.m_texture_tmp = dib.GLGenTexture();
            }
            int i9 = this.m_texture_tmp;
            if (i9 != 0 || i < 0) {
                i = i9;
            }
            i6 = i;
        } else {
            int i10 = this.m_texture_tmp;
            if (i10 != 0) {
                gl10.glDeleteTextures(1, new int[]{i10}, 0);
                this.m_texture_tmp = 0;
            }
        }
        if (i6 < 0) {
            return;
        }
        this.m_vect.position(0);
        int i11 = i2 << 16;
        this.m_vect.put(i11);
        int i12 = i3 << 16;
        this.m_vect.put(i12);
        int i13 = i4 << 16;
        this.m_vect.put(i13);
        this.m_vect.put(i12);
        this.m_vect.put(i11);
        int i14 = i5 << 16;
        this.m_vect.put(i14);
        this.m_vect.put(i13);
        this.m_vect.put(i14);
        this.m_vect.position(0);
        gl10.glTexCoordPointer(2, 5132, 0, m_text);
        gl10.glVertexPointer(2, 5132, 0, this.m_vect);
        gl10.glBindTexture(3553, i6);
        gl10.glDrawArrays(5, 0, 4);
        gl10.glBindTexture(3553, 0);
    }

    public final void gl_draw_curl(GL10 gl10, int i, int i2, int i3, int i4, int i5) {
        if (i2 == 1) {
            int i6 = this.m_texture;
            if (i6 == 0) {
                drawLT(gl10, i, i3, i4, i5, i);
                return;
            } else {
                drawLT(gl10, i6, i3, i4, i5, i);
                return;
            }
        }
        if (i2 != 2) {
            gl_draw(gl10, i, 0, 0, this.m_w, this.m_h);
            return;
        }
        int i7 = this.m_texture;
        if (i7 == 0) {
            drawRB(gl10, i, i3, i4, i5, i);
        } else {
            drawRB(gl10, i7, i3, i4, i5, i);
        }
    }

    public final boolean gl_end(GL10 gl10) {
        Page page;
        int i = this.m_status;
        if (i == 0 || i == -1) {
            return false;
        }
        if (i == 1 && (page = this.m_page) != null) {
            page.RenderCancel();
        }
        this.m_status = -1;
        int i2 = this.m_texture;
        if (i2 != 0) {
            gl10.glDeleteTextures(1, new int[]{i2}, 0);
            this.m_texture = 0;
        }
        int i3 = this.m_texture_tmp;
        if (i3 != 0) {
            gl10.glDeleteTextures(1, new int[]{i3}, 0);
            this.m_texture_tmp = 0;
        }
        return true;
    }

    public final boolean gl_make_text() {
        if (this.m_texture != 0) {
            return true;
        }
        DIB dib = this.m_dib;
        if (dib == null) {
            return false;
        }
        this.m_dib = null;
        this.m_texture = dib.GLGenTexture();
        dib.Free();
        return true;
    }

    public final boolean gl_start() {
        if (this.m_status != 0) {
            return false;
        }
        this.m_status = 1;
        return true;
    }

    public final boolean isCross(int i, int i2, int i3, int i4) {
        int i5 = this.m_x;
        if (i < this.m_w + i5 && i3 >= i5) {
            int i6 = this.m_y;
            if (i2 < this.m_h + i6 && i4 >= i6) {
                return true;
            }
        }
        return false;
    }

    public static ByteBuffer create_buf(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
        byteBufferAllocateDirect.put(bArr);
        byteBufferAllocateDirect.position(0);
        return byteBufferAllocateDirect;
    }

    public GLBlock(Document document, int i, float f, int i2, int i3, int i4, int i5, int i6) {
        this.m_doc = document;
        this.m_pageno = i;
        this.m_scale = f;
        this.m_x = i2;
        this.m_y = i3;
        this.m_w = i4;
        this.m_h = i5;
        this.m_ph = i6;
    }
}

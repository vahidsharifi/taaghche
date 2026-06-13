package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ik3 extends gj {
    public final a A;
    public final b B;
    public final Map<t11, List<j90>> C;
    public final LongSparseArray<String> D;
    public final hk3 E;
    public final kx1 F;
    public final cx1 G;

    @Nullable
    public ej<Integer, Integer> H;

    @Nullable
    public ej<Integer, Integer> I;

    @Nullable
    public ej<Integer, Integer> J;

    @Nullable
    public ej<Integer, Integer> K;

    @Nullable
    public ej<Float, Float> L;

    @Nullable
    public ej<Float, Float> M;

    @Nullable
    public ej<Float, Float> N;

    @Nullable
    public ej<Float, Float> O;

    @Nullable
    public ej<Float, Float> P;
    public final StringBuilder x;
    public final RectF y;
    public final Matrix z;

    public class a extends Paint {
        public a() {
            super(1);
            setStyle(Paint.Style.FILL);
        }
    }

    public class b extends Paint {
        public b() {
            super(1);
            setStyle(Paint.Style.STROKE);
        }
    }

    public ik3(kx1 kx1Var, hp1 hp1Var) {
        l7 l7Var;
        l7 l7Var2;
        k7 k7Var;
        k7 k7Var2;
        super(kx1Var, hp1Var);
        this.x = new StringBuilder(2);
        this.y = new RectF();
        this.z = new Matrix();
        this.A = new a();
        this.B = new b();
        this.C = new HashMap();
        this.D = new LongSparseArray<>();
        this.F = kx1Var;
        this.G = hp1Var.b;
        hk3 hk3Var = new hk3((List) hp1Var.q.b);
        this.E = hk3Var;
        hk3Var.a(this);
        d(hk3Var);
        v7 v7Var = hp1Var.r;
        if (v7Var != null && (k7Var2 = v7Var.a) != null) {
            ej<Integer, Integer> ejVarA = k7Var2.a();
            this.H = (k50) ejVarA;
            ejVarA.a(this);
            d(this.H);
        }
        if (v7Var != null && (k7Var = v7Var.b) != null) {
            ej<Integer, Integer> ejVarA2 = k7Var.a();
            this.J = (k50) ejVarA2;
            ejVarA2.a(this);
            d(this.J);
        }
        if (v7Var != null && (l7Var2 = v7Var.c) != null) {
            ej<Float, Float> ejVarA3 = l7Var2.a();
            this.L = (gz0) ejVarA3;
            ejVarA3.a(this);
            d(this.L);
        }
        if (v7Var == null || (l7Var = v7Var.d) == null) {
            return;
        }
        ej<Float, Float> ejVarA4 = l7Var.a();
        this.N = (gz0) ejVarA4;
        ejVarA4.a(this);
        d(this.N);
    }

    @Override // defpackage.gj, defpackage.ao0
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        super.c(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.G.j.width(), this.G.j.height());
    }

    @Override // defpackage.gj, defpackage.io1
    public final <T> void e(T t, @Nullable ux1<T> ux1Var) {
        super.e(t, ux1Var);
        if (t == px1.a) {
            ej<Integer, Integer> ejVar = this.I;
            if (ejVar != null) {
                n(ejVar);
            }
            if (ux1Var == null) {
                this.I = null;
                return;
            }
            bt3 bt3Var = new bt3(ux1Var, null);
            this.I = bt3Var;
            bt3Var.a(this);
            d(this.I);
            return;
        }
        if (t == px1.b) {
            ej<Integer, Integer> ejVar2 = this.K;
            if (ejVar2 != null) {
                n(ejVar2);
            }
            if (ux1Var == null) {
                this.K = null;
                return;
            }
            bt3 bt3Var2 = new bt3(ux1Var, null);
            this.K = bt3Var2;
            bt3Var2.a(this);
            d(this.K);
            return;
        }
        if (t == px1.o) {
            ej<Float, Float> ejVar3 = this.M;
            if (ejVar3 != null) {
                n(ejVar3);
            }
            if (ux1Var == null) {
                this.M = null;
                return;
            }
            bt3 bt3Var3 = new bt3(ux1Var, null);
            this.M = bt3Var3;
            bt3Var3.a(this);
            d(this.M);
            return;
        }
        if (t == px1.p) {
            ej<Float, Float> ejVar4 = this.O;
            if (ejVar4 != null) {
                n(ejVar4);
            }
            if (ux1Var == null) {
                this.O = null;
                return;
            }
            bt3 bt3Var4 = new bt3(ux1Var, null);
            this.O = bt3Var4;
            bt3Var4.a(this);
            d(this.O);
            return;
        }
        if (t == px1.B) {
            ej<Float, Float> ejVar5 = this.P;
            if (ejVar5 != null) {
                n(ejVar5);
            }
            if (ux1Var == null) {
                this.P = null;
                return;
            }
            bt3 bt3Var5 = new bt3(ux1Var, null);
            this.P = bt3Var5;
            bt3Var5.a(this);
            d(this.P);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.gj
    public final void j(Canvas canvas, Matrix matrix, int i) {
        s11 s11Var;
        String str;
        float fFloatValue;
        List<String> list;
        int i2;
        String str2;
        List<j90> list2;
        float fFloatValue2;
        String str3;
        float f;
        int i3;
        canvas.save();
        if (!(this.F.b.g.size() > 0)) {
            canvas.setMatrix(matrix);
        }
        gm0 gm0VarF = this.E.f();
        q11 q11Var = this.G.e.get(gm0VarF.b);
        if (q11Var == null) {
            canvas.restore();
            return;
        }
        ej<Integer, Integer> ejVar = this.I;
        if (ejVar != null) {
            this.A.setColor(ejVar.f().intValue());
        } else {
            ej<Integer, Integer> ejVar2 = this.H;
            if (ejVar2 != null) {
                this.A.setColor(ejVar2.f().intValue());
            } else {
                this.A.setColor(gm0VarF.h);
            }
        }
        ej<Integer, Integer> ejVar3 = this.K;
        if (ejVar3 != null) {
            this.B.setColor(ejVar3.f().intValue());
        } else {
            ej<Integer, Integer> ejVar4 = this.J;
            if (ejVar4 != null) {
                this.B.setColor(ejVar4.f().intValue());
            } else {
                this.B.setColor(gm0VarF.i);
            }
        }
        ej<Integer, Integer> ejVar5 = this.v.j;
        int iIntValue = ((ejVar5 == null ? 100 : ejVar5.f().intValue()) * 255) / 100;
        this.A.setAlpha(iIntValue);
        this.B.setAlpha(iIntValue);
        ej<Float, Float> ejVar6 = this.M;
        if (ejVar6 != null) {
            this.B.setStrokeWidth(ejVar6.f().floatValue());
        } else {
            ej<Float, Float> ejVar7 = this.L;
            if (ejVar7 != null) {
                this.B.setStrokeWidth(ejVar7.f().floatValue());
            } else {
                this.B.setStrokeWidth(ys3.c() * gm0VarF.j * ys3.e(matrix));
            }
        }
        if (this.F.b.g.size() > 0) {
            ej<Float, Float> ejVar8 = this.P;
            float fFloatValue3 = (ejVar8 != null ? ejVar8.f().floatValue() : gm0VarF.c) / 100.0f;
            float fE = ys3.e(matrix);
            String str4 = gm0VarF.a;
            float fC = ys3.c() * gm0VarF.f;
            List<String> listU = u(str4);
            int size = listU.size();
            int i4 = 0;
            while (i4 < size) {
                String str5 = listU.get(i4);
                float f2 = 0.0f;
                int i5 = 0;
                while (i5 < str5.length()) {
                    t11 t11Var = this.G.g.get(t11.a(str5.charAt(i5), q11Var.a, q11Var.b));
                    if (t11Var == null) {
                        f = fC;
                        i3 = i4;
                        str3 = str5;
                    } else {
                        double d = f2;
                        str3 = str5;
                        double d2 = t11Var.c;
                        f = fC;
                        i3 = i4;
                        double d3 = fFloatValue3;
                        Double.isNaN(d3);
                        Double.isNaN(d3);
                        Double.isNaN(d3);
                        Double.isNaN(d3);
                        double d4 = d2 * d3;
                        double dC = ys3.c();
                        Double.isNaN(dC);
                        Double.isNaN(dC);
                        Double.isNaN(dC);
                        Double.isNaN(dC);
                        double d5 = d4 * dC;
                        double d6 = fE;
                        Double.isNaN(d6);
                        Double.isNaN(d6);
                        Double.isNaN(d6);
                        Double.isNaN(d6);
                        Double.isNaN(d);
                        Double.isNaN(d);
                        Double.isNaN(d);
                        Double.isNaN(d);
                        f2 = (float) ((d5 * d6) + d);
                    }
                    i5++;
                    str5 = str3;
                    fC = f;
                    i4 = i3;
                }
                float f3 = fC;
                int i6 = i4;
                String str6 = str5;
                canvas.save();
                r(gm0VarF.d, canvas, f2);
                canvas.translate(0.0f, (i6 * f3) - (((size - 1) * f3) / 2.0f));
                int i7 = 0;
                while (i7 < str6.length()) {
                    String str7 = str6;
                    t11 t11Var2 = this.G.g.get(t11.a(str7.charAt(i7), q11Var.a, q11Var.b));
                    if (t11Var2 == null) {
                        list = listU;
                        i2 = size;
                        str2 = str7;
                    } else {
                        if (this.C.containsKey(t11Var2)) {
                            list2 = this.C.get(t11Var2);
                            list = listU;
                            i2 = size;
                            str2 = str7;
                        } else {
                            List<p93> list3 = t11Var2.a;
                            int size2 = list3.size();
                            ArrayList arrayList = new ArrayList(size2);
                            list = listU;
                            int i8 = 0;
                            while (i8 < size2) {
                                arrayList.add(new j90(this.F, this, list3.get(i8)));
                                i8++;
                                str7 = str7;
                                size = size;
                                list3 = list3;
                            }
                            i2 = size;
                            str2 = str7;
                            this.C.put(t11Var2, arrayList);
                            list2 = arrayList;
                        }
                        int i9 = 0;
                        while (i9 < list2.size()) {
                            Path path = list2.get(i9).getPath();
                            path.computeBounds(this.y, false);
                            this.z.set(matrix);
                            List<j90> list4 = list2;
                            this.z.preTranslate(0.0f, (-gm0VarF.g) * ys3.c());
                            this.z.preScale(fFloatValue3, fFloatValue3);
                            path.transform(this.z);
                            if (gm0VarF.k) {
                                t(path, this.A, canvas);
                                t(path, this.B, canvas);
                            } else {
                                t(path, this.B, canvas);
                                t(path, this.A, canvas);
                            }
                            i9++;
                            list2 = list4;
                        }
                        float fC2 = ys3.c() * ((float) t11Var2.c) * fFloatValue3 * fE;
                        float f4 = gm0VarF.e / 10.0f;
                        ej<Float, Float> ejVar9 = this.O;
                        if (ejVar9 != null) {
                            fFloatValue2 = ejVar9.f().floatValue();
                        } else {
                            ej<Float, Float> ejVar10 = this.N;
                            if (ejVar10 != null) {
                                fFloatValue2 = ejVar10.f().floatValue();
                            }
                            canvas.translate((f4 * fE) + fC2, 0.0f);
                        }
                        f4 += fFloatValue2;
                        canvas.translate((f4 * fE) + fC2, 0.0f);
                    }
                    i7++;
                    listU = list;
                    str6 = str2;
                    size = i2;
                }
                canvas.restore();
                i4 = i6 + 1;
                fC = f3;
            }
        } else {
            float fE2 = ys3.e(matrix);
            kx1 kx1Var = this.F;
            String str8 = q11Var.a;
            String str9 = q11Var.b;
            Typeface typefaceCreate = null;
            if (kx1Var.getCallback() == null) {
                s11Var = null;
            } else {
                if (kx1Var.m == null) {
                    kx1Var.m = new s11(kx1Var.getCallback());
                }
                s11Var = kx1Var.m;
            }
            if (s11Var != null) {
                s52<String> s52Var = s11Var.a;
                s52Var.a = str8;
                s52Var.b = str9;
                typefaceCreate = s11Var.b.get(s52Var);
                if (typefaceCreate == null) {
                    Typeface typefaceCreateFromAsset = s11Var.c.get(str8);
                    if (typefaceCreateFromAsset == null) {
                        StringBuilder sbE = v1.e("fonts/", str8);
                        sbE.append(s11Var.e);
                        typefaceCreateFromAsset = Typeface.createFromAsset(s11Var.d, sbE.toString());
                        s11Var.c.put(str8, typefaceCreateFromAsset);
                    }
                    boolean zContains = str9.contains("Italic");
                    boolean zContains2 = str9.contains("Bold");
                    int i10 = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
                    typefaceCreate = typefaceCreateFromAsset.getStyle() == i10 ? typefaceCreateFromAsset : Typeface.create(typefaceCreateFromAsset, i10);
                    s11Var.b.put(s11Var.a, typefaceCreate);
                }
            }
            if (typefaceCreate != null) {
                String str10 = gm0VarF.a;
                this.F.getClass();
                this.A.setTypeface(typefaceCreate);
                ej<Float, Float> ejVar11 = this.P;
                this.A.setTextSize(ys3.c() * (ejVar11 != null ? ejVar11.f().floatValue() : gm0VarF.c));
                this.B.setTypeface(this.A.getTypeface());
                this.B.setTextSize(this.A.getTextSize());
                float fC3 = ys3.c() * gm0VarF.f;
                List<String> listU2 = u(str10);
                int size3 = listU2.size();
                for (int i11 = 0; i11 < size3; i11++) {
                    String str11 = listU2.get(i11);
                    r(gm0VarF.d, canvas, this.B.measureText(str11));
                    canvas.translate(0.0f, (i11 * fC3) - (((size3 - 1) * fC3) / 2.0f));
                    int length = 0;
                    while (length < str11.length()) {
                        int iCodePointAt = str11.codePointAt(length);
                        int iCharCount = Character.charCount(iCodePointAt) + length;
                        while (iCharCount < str11.length()) {
                            int iCodePointAt2 = str11.codePointAt(iCharCount);
                            if (!(Character.getType(iCodePointAt2) == 16 || Character.getType(iCodePointAt2) == 27 || Character.getType(iCodePointAt2) == 6 || Character.getType(iCodePointAt2) == 28 || Character.getType(iCodePointAt2) == 19)) {
                                break;
                            }
                            iCharCount += Character.charCount(iCodePointAt2);
                            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                        }
                        int i12 = size3;
                        float f5 = fC3;
                        long j = iCodePointAt;
                        if (this.D.containsKey(j)) {
                            str = this.D.get(j);
                        } else {
                            this.x.setLength(0);
                            int iCharCount2 = length;
                            while (iCharCount2 < iCharCount) {
                                int iCodePointAt3 = str11.codePointAt(iCharCount2);
                                this.x.appendCodePoint(iCodePointAt3);
                                iCharCount2 += Character.charCount(iCodePointAt3);
                            }
                            String string = this.x.toString();
                            this.D.put(j, string);
                            str = string;
                        }
                        length += str.length();
                        if (gm0VarF.k) {
                            s(str, this.A, canvas);
                            s(str, this.B, canvas);
                        } else {
                            s(str, this.B, canvas);
                            s(str, this.A, canvas);
                        }
                        float fMeasureText = this.A.measureText(str, 0, 1);
                        float f6 = gm0VarF.e / 10.0f;
                        ej<Float, Float> ejVar12 = this.O;
                        if (ejVar12 != null) {
                            fFloatValue = ejVar12.f().floatValue();
                        } else {
                            ej<Float, Float> ejVar13 = this.N;
                            if (ejVar13 != null) {
                                fFloatValue = ejVar13.f().floatValue();
                            } else {
                                canvas.translate((f6 * fE2) + fMeasureText, 0.0f);
                                fC3 = f5;
                                size3 = i12;
                            }
                        }
                        f6 += fFloatValue;
                        canvas.translate((f6 * fE2) + fMeasureText, 0.0f);
                        fC3 = f5;
                        size3 = i12;
                    }
                    canvas.setMatrix(matrix);
                }
            }
        }
        canvas.restore();
    }

    public final void r(int i, Canvas canvas, float f) {
        if (i == 0) {
            throw null;
        }
        int i2 = i - 1;
        if (i2 == 1) {
            canvas.translate(-f, 0.0f);
        } else {
            if (i2 != 2) {
                return;
            }
            canvas.translate((-f) / 2.0f, 0.0f);
        }
    }

    public final void s(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public final void t(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    public final List<String> u(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
    }
}

package carbon.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.core.view.GravityCompat;
import carbon.drawable.DefaultAccentColorStateList;
import carbon.widget.EditText;
import carbon.widget.InputLayout;
import defpackage.h61;
import defpackage.hv;
import defpackage.ic2;
import defpackage.lz0;
import defpackage.p12;
import defpackage.q6;
import defpackage.ri1;
import defpackage.wp3;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public class InputLayout extends RelativeLayout {
    public static final /* synthetic */ int l0 = 0;
    public int T;
    public boolean U;
    public TextView V;
    public b W;
    public String a0;
    public TextView b0;
    public c c0;
    public TextView d0;
    public a e0;
    public ImageView f0;
    public ImageView g0;
    public ImageView h0;
    public ViewGroup i0;
    public View j0;
    public TransformationMethod k0;

    public enum a {
        None,
        Clear,
        ShowPassword,
        VoiceInput
    }

    public enum b {
        WhenInvalid,
        Always,
        Never
    }

    public enum c {
        Floating,
        Persistent,
        Hint,
        IfNotEmpty
    }

    public InputLayout(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.D, R.attr.carbon_inputLayoutStyle, 16), attributeSet);
        this.U = false;
        this.W = b.WhenInvalid;
        this.e0 = a.None;
        l(attributeSet, R.attr.carbon_inputLayoutStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList, java.util.List<ic2>] */
    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if ("inputLayout".equals(view.getTag())) {
            super.addView(view, i, layoutParams);
            return;
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        this.j0 = view;
        if (view.getId() == -1) {
            view.setId(R.id.carbon_input);
        }
        layoutParams2.addRule(3, R.id.carbon_label);
        int i2 = 1;
        if (view instanceof EditText) {
            final EditText editText = (EditText) view;
            if (this.d0.getText().length() == 0) {
                setLabel(editText.getHint());
            }
            editText.s.add(new ic2() { // from class: pi1
                @Override // defpackage.ic2
                public final void a(boolean z) {
                    InputLayout inputLayout = this.a;
                    EditText editText2 = editText;
                    int i3 = InputLayout.l0;
                    inputLayout.n(z);
                    inputLayout.m(editText2);
                }
            });
            this.g0.setOnTouchListener(new View.OnTouchListener() { // from class: qi1
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    InputLayout inputLayout = this.a;
                    EditText editText2 = editText;
                    int i3 = InputLayout.l0;
                    inputLayout.getClass();
                    int selectionStart = editText2.getSelectionStart();
                    int selectionEnd = editText2.getSelectionEnd();
                    if (motionEvent.getAction() == 0) {
                        inputLayout.k0 = editText2.getTransformationMethod();
                        editText2.setTransformationMethod(null);
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        editText2.setTransformationMethod(inputLayout.k0);
                    }
                    editText2.setSelection(selectionStart, selectionEnd);
                    return false;
                }
            });
            this.f0.setOnClickListener(new lz0(editText, i2));
            this.d0.setInAnimator(null);
            this.d0.setOutAnimator(null);
            setLabel(this.a0);
            this.V.setInAnimator(null);
            this.V.setOutAnimator(null);
            n(editText.i);
            o(editText);
            m(editText);
            this.d0.setInAnimator(q6.c());
            this.d0.setOutAnimator(q6.b());
            this.V.setInAnimator(q6.a());
            this.V.setOutAnimator(q6.b());
        } else if (view instanceof ri1) {
            ri1 ri1Var = (ri1) view;
            ri1Var.c(new ic2() { // from class: oi1
                @Override // defpackage.ic2
                public final void a(boolean z) {
                    InputLayout inputLayout = this.a;
                    int i3 = InputLayout.l0;
                    inputLayout.n(z);
                }
            });
            this.d0.setInAnimator(null);
            this.d0.setOutAnimator(null);
            this.V.setInAnimator(null);
            this.V.setOutAnimator(null);
            n(ri1Var.a());
            o(view);
            this.d0.setInAnimator(q6.c());
            this.d0.setOutAnimator(q6.b());
            this.V.setInAnimator(q6.a());
            this.V.setOutAnimator(q6.b());
        }
        if (this.e0 != a.None) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight() + getResources().getDimensionPixelSize(R.dimen.carbon_iconSize) + getResources().getDimensionPixelSize(R.dimen.carbon_padding), view.getPaddingBottom());
        }
        this.i0.addView(view, 1, layoutParams2);
    }

    @Override // carbon.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.U) {
            return;
        }
        this.U = true;
        super.drawableStateChanged();
        o(this.j0);
        this.U = false;
    }

    public a getActionButton() {
        return this.e0;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public int getBaseline() {
        if (this.j0 == null) {
            return super.getBaseline();
        }
        return this.j0.getBaseline() + (this.d0.getVisibility() != 8 ? this.d0.getMeasuredHeight() + 1 : 0);
    }

    public float getCounterTextSize() {
        return this.b0.getTextSize();
    }

    public Typeface getCounterTypeface() {
        return this.b0.getTypeface();
    }

    public float getErrorTextSize() {
        return this.V.getTextSize();
    }

    public Typeface getErrorTypeface() {
        return this.V.getTypeface();
    }

    public String getLabel() {
        return this.d0.getText().toString();
    }

    public c getLabelStyle() {
        return this.c0;
    }

    public float getLabelTextSize() {
        return this.d0.getTextSize();
    }

    public Typeface getLabelTypeface() {
        return this.d0.getTypeface();
    }

    public final void l(AttributeSet attributeSet, int i) {
        View.inflate(getContext(), R.layout.carbon_inputlayout, this);
        TextView textView = (TextView) findViewById(R.id.carbon_error);
        this.V = textView;
        textView.setTextColor(new DefaultAccentColorStateList(getContext()));
        this.V.setValid(false);
        this.b0 = (TextView) findViewById(R.id.carbon_counter);
        TextView textView2 = (TextView) findViewById(R.id.carbon_label);
        this.d0 = textView2;
        textView2.setTextColor(new DefaultAccentColorStateList(getContext()));
        this.d0.setGravity(this.T);
        this.f0 = (ImageView) findViewById(R.id.carbon_clear);
        this.g0 = (ImageView) findViewById(R.id.carbon_showPassword);
        this.h0 = (ImageView) findViewById(R.id.carbon_voiceInput);
        this.i0 = (ViewGroup) findViewById(R.id.carbon_inputLayoutContainer);
        setAddStatesFromChildren(true);
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.D, i, 0);
        for (int i2 = 0; i2 < typedArrayObtainStyledAttributes.getIndexCount(); i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (!isInEditMode() && index == 8) {
                setErrorTypeface(wp3.a(getContext(), typedArrayObtainStyledAttributes.getString(index)));
            } else if (index == 10) {
                setErrorTextSize(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
            } else if (index == 7) {
                setErrorTypeface(wp3.b(getContext(), typedArrayObtainStyledAttributes.getString(index), typedArrayObtainStyledAttributes.getInt(0, 0)));
            } else if (!isInEditMode() && index == 13) {
                setLabelTypeface(wp3.a(getContext(), typedArrayObtainStyledAttributes.getString(index)));
            } else if (index == 5) {
                setCounterTextSize(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
            } else if (index == 12) {
                setLabelTypeface(wp3.b(getContext(), typedArrayObtainStyledAttributes.getString(index), typedArrayObtainStyledAttributes.getInt(0, 0)));
            } else if (!isInEditMode() && index == 4) {
                setCounterTypeface(wp3.a(getContext(), typedArrayObtainStyledAttributes.getString(index)));
            } else if (index == 15) {
                setLabelTextSize(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
            } else if (index == 3) {
                setCounterTypeface(wp3.b(getContext(), typedArrayObtainStyledAttributes.getString(index), typedArrayObtainStyledAttributes.getInt(0, 0)));
            }
        }
        setError(typedArrayObtainStyledAttributes.getString(6));
        setErrorMode(b.values()[typedArrayObtainStyledAttributes.getInt(9, 0)]);
        setLabelStyle(c.values()[typedArrayObtainStyledAttributes.getInt(14, 0)]);
        setLabel(typedArrayObtainStyledAttributes.getString(11));
        setActionButton(a.values()[typedArrayObtainStyledAttributes.getInt(2, 0)]);
        setGravity(typedArrayObtainStyledAttributes.getInt(1, GravityCompat.START));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void m(EditText editText) {
        int minCharacters = editText.getMinCharacters();
        int maxCharacters = editText.getMaxCharacters();
        this.b0.setValid(editText.i);
        if (minCharacters > 0 && maxCharacters < Integer.MAX_VALUE) {
            this.b0.setVisibility(0);
            this.b0.setText(editText.length() + " / " + minCharacters + "-" + maxCharacters);
            return;
        }
        if (minCharacters > 0) {
            this.b0.setVisibility(0);
            this.b0.setText(editText.length() + " / " + minCharacters + "+");
            return;
        }
        if (maxCharacters >= Integer.MAX_VALUE) {
            this.b0.setVisibility(8);
            return;
        }
        this.b0.setVisibility(0);
        this.b0.setText(editText.length() + " / " + maxCharacters);
    }

    public final void n(boolean z) {
        this.d0.setValid(z);
        TextView textView = this.V;
        b bVar = this.W;
        textView.i((bVar == b.Always || (bVar == b.WhenInvalid && !z)) ? 0 : bVar == b.Never ? 8 : 4);
    }

    public final void o(View view) {
        if (view == null) {
            this.d0.setVisibility(8);
            return;
        }
        c cVar = this.c0;
        if (cVar == c.Persistent || ((cVar == c.Floating && view.isFocused()) || (this.c0 == c.IfNotEmpty && (view.isFocused() || ((view instanceof android.widget.TextView) && ((android.widget.TextView) view).getText().length() > 0))))) {
            this.d0.i(0);
            if (view instanceof EditText) {
                ((EditText) view).setHint((CharSequence) null);
                return;
            }
            return;
        }
        if (this.c0 == c.Hint) {
            this.d0.setVisibility(8);
            return;
        }
        this.d0.i(4);
        if (view instanceof EditText) {
            EditText editText = (EditText) view;
            StringBuilder sb = new StringBuilder();
            sb.append(this.a0);
            sb.append(editText.b ? " *" : "");
            editText.setHint(sb.toString());
        }
    }

    public void setActionButton(a aVar) {
        int dimensionPixelSize;
        View view = this.j0;
        if (view != null) {
            dimensionPixelSize = view.getPaddingRight();
            if (this.e0 != a.None) {
                dimensionPixelSize -= getResources().getDimensionPixelSize(R.dimen.carbon_iconSize) + getResources().getDimensionPixelSize(R.dimen.carbon_padding);
            }
        } else {
            dimensionPixelSize = 0;
        }
        this.e0 = aVar;
        this.f0.setVisibility(aVar == a.Clear ? 0 : 8);
        this.g0.setVisibility(aVar == a.ShowPassword ? 0 : 8);
        this.h0.setVisibility(aVar != a.VoiceInput ? 8 : 0);
        if (aVar != null) {
            dimensionPixelSize += getResources().getDimensionPixelSize(R.dimen.carbon_iconSize) + getResources().getDimensionPixelSize(R.dimen.carbon_padding);
        }
        View view2 = this.j0;
        if (view2 != null) {
            view2.setPadding(view2.getPaddingLeft(), this.j0.getPaddingTop(), dimensionPixelSize, this.j0.getPaddingBottom());
        }
    }

    public void setCounterTextSize(float f) {
        this.b0.setTextSize(0, f);
    }

    public void setCounterTypeface(Typeface typeface) {
        this.b0.setTypeface(typeface);
    }

    public void setError(String str) {
        this.V.setText(str);
    }

    public void setErrorMode(@NonNull b bVar) {
        this.W = bVar;
        this.V.setVisibility(bVar == b.WhenInvalid ? 4 : bVar == b.Always ? 0 : 8);
    }

    public void setErrorTextSize(float f) {
        this.V.setTextSize(0, f);
    }

    public void setErrorTypeface(Typeface typeface) {
        this.V.setTypeface(typeface);
    }

    @Override // android.widget.RelativeLayout
    public void setGravity(int i) {
        this.T = i;
        super.setGravity(i);
        TextView textView = this.d0;
        if (textView != null) {
            textView.setGravity(i);
        }
    }

    public void setLabel(CharSequence charSequence) {
        setLabel(charSequence.toString());
    }

    public void setLabelStyle(c cVar) {
        this.c0 = cVar;
        View view = this.j0;
        if (view != null) {
            o(view);
        }
    }

    public void setLabelTextSize(float f) {
        this.d0.setTextSize(0, f);
    }

    public void setLabelTypeface(Typeface typeface) {
        this.d0.setTypeface(typeface);
    }

    public void setLabel(String str) {
        this.a0 = str;
        TextView textView = this.d0;
        StringBuilder sbA = p12.a(str);
        View view = this.j0;
        sbA.append(((view instanceof EditText) && ((EditText) view).b) ? " *" : "");
        textView.setText(sbA.toString());
        View view2 = this.j0;
        if (view2 != null) {
            o(view2);
        }
    }

    public InputLayout(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.D, i, 16), attributeSet, i);
        this.U = false;
        this.W = b.WhenInvalid;
        this.e0 = a.None;
        l(attributeSet, i);
    }
}

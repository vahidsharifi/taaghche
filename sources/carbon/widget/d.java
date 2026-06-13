package carbon.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import carbon.widget.LinearLayout;
import carbon.widget.RadioButton;
import defpackage.h61;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public class d extends LinearLayout {
    public int U;
    public a V;
    public boolean W;
    public c a0;
    public ViewGroupOnHierarchyChangeListenerC0059d b0;

    public class a implements RadioButton.a {
        public a() {
        }

        public final void a(RadioButton radioButton) {
            d dVar = d.this;
            if (dVar.W) {
                return;
            }
            dVar.W = true;
            int i = dVar.U;
            if (i != -1) {
                dVar.p(i, false);
            }
            d.this.W = false;
            d.this.setCheckedId(radioButton.getId());
        }
    }

    public static class b extends LinearLayout.b {
        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // carbon.widget.LinearLayout.b, android.view.ViewGroup.LayoutParams
        public final void setBaseAttributes(TypedArray typedArray, int i, int i2) {
            if (typedArray.hasValue(i)) {
                ((LinearLayout.LayoutParams) this).width = typedArray.getLayoutDimension(i, "layout_width");
            } else {
                ((LinearLayout.LayoutParams) this).width = -2;
            }
            if (typedArray.hasValue(i2)) {
                ((LinearLayout.LayoutParams) this).height = typedArray.getLayoutDimension(i2, "layout_height");
            } else {
                ((LinearLayout.LayoutParams) this).height = -2;
            }
        }

        public b() {
        }
    }

    public interface c {
        void a();
    }

    /* JADX INFO: renamed from: carbon.widget.d$d, reason: collision with other inner class name */
    public class ViewGroupOnHierarchyChangeListenerC0059d implements ViewGroup.OnHierarchyChangeListener {
        public ViewGroup.OnHierarchyChangeListener a;

        public ViewGroupOnHierarchyChangeListenerC0059d() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            if (view == d.this && (view2 instanceof RadioButton)) {
                if (view2.getId() == -1) {
                    view2.setId(view2.hashCode());
                }
                ((RadioButton) view2).setOnCheckedChangeWidgetListener(d.this.V);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            if (view == d.this && (view2 instanceof RadioButton)) {
                ((RadioButton) view2).setOnCheckedChangeWidgetListener(null);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.U = -1;
        this.W = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h61.L, R.attr.radioButtonStyle, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        if (resourceId != -1) {
            this.U = resourceId;
        }
        typedArrayObtainStyledAttributes.recycle();
        this.V = new a();
        ViewGroupOnHierarchyChangeListenerC0059d viewGroupOnHierarchyChangeListenerC0059d = new ViewGroupOnHierarchyChangeListenerC0059d();
        this.b0 = viewGroupOnHierarchyChangeListenerC0059d;
        super.setOnHierarchyChangeListener(viewGroupOnHierarchyChangeListenerC0059d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedId(int i) {
        this.U = i;
        c cVar = this.a0;
        if (cVar != null) {
            cVar.a();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof RadioButton) {
            RadioButton radioButton = (RadioButton) view;
            if (radioButton.isChecked()) {
                this.W = true;
                int i2 = this.U;
                if (i2 != -1) {
                    p(i2, false);
                }
                this.W = false;
                setCheckedId(radioButton.getId());
            }
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    public int getCheckedRadioButtonId() {
        return this.U;
    }

    @Override // carbon.widget.LinearLayout, android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: h */
    public final LinearLayout.b generateDefaultLayoutParams() {
        return new b();
    }

    @Override // carbon.widget.LinearLayout
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i = this.U;
        if (i != -1) {
            this.W = true;
            p(i, true);
            this.W = false;
            setCheckedId(this.U);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(d.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
    }

    public final void p(int i, boolean z) {
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null || !(viewFindViewById instanceof RadioButton)) {
            return;
        }
        ((RadioButton) viewFindViewById).setChecked(z);
    }

    public void setOnCheckedChangeListener(c cVar) {
        this.a0 = cVar;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.b0.a = onHierarchyChangeListener;
    }
}

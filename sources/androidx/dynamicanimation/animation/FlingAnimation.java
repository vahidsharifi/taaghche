package androidx.dynamicanimation.animation;

import androidx.annotation.FloatRange;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes.dex */
public final class FlingAnimation extends DynamicAnimation<FlingAnimation> {
    private final a mFlingForce;

    public static final class a implements Force {
        public float b;
        public float a = -4.2f;
        public final DynamicAnimation.p c = new DynamicAnimation.p();

        public final void a(float f) {
            this.b = f * 62.5f;
        }

        @Override // androidx.dynamicanimation.animation.Force
        public final float getAcceleration(float f, float f2) {
            return f2 * this.a;
        }

        @Override // androidx.dynamicanimation.animation.Force
        public final boolean isAtEquilibrium(float f, float f2) {
            return Math.abs(f2) < this.b;
        }
    }

    public FlingAnimation(FloatValueHolder floatValueHolder) {
        super(floatValueHolder);
        a aVar = new a();
        this.mFlingForce = aVar;
        aVar.a(getValueThreshold());
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public float getAcceleration(float f, float f2) {
        return f2 * this.mFlingForce.a;
    }

    public float getFriction() {
        return this.mFlingForce.a / (-4.2f);
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public boolean isAtEquilibrium(float f, float f2) {
        return f >= this.mMaxValue || f <= this.mMinValue || this.mFlingForce.isAtEquilibrium(f, f2);
    }

    public FlingAnimation setFriction(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, fromInclusive = false) float f) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Friction must be positive");
        }
        this.mFlingForce.a = f * (-4.2f);
        return this;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public void setValueThreshold(float f) {
        this.mFlingForce.a(f);
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public boolean updateValueAndVelocity(long j) {
        a aVar = this.mFlingForce;
        float f = this.mValue;
        float f2 = this.mVelocity;
        DynamicAnimation.p pVar = aVar.c;
        double d = f2;
        float f3 = j;
        double dExp = Math.exp((f3 / 1000.0f) * aVar.a);
        Double.isNaN(d);
        Double.isNaN(d);
        pVar.b = (float) (dExp * d);
        DynamicAnimation.p pVar2 = aVar.c;
        float f4 = f2 / aVar.a;
        double d2 = f - f4;
        double d3 = f4;
        double dExp2 = Math.exp((r4 * f3) / 1000.0f);
        Double.isNaN(d3);
        Double.isNaN(d3);
        Double.isNaN(d2);
        Double.isNaN(d2);
        pVar2.a = (float) ((dExp2 * d3) + d2);
        DynamicAnimation.p pVar3 = aVar.c;
        if (aVar.isAtEquilibrium(pVar3.a, pVar3.b)) {
            aVar.c.b = 0.0f;
        }
        DynamicAnimation.p pVar4 = aVar.c;
        float f5 = pVar4.a;
        this.mValue = f5;
        float f6 = pVar4.b;
        this.mVelocity = f6;
        float f7 = this.mMinValue;
        if (f5 < f7) {
            this.mValue = f7;
            return true;
        }
        float f8 = this.mMaxValue;
        if (f5 <= f8) {
            return isAtEquilibrium(f5, f6);
        }
        this.mValue = f8;
        return true;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public FlingAnimation setMaxValue(float f) {
        super.setMaxValue(f);
        return this;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public FlingAnimation setMinValue(float f) {
        super.setMinValue(f);
        return this;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public FlingAnimation setStartVelocity(float f) {
        super.setStartVelocity(f);
        return this;
    }

    public <K> FlingAnimation(K k, FloatPropertyCompat<K> floatPropertyCompat) {
        super(k, floatPropertyCompat);
        a aVar = new a();
        this.mFlingForce = aVar;
        aVar.a(getValueThreshold());
    }
}

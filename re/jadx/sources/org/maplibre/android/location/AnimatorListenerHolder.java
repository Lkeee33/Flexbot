package org.maplibre.android.location;

/* JADX INFO: loaded from: classes21.dex */
public final class AnimatorListenerHolder {
    public final int animatorType;
    public final MapLibreAnimator.AnimationsValueChangeListener listener;

    public AnimatorListenerHolder(int i2, MapLibreAnimator.AnimationsValueChangeListener animationsValueChangeListener) {
        this.animatorType = i2;
        this.listener = animationsValueChangeListener;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AnimatorListenerHolder.class != obj.getClass()) {
            return false;
        }
        AnimatorListenerHolder animatorListenerHolder = (AnimatorListenerHolder) obj;
        MapLibreAnimator.AnimationsValueChangeListener animationsValueChangeListener = animatorListenerHolder.listener;
        if (this.animatorType != animatorListenerHolder.animatorType) {
            return false;
        }
        MapLibreAnimator.AnimationsValueChangeListener animationsValueChangeListener2 = this.listener;
        if (animationsValueChangeListener2 != null) {
            return animationsValueChangeListener2.equals(animationsValueChangeListener);
        }
        return animationsValueChangeListener == null;
    }

    public final int hashCode() {
        int i2 = this.animatorType * 31;
        MapLibreAnimator.AnimationsValueChangeListener animationsValueChangeListener = this.listener;
        return i2 + (animationsValueChangeListener != null ? animationsValueChangeListener.hashCode() : 0);
    }
}

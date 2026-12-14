package org.maplibre.android.location;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import androidx.annotation.NonNull;
import androidx.annotation.Size;

/* JADX INFO: loaded from: classes21.dex */
public abstract class MapLibreAnimator<K> extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
    static final int ANIMATOR_CAMERA_COMPASS_BEARING = 5;
    static final int ANIMATOR_CAMERA_GPS_BEARING = 4;
    static final int ANIMATOR_CAMERA_LATLNG = 1;
    static final int ANIMATOR_LAYER_ACCURACY = 6;
    static final int ANIMATOR_LAYER_COMPASS_BEARING = 3;
    static final int ANIMATOR_LAYER_GPS_BEARING = 2;
    static final int ANIMATOR_LAYER_LATLNG = 0;
    static final int ANIMATOR_PADDING = 10;
    static final int ANIMATOR_PULSING_CIRCLE = 9;
    static final int ANIMATOR_TILT = 8;
    static final int ANIMATOR_ZOOM = 7;
    public K animatedValue;
    public boolean invalid;
    public final double minUpdateInterval;
    public final K target;
    public long timeElapsed;
    public final AnimationsValueChangeListener<K> updateListener;

    public interface AnimationsValueChangeListener<K> {
        void onNewAnimationValue(K k2);
    }

    public class AnimatorListener extends AnimatorListenerAdapter {
        public AnimatorListener() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            MapLibreAnimator mapLibreAnimator = MapLibreAnimator.this;
            if (mapLibreAnimator.invalid) {
                return;
            }
            mapLibreAnimator.updateListener.onNewAnimationValue(mapLibreAnimator.animatedValue);
        }
    }

    public MapLibreAnimator(@NonNull @Size(min = 2) K[] kArr, @NonNull AnimationsValueChangeListener<K> animationsValueChangeListener, int i2) {
        this.minUpdateInterval = 1.0E9d / ((double) i2);
        setObjectValues(kArr);
        setEvaluator(provideEvaluator());
        this.updateListener = animationsValueChangeListener;
        this.target = kArr[kArr.length - 1];
        addUpdateListener(this);
        addListener(new AnimatorListener());
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.animatedValue = (K) valueAnimator.getAnimatedValue();
        long jNanoTime = System.nanoTime();
        if (jNanoTime - this.timeElapsed < this.minUpdateInterval) {
            return;
        }
        if (!this.invalid) {
            this.updateListener.onNewAnimationValue(this.animatedValue);
        }
        this.timeElapsed = jNanoTime;
    }

    public abstract TypeEvaluator provideEvaluator();
}

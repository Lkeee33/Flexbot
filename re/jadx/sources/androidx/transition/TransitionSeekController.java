package androidx.transition;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.core.util.Consumer;

/* JADX INFO: loaded from: classes22.dex */
public interface TransitionSeekController {
    void addOnProgressChangedListener(Consumer<TransitionSeekController> consumer);

    void addOnReadyListener(Consumer<TransitionSeekController> consumer);

    void animateToEnd();

    void animateToStart(Runnable runnable);

    @FloatRange(from = 0.0d, to = 1.0d)
    float getCurrentFraction();

    @IntRange(from = 0)
    long getCurrentPlayTimeMillis();

    @IntRange(from = 0)
    long getDurationMillis();

    boolean isReady();

    void removeOnProgressChangedListener(Consumer<TransitionSeekController> consumer);

    void removeOnReadyListener(Consumer<TransitionSeekController> consumer);

    void setCurrentFraction(@FloatRange(from = 0.0d, to = 1.0d) float f2);

    void setCurrentPlayTimeMillis(@IntRange(from = 0) long j2);
}

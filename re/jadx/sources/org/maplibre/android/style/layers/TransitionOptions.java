package org.maplibre.android.style.layers;

import androidx.annotation.Keep;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes21.dex */
public class TransitionOptions {

    @Keep
    private long delay;

    @Keep
    private long duration;

    @Keep
    private boolean enablePlacementTransitions;

    public TransitionOptions(long j2, long j3, boolean z2) {
        this.duration = j2;
        this.delay = j3;
        this.enablePlacementTransitions = z2;
    }

    @Keep
    @Deprecated
    public static TransitionOptions fromTransitionOptions(long j2, long j3) {
        return new TransitionOptions(j2, j3, true);
    }

    @Keep
    public static TransitionOptions fromTransitionOptions(long j2, long j3, boolean z2) {
        return new TransitionOptions(j2, j3, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            TransitionOptions transitionOptions = (TransitionOptions) obj;
            if (this.duration == transitionOptions.duration && this.delay == transitionOptions.delay && this.enablePlacementTransitions == transitionOptions.enablePlacementTransitions) {
                return true;
            }
        }
        return false;
    }

    public final long getDelay() {
        return this.delay;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int hashCode() {
        long j2 = this.duration;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.delay;
        return ((i2 + ((int) ((j3 >>> 32) ^ j3))) * 31) + (this.enablePlacementTransitions ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransitionOptions{duration=");
        sb.append(this.duration);
        sb.append(", delay=");
        sb.append(this.delay);
        sb.append(", enablePlacementTransitions=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(AbstractJsonLexerKt.END_OBJ, sb, this.enablePlacementTransitions);
    }
}

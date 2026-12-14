package com.amazon.maps.visual.model;

import androidx.annotation.FloatRange;
import kotlin.Metadata;

/* JADX INFO: compiled from: UserLocationDrawableOptions.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u0007\n\u0002\b\u001b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0010\u0010\tR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\tR\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\tR\"\u0010\u001a\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010!\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\"\u0010\u0007\"\u0004\b#\u0010\tR\u001e\u0010$\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b%\u0010\u0007\"\u0004\b&\u0010\tR\u001e\u0010'\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b(\u0010\u0007\"\u0004\b)\u0010\tR\u001e\u0010*\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b+\u0010\u0007\"\u0004\b,\u0010\tR\u001e\u0010-\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b.\u0010\u0007\"\u0004\b/\u0010\tR\u001e\u00100\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b1\u0010\u0007\"\u0004\b2\u0010\tR\"\u00103\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b4\u0010\u001d\"\u0004\b5\u0010\u001f¨\u00066"}, d2 = {"Lcom/amazon/maps/visual/model/UserLocationDrawableOptions;", "", "<init>", "()V", "backgroundDrawableId", "", "getBackgroundDrawableId", "()Ljava/lang/Integer;", "setBackgroundDrawableId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "foregroundDrawableId", "getForegroundDrawableId", "setForegroundDrawableId", "backgroundStaleDrawableId", "getBackgroundStaleDrawableId", "setBackgroundStaleDrawableId", "foregroundStaleDrawableId", "getForegroundStaleDrawableId", "setForegroundStaleDrawableId", "bearingDrawableId", "getBearingDrawableId", "setBearingDrawableId", "gpsDrawableId", "getGpsDrawableId", "setGpsDrawableId", "accuracyAlpha", "", "getAccuracyAlpha", "()Ljava/lang/Float;", "setAccuracyAlpha", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "darkBackgroundDrawableId", "getDarkBackgroundDrawableId", "setDarkBackgroundDrawableId", "darkForegroundDrawableId", "getDarkForegroundDrawableId", "setDarkForegroundDrawableId", "darkBackgroundStaleDrawableId", "getDarkBackgroundStaleDrawableId", "setDarkBackgroundStaleDrawableId", "darkForegroundStaleDrawableId", "getDarkForegroundStaleDrawableId", "setDarkForegroundStaleDrawableId", "darkBearingDrawableId", "getDarkBearingDrawableId", "setDarkBearingDrawableId", "darkGpsDrawableId", "getDarkGpsDrawableId", "setDarkGpsDrawableId", "darkAccuracyAlpha", "getDarkAccuracyAlpha", "setDarkAccuracyAlpha", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserLocationDrawableOptions {

    @FloatRange(from = 0.0d, fromInclusive = true, to = 1.0d, toInclusive = true)
    private Float accuracyAlpha;
    private Integer backgroundDrawableId;
    private Integer backgroundStaleDrawableId;
    private Integer bearingDrawableId;

    @FloatRange(from = 0.0d, fromInclusive = true, to = 1.0d, toInclusive = true)
    private Float darkAccuracyAlpha;
    private Integer darkBackgroundDrawableId;
    private Integer darkBackgroundStaleDrawableId;
    private Integer darkBearingDrawableId;
    private Integer darkForegroundDrawableId;
    private Integer darkForegroundStaleDrawableId;
    private Integer darkGpsDrawableId;
    private Integer foregroundDrawableId;
    private Integer foregroundStaleDrawableId;
    private Integer gpsDrawableId;

    public final Float getAccuracyAlpha() {
        return this.accuracyAlpha;
    }

    public final Integer getBackgroundDrawableId() {
        return this.backgroundDrawableId;
    }

    public final Integer getBackgroundStaleDrawableId() {
        return this.backgroundStaleDrawableId;
    }

    public final Integer getBearingDrawableId() {
        return this.bearingDrawableId;
    }

    public final Float getDarkAccuracyAlpha() {
        return this.darkAccuracyAlpha;
    }

    public final Integer getDarkBackgroundDrawableId() {
        return this.darkBackgroundDrawableId;
    }

    public final Integer getDarkBackgroundStaleDrawableId() {
        return this.darkBackgroundStaleDrawableId;
    }

    public final Integer getDarkBearingDrawableId() {
        return this.darkBearingDrawableId;
    }

    public final Integer getDarkForegroundDrawableId() {
        return this.darkForegroundDrawableId;
    }

    public final Integer getDarkForegroundStaleDrawableId() {
        return this.darkForegroundStaleDrawableId;
    }

    public final Integer getDarkGpsDrawableId() {
        return this.darkGpsDrawableId;
    }

    public final Integer getForegroundDrawableId() {
        return this.foregroundDrawableId;
    }

    public final Integer getForegroundStaleDrawableId() {
        return this.foregroundStaleDrawableId;
    }

    public final Integer getGpsDrawableId() {
        return this.gpsDrawableId;
    }

    public final void setAccuracyAlpha(Float f2) {
        this.accuracyAlpha = f2;
    }

    public final void setBackgroundDrawableId(Integer num) {
        this.backgroundDrawableId = num;
    }

    public final void setBackgroundStaleDrawableId(Integer num) {
        this.backgroundStaleDrawableId = num;
    }

    public final void setBearingDrawableId(Integer num) {
        this.bearingDrawableId = num;
    }

    public final void setDarkAccuracyAlpha(Float f2) {
        this.darkAccuracyAlpha = f2;
    }

    public final void setDarkBackgroundDrawableId(Integer num) {
        this.darkBackgroundDrawableId = num;
    }

    public final void setDarkBackgroundStaleDrawableId(Integer num) {
        this.darkBackgroundStaleDrawableId = num;
    }

    public final void setDarkBearingDrawableId(Integer num) {
        this.darkBearingDrawableId = num;
    }

    public final void setDarkForegroundDrawableId(Integer num) {
        this.darkForegroundDrawableId = num;
    }

    public final void setDarkForegroundStaleDrawableId(Integer num) {
        this.darkForegroundStaleDrawableId = num;
    }

    public final void setDarkGpsDrawableId(Integer num) {
        this.darkGpsDrawableId = num;
    }

    public final void setForegroundDrawableId(Integer num) {
        this.foregroundDrawableId = num;
    }

    public final void setForegroundStaleDrawableId(Integer num) {
        this.foregroundStaleDrawableId = num;
    }

    public final void setGpsDrawableId(Integer num) {
        this.gpsDrawableId = num;
    }
}

package androidx.navigationevent;

import a.F$$ExternalSyntheticOutline0;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.annotation.FloatRange;
import androidx.annotation.RestrictTo;
import androidx.compose.runtime.Immutable;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NavigationEvent.kt */
/* JADX INFO: loaded from: classes22.dex */
@Immutable
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001a\u001bB;\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u00020\u00058G¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u00020\u00058G¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u00020\u00058G¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Landroidx/navigationevent/NavigationEvent;", "", "swipeEdge", "", "progress", "", "touchX", "touchY", "frameTimeMillis", "", "<init>", "(IFFFJ)V", "getSwipeEdge", "()I", "getProgress", "()F", "getTouchX", "getTouchY", "getFrameTimeMillis", "()J", "equals", "", "other", "hashCode", "toString", "", "SwipeEdge", "Companion", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigationEvent {
    public static final int EDGE_LEFT = 0;
    public static final int EDGE_NONE = 2;
    public static final int EDGE_RIGHT = 1;
    private final long frameTimeMillis;
    private final float progress;
    private final int swipeEdge;
    private final float touchX;
    private final float touchY;

    /* JADX INFO: compiled from: NavigationEvent.kt */
    @Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.CONSTRUCTOR, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/navigationevent/NavigationEvent$SwipeEdge;", "", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface SwipeEdge {
    }

    public NavigationEvent() {
        this(0, 0.0f, 0.0f, 0.0f, 0L, 31, null);
    }

    public NavigationEvent(int i2) {
        this(i2, 0.0f, 0.0f, 0.0f, 0L, 30, null);
    }

    public NavigationEvent(int i2, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        this(i2, f2, 0.0f, 0.0f, 0L, 28, null);
    }

    public NavigationEvent(int i2, @FloatRange(from = 0.0d, to = 1.0d) float f2, @FloatRange(from = 0.0d) float f3) {
        this(i2, f2, f3, 0.0f, 0L, 24, null);
    }

    public NavigationEvent(int i2, @FloatRange(from = 0.0d, to = 1.0d) float f2, @FloatRange(from = 0.0d) float f3, @FloatRange(from = 0.0d) float f4) {
        this(i2, f2, f3, f4, 0L, 16, null);
    }

    public NavigationEvent(int i2, @FloatRange(from = 0.0d, to = 1.0d) float f2, @FloatRange(from = 0.0d) float f3, @FloatRange(from = 0.0d) float f4, long j2) {
        this.swipeEdge = i2;
        this.progress = f2;
        this.touchX = f3;
        this.touchY = f4;
        this.frameTimeMillis = j2;
    }

    public /* synthetic */ NavigationEvent(int i2, float f2, float f3, float f4, long j2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 2 : i2, (i3 & 2) != 0 ? 0.0f : f2, (i3 & 4) != 0 ? 0.0f : f3, (i3 & 8) != 0 ? 0.0f : f4, (i3 & 16) != 0 ? 0L : j2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && NavigationEvent.class == other.getClass()) {
            NavigationEvent navigationEvent = (NavigationEvent) other;
            return this.touchX == navigationEvent.touchX && this.touchY == navigationEvent.touchY && this.progress == navigationEvent.progress && this.swipeEdge == navigationEvent.swipeEdge && this.frameTimeMillis == navigationEvent.frameTimeMillis;
        }
        return false;
    }

    public final long getFrameTimeMillis() {
        return this.frameTimeMillis;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public final float getProgress() {
        return this.progress;
    }

    public final int getSwipeEdge() {
        return this.swipeEdge;
    }

    @FloatRange(from = 0.0d)
    public final float getTouchX() {
        return this.touchX;
    }

    @FloatRange(from = 0.0d)
    public final float getTouchY() {
        return this.touchY;
    }

    public int hashCode() {
        return Long.hashCode(this.frameTimeMillis) + F$$ExternalSyntheticOutline0.m(this.swipeEdge, MetricSchema$$ExternalSyntheticOutline1.m(this.progress, MetricSchema$$ExternalSyntheticOutline1.m(this.touchY, Float.hashCode(this.touchX) * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NavigationEvent(touchX=");
        sb.append(this.touchX);
        sb.append(", touchY=");
        sb.append(this.touchY);
        sb.append(", progress=");
        sb.append(this.progress);
        sb.append(", swipeEdge=");
        sb.append(this.swipeEdge);
        sb.append(", frameTimeMillis=");
        return BackEventCompat$$ExternalSyntheticOutline3.m(sb, this.frameTimeMillis, ')');
    }
}

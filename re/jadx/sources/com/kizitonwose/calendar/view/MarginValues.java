package com.kizitonwose.calendar.view;

import a.F$$ExternalSyntheticOutline0;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.annotation.Px;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: MarginValues.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/kizitonwose/calendar/view/MarginValues;", "", "view_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MarginValues {
    public final int bottom;
    public final int end;
    public final int start;
    public final int top;

    public MarginValues() {
        this(0, 0, 0, 0);
    }

    public MarginValues(@Px int i2, @Px int i3, @Px int i4, @Px int i5) {
        this.start = i2;
        this.top = i3;
        this.end = i4;
        this.bottom = i5;
    }

    public static MarginValues copy$default(MarginValues marginValues, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = marginValues.start;
        }
        if ((i6 & 2) != 0) {
            i3 = marginValues.top;
        }
        if ((i6 & 4) != 0) {
            i4 = marginValues.end;
        }
        if ((i6 & 8) != 0) {
            i5 = marginValues.bottom;
        }
        marginValues.getClass();
        return new MarginValues(i2, i3, i4, i5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarginValues)) {
            return false;
        }
        MarginValues marginValues = (MarginValues) obj;
        return this.start == marginValues.start && this.top == marginValues.top && this.end == marginValues.end && this.bottom == marginValues.bottom;
    }

    public final int hashCode() {
        return Integer.hashCode(this.bottom) + F$$ExternalSyntheticOutline0.m(this.end, F$$ExternalSyntheticOutline0.m(this.top, Integer.hashCode(this.start) * 31, 31), 31);
    }

    public final String toString() {
        return BackEventCompat$$ExternalSyntheticOutline3.m(this.end, this.bottom, ", bottom=", CrashDetailKeys.CLOSED_PARENTHESIS, Camera2CapturePipeline$$ExternalSyntheticOutline0.m("MarginValues(start=", this.start, ", top=", this.top, ", end="));
    }
}

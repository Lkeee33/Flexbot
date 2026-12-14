package com.amazon.maps.engagement.widget.annotation;

import a.F$$ExternalSyntheticOutline0;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnnotationFrameLayout.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003Jm\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010-\u001a\u00020.HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006/"}, d2 = {"Lcom/amazon/maps/engagement/widget/annotation/Edit;", "", "id", "", "action", "Lcom/amazon/maps/engagement/widget/annotation/Action;", "previousX", "", "previousY", "previousWidth", "previousHeight", "newX", "newY", "newWidth", "newHeight", "<init>", "(ILcom/amazon/maps/engagement/widget/annotation/Action;FFIIFFII)V", "getId", "()I", "getAction", "()Lcom/amazon/maps/engagement/widget/annotation/Action;", "getPreviousX", "()F", "getPreviousY", "getPreviousWidth", "getPreviousHeight", "getNewX", "getNewY", "getNewWidth", "getNewHeight", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Edit {
    private final Action action;
    private final int id;
    private final int newHeight;
    private final int newWidth;
    private final float newX;
    private final float newY;
    private final int previousHeight;
    private final int previousWidth;
    private final float previousX;
    private final float previousY;

    public Edit(int i2, Action action, float f2, float f3, int i3, int i4, float f4, float f5, int i5, int i6) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.id = i2;
        this.action = action;
        this.previousX = f2;
        this.previousY = f3;
        this.previousWidth = i3;
        this.previousHeight = i4;
        this.newX = f4;
        this.newY = f5;
        this.newWidth = i5;
        this.newHeight = i6;
    }

    public static /* synthetic */ Edit copy$default(Edit edit, int i2, Action action, float f2, float f3, int i3, int i4, float f4, float f5, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i2 = edit.id;
        }
        if ((i7 & 2) != 0) {
            action = edit.action;
        }
        if ((i7 & 4) != 0) {
            f2 = edit.previousX;
        }
        if ((i7 & 8) != 0) {
            f3 = edit.previousY;
        }
        if ((i7 & 16) != 0) {
            i3 = edit.previousWidth;
        }
        if ((i7 & 32) != 0) {
            i4 = edit.previousHeight;
        }
        if ((i7 & 64) != 0) {
            f4 = edit.newX;
        }
        if ((i7 & 128) != 0) {
            f5 = edit.newY;
        }
        if ((i7 & 256) != 0) {
            i5 = edit.newWidth;
        }
        if ((i7 & 512) != 0) {
            i6 = edit.newHeight;
        }
        int i8 = i5;
        int i9 = i6;
        float f6 = f4;
        float f7 = f5;
        int i10 = i3;
        int i11 = i4;
        return edit.copy(i2, action, f2, f3, i10, i11, f6, f7, i8, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getNewHeight() {
        return this.newHeight;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getPreviousX() {
        return this.previousX;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getPreviousY() {
        return this.previousY;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getPreviousWidth() {
        return this.previousWidth;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPreviousHeight() {
        return this.previousHeight;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getNewX() {
        return this.newX;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getNewY() {
        return this.newY;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getNewWidth() {
        return this.newWidth;
    }

    public final Edit copy(int id, Action action, float previousX, float previousY, int previousWidth, int previousHeight, float newX, float newY, int newWidth, int newHeight) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new Edit(id, action, previousX, previousY, previousWidth, previousHeight, newX, newY, newWidth, newHeight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Edit)) {
            return false;
        }
        Edit edit = (Edit) other;
        return this.id == edit.id && this.action == edit.action && Float.compare(this.previousX, edit.previousX) == 0 && Float.compare(this.previousY, edit.previousY) == 0 && this.previousWidth == edit.previousWidth && this.previousHeight == edit.previousHeight && Float.compare(this.newX, edit.newX) == 0 && Float.compare(this.newY, edit.newY) == 0 && this.newWidth == edit.newWidth && this.newHeight == edit.newHeight;
    }

    public final Action getAction() {
        return this.action;
    }

    public final int getId() {
        return this.id;
    }

    public final int getNewHeight() {
        return this.newHeight;
    }

    public final int getNewWidth() {
        return this.newWidth;
    }

    public final float getNewX() {
        return this.newX;
    }

    public final float getNewY() {
        return this.newY;
    }

    public final int getPreviousHeight() {
        return this.previousHeight;
    }

    public final int getPreviousWidth() {
        return this.previousWidth;
    }

    public final float getPreviousX() {
        return this.previousX;
    }

    public final float getPreviousY() {
        return this.previousY;
    }

    public int hashCode() {
        return Integer.hashCode(this.newHeight) + F$$ExternalSyntheticOutline0.m(this.newWidth, MetricSchema$$ExternalSyntheticOutline1.m(this.newY, MetricSchema$$ExternalSyntheticOutline1.m(this.newX, F$$ExternalSyntheticOutline0.m(this.previousHeight, F$$ExternalSyntheticOutline0.m(this.previousWidth, MetricSchema$$ExternalSyntheticOutline1.m(this.previousY, MetricSchema$$ExternalSyntheticOutline1.m(this.previousX, (this.action.hashCode() + (Integer.hashCode(this.id) * 31)) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        int i2 = this.id;
        Action action = this.action;
        float f2 = this.previousX;
        float f3 = this.previousY;
        int i3 = this.previousWidth;
        int i4 = this.previousHeight;
        float f4 = this.newX;
        float f5 = this.newY;
        int i5 = this.newWidth;
        int i6 = this.newHeight;
        StringBuilder sb = new StringBuilder("Edit(id=");
        sb.append(i2);
        sb.append(", action=");
        sb.append(action);
        sb.append(", previousX=");
        GraphLocation$$ExternalSyntheticOutline0.m(sb, f2, ", previousY=", f3, ", previousWidth=");
        MetricSchema$$ExternalSyntheticOutline1.m(i3, i4, ", previousHeight=", ", newX=", sb);
        GraphLocation$$ExternalSyntheticOutline0.m(sb, f4, ", newY=", f5, ", newWidth=");
        return BackEventCompat$$ExternalSyntheticOutline3.m(i5, i6, ", newHeight=", CrashDetailKeys.CLOSED_PARENTHESIS, sb);
    }
}

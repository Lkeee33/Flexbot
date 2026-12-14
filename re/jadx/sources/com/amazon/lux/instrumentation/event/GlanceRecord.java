package com.amazon.lux.instrumentation.event;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.runtime.ReactInstance$$ExternalSyntheticLambda1;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GlanceRecord.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/lux/instrumentation/event/GlanceRecord;", "", ViewProps.POSITION, "", GlanceViewTracker.JSON_KEY_ITEM_ID, "", "itemType", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getPosition", "()I", "getItemId", "()Ljava/lang/String;", "getItemType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "LuxAndroidMobileAnalytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GlanceRecord {
    private final String itemId;
    private final String itemType;
    private final int position;

    public GlanceRecord(int i2, String itemId, String itemType) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        this.position = i2;
        this.itemId = itemId;
        this.itemType = itemType;
    }

    public static /* synthetic */ GlanceRecord copy$default(GlanceRecord glanceRecord, int i2, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = glanceRecord.position;
        }
        if ((i3 & 2) != 0) {
            str = glanceRecord.itemId;
        }
        if ((i3 & 4) != 0) {
            str2 = glanceRecord.itemType;
        }
        return glanceRecord.copy(i2, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getItemType() {
        return this.itemType;
    }

    public final GlanceRecord copy(int position, String itemId, String itemType) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        return new GlanceRecord(position, itemId, itemType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlanceRecord)) {
            return false;
        }
        GlanceRecord glanceRecord = (GlanceRecord) other;
        return this.position == glanceRecord.position && Intrinsics.areEqual(this.itemId, glanceRecord.itemId) && Intrinsics.areEqual(this.itemType, glanceRecord.itemType);
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final int getPosition() {
        return this.position;
    }

    public int hashCode() {
        return this.itemType.hashCode() + c$$ExternalSyntheticOutline0.m(Integer.hashCode(this.position) * 31, 31, this.itemId);
    }

    public String toString() {
        int i2 = this.position;
        String str = this.itemId;
        return G$$ExternalSyntheticOutline0.m(ReactInstance$$ExternalSyntheticLambda1.m(i2, "GlanceRecord(position=", ", itemId=", str, ", itemType="), this.itemType, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

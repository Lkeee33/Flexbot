package com.amazon.rabbit.android.texttranslation.business;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextTranslationContract.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/business/RawTextItem;", "", "text", "", RabbitGeoStudioLaunchContext.PARAM_ENTITY_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getEntityId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RawTextItem {
    private final String entityId;
    private final String text;

    public RawTextItem(String text, String entityId) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(entityId, "entityId");
        this.text = text;
        this.entityId = entityId;
    }

    public static /* synthetic */ RawTextItem copy$default(RawTextItem rawTextItem, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rawTextItem.text;
        }
        if ((i2 & 2) != 0) {
            str2 = rawTextItem.entityId;
        }
        return rawTextItem.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    public final RawTextItem copy(String text, String entityId) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(entityId, "entityId");
        return new RawTextItem(text, entityId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RawTextItem)) {
            return false;
        }
        RawTextItem rawTextItem = (RawTextItem) other;
        return Intrinsics.areEqual(this.text, rawTextItem.text) && Intrinsics.areEqual(this.entityId, rawTextItem.entityId);
    }

    public final String getEntityId() {
        return this.entityId;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return this.entityId.hashCode() + (this.text.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("RawTextItem(text=", this.text, ", entityId=", this.entityId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

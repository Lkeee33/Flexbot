package com.amazon.rabbit.android.texttranslation.business.model;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfiguration;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import com.google.gson.annotations.SerializedName;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: TranslationRequestMetaData.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/business/model/TranslationRequestMetaData;", "", BaseTexMexInfoProvider.CLIENT_ID, "", MetricsConfiguration.DEVICE_LANGUAGE, "sourceLanguage", RabbitGeoStudioLaunchContext.PARAM_ENTITY_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClientId", "()Ljava/lang/String;", "getDeviceLanguage", "getSourceLanguage", "getEntityId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TranslationRequestMetaData {
    private final String clientId;

    @SerializedName(TypedValues.AttributesType.S_TARGET)
    private final String deviceLanguage;
    private final String entityId;

    @SerializedName("source")
    private final String sourceLanguage;

    public TranslationRequestMetaData(String clientId, String deviceLanguage, String sourceLanguage, String entityId) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(deviceLanguage, "deviceLanguage");
        Intrinsics.checkNotNullParameter(sourceLanguage, "sourceLanguage");
        Intrinsics.checkNotNullParameter(entityId, "entityId");
        this.clientId = clientId;
        this.deviceLanguage = deviceLanguage;
        this.sourceLanguage = sourceLanguage;
        this.entityId = entityId;
    }

    public /* synthetic */ TranslationRequestMetaData(String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? "auto" : str3, str4);
    }

    public static /* synthetic */ TranslationRequestMetaData copy$default(TranslationRequestMetaData translationRequestMetaData, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = translationRequestMetaData.clientId;
        }
        if ((i2 & 2) != 0) {
            str2 = translationRequestMetaData.deviceLanguage;
        }
        if ((i2 & 4) != 0) {
            str3 = translationRequestMetaData.sourceLanguage;
        }
        if ((i2 & 8) != 0) {
            str4 = translationRequestMetaData.entityId;
        }
        return translationRequestMetaData.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceLanguage() {
        return this.deviceLanguage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSourceLanguage() {
        return this.sourceLanguage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    public final TranslationRequestMetaData copy(String clientId, String deviceLanguage, String sourceLanguage, String entityId) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(deviceLanguage, "deviceLanguage");
        Intrinsics.checkNotNullParameter(sourceLanguage, "sourceLanguage");
        Intrinsics.checkNotNullParameter(entityId, "entityId");
        return new TranslationRequestMetaData(clientId, deviceLanguage, sourceLanguage, entityId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranslationRequestMetaData)) {
            return false;
        }
        TranslationRequestMetaData translationRequestMetaData = (TranslationRequestMetaData) other;
        return Intrinsics.areEqual(this.clientId, translationRequestMetaData.clientId) && Intrinsics.areEqual(this.deviceLanguage, translationRequestMetaData.deviceLanguage) && Intrinsics.areEqual(this.sourceLanguage, translationRequestMetaData.sourceLanguage) && Intrinsics.areEqual(this.entityId, translationRequestMetaData.entityId);
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getDeviceLanguage() {
        return this.deviceLanguage;
    }

    public final String getEntityId() {
        return this.entityId;
    }

    public final String getSourceLanguage() {
        return this.sourceLanguage;
    }

    public int hashCode() {
        return this.entityId.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.clientId.hashCode() * 31, 31, this.deviceLanguage), 31, this.sourceLanguage);
    }

    public String toString() {
        String str = this.clientId;
        String str2 = this.deviceLanguage;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("TranslationRequestMetaData(clientId=", str, ", deviceLanguage=", str2, ", sourceLanguage="), this.sourceLanguage, ", entityId=", this.entityId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

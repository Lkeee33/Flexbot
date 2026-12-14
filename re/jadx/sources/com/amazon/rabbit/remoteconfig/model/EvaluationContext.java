package com.amazon.rabbit.remoteconfig.model;

import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.core.app.FrameMetricsAggregator;
import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.issuecenter.model.Question$$ExternalSyntheticLambda1;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: EvaluationContext.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002:;B}\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r¢\u0006\u0004\b\u000e\u0010\u000fB\u0081\u0001\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000e\u0010\u0014J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0015\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\u0084\u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\rHÆ\u0001¢\u0006\u0002\u0010,J\u0014\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00100\u001a\u00020\u0011HÖ\u0081\u0004J\n\u00101\u001a\u00020\u0003HÖ\u0081\u0004J%\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0001¢\u0006\u0002\b9R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006<"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/model/EvaluationContext;", "", "isoCountryCode", "", "serviceRegionId", ShipperContainerMessagePayload.SERVICE_AREA_ID, "appVersion", "deviceModel", "deviceManufacturer", "minimumOSVersion", "minimumRAMSize", "", MadsConstants.JSON_CUSTOM_ATTRIBUTES, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIsoCountryCode", "()Ljava/lang/String;", "getServiceRegionId", "getServiceAreaId", "getAppVersion", "getDeviceModel", "getDeviceManufacturer", "getMinimumOSVersion", "getMinimumRAMSize", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCustomAttributes", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;)Lcom/amazon/rabbit/remoteconfig/model/EvaluationContext;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$appconfig_public_release", "$serializer", "Companion", "appconfig-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class EvaluationContext {
    private final String appVersion;
    private final Map<String, String> customAttributes;
    private final String deviceManufacturer;
    private final String deviceModel;
    private final String isoCountryCode;
    private final String minimumOSVersion;
    private final Double minimumRAMSize;
    private final String serviceAreaId;
    private final String serviceRegionId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new Question$$ExternalSyntheticLambda1(7))};

    /* JADX INFO: compiled from: EvaluationContext.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/model/EvaluationContext$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/rabbit/remoteconfig/model/EvaluationContext;", "appconfig-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<EvaluationContext> serializer() {
            return EvaluationContext$$serializer.INSTANCE;
        }
    }

    public EvaluationContext() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Double) null, (Map) null, FrameMetricsAggregator.EVERY_DURATION, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ EvaluationContext(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, Double d2, Map map, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i2 & 1) == 0) {
            this.isoCountryCode = null;
        } else {
            this.isoCountryCode = str;
        }
        if ((i2 & 2) == 0) {
            this.serviceRegionId = null;
        } else {
            this.serviceRegionId = str2;
        }
        if ((i2 & 4) == 0) {
            this.serviceAreaId = null;
        } else {
            this.serviceAreaId = str3;
        }
        if ((i2 & 8) == 0) {
            this.appVersion = null;
        } else {
            this.appVersion = str4;
        }
        if ((i2 & 16) == 0) {
            this.deviceModel = null;
        } else {
            this.deviceModel = str5;
        }
        if ((i2 & 32) == 0) {
            this.deviceManufacturer = null;
        } else {
            this.deviceManufacturer = str6;
        }
        if ((i2 & 64) == 0) {
            this.minimumOSVersion = null;
        } else {
            this.minimumOSVersion = str7;
        }
        if ((i2 & 128) == 0) {
            this.minimumRAMSize = null;
        } else {
            this.minimumRAMSize = d2;
        }
        if ((i2 & 256) == 0) {
            this.customAttributes = MapsKt__MapsKt.emptyMap();
        } else {
            this.customAttributes = map;
        }
    }

    public EvaluationContext(String str, String str2, String str3, String str4, String str5, String str6, String str7, Double d2, Map<String, String> customAttributes) {
        Intrinsics.checkNotNullParameter(customAttributes, "customAttributes");
        this.isoCountryCode = str;
        this.serviceRegionId = str2;
        this.serviceAreaId = str3;
        this.appVersion = str4;
        this.deviceModel = str5;
        this.deviceManufacturer = str6;
        this.minimumOSVersion = str7;
        this.minimumRAMSize = d2;
        this.customAttributes = customAttributes;
    }

    public /* synthetic */ EvaluationContext(String str, String str2, String str3, String str4, String str5, String str6, String str7, Double d2, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7, (i2 & 128) != 0 ? null : d2, (i2 & 256) != 0 ? MapsKt__MapsKt.emptyMap() : map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        return new LinkedHashMapSerializer(stringSerializer, stringSerializer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EvaluationContext copy$default(EvaluationContext evaluationContext, String str, String str2, String str3, String str4, String str5, String str6, String str7, Double d2, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = evaluationContext.isoCountryCode;
        }
        if ((i2 & 2) != 0) {
            str2 = evaluationContext.serviceRegionId;
        }
        if ((i2 & 4) != 0) {
            str3 = evaluationContext.serviceAreaId;
        }
        if ((i2 & 8) != 0) {
            str4 = evaluationContext.appVersion;
        }
        if ((i2 & 16) != 0) {
            str5 = evaluationContext.deviceModel;
        }
        if ((i2 & 32) != 0) {
            str6 = evaluationContext.deviceManufacturer;
        }
        if ((i2 & 64) != 0) {
            str7 = evaluationContext.minimumOSVersion;
        }
        if ((i2 & 128) != 0) {
            d2 = evaluationContext.minimumRAMSize;
        }
        if ((i2 & 256) != 0) {
            map = evaluationContext.customAttributes;
        }
        Double d3 = d2;
        Map map2 = map;
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return evaluationContext.copy(str, str2, str11, str4, str10, str8, str9, d3, map2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$appconfig_public_release(EvaluationContext self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.isoCountryCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.isoCountryCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.serviceRegionId != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.serviceRegionId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.serviceAreaId != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.serviceAreaId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.appVersion != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.appVersion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.deviceModel != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.deviceModel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.deviceManufacturer != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.deviceManufacturer);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.minimumOSVersion != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.minimumOSVersion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.minimumRAMSize != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, DoubleSerializer.INSTANCE, self.minimumRAMSize);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && Intrinsics.areEqual(self.customAttributes, MapsKt__MapsKt.emptyMap())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.customAttributes);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIsoCountryCode() {
        return this.isoCountryCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getServiceRegionId() {
        return this.serviceRegionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDeviceManufacturer() {
        return this.deviceManufacturer;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMinimumOSVersion() {
        return this.minimumOSVersion;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getMinimumRAMSize() {
        return this.minimumRAMSize;
    }

    public final Map<String, String> component9() {
        return this.customAttributes;
    }

    public final EvaluationContext copy(String isoCountryCode, String serviceRegionId, String serviceAreaId, String appVersion, String deviceModel, String deviceManufacturer, String minimumOSVersion, Double minimumRAMSize, Map<String, String> customAttributes) {
        Intrinsics.checkNotNullParameter(customAttributes, "customAttributes");
        return new EvaluationContext(isoCountryCode, serviceRegionId, serviceAreaId, appVersion, deviceModel, deviceManufacturer, minimumOSVersion, minimumRAMSize, customAttributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvaluationContext)) {
            return false;
        }
        EvaluationContext evaluationContext = (EvaluationContext) other;
        return Intrinsics.areEqual(this.isoCountryCode, evaluationContext.isoCountryCode) && Intrinsics.areEqual(this.serviceRegionId, evaluationContext.serviceRegionId) && Intrinsics.areEqual(this.serviceAreaId, evaluationContext.serviceAreaId) && Intrinsics.areEqual(this.appVersion, evaluationContext.appVersion) && Intrinsics.areEqual(this.deviceModel, evaluationContext.deviceModel) && Intrinsics.areEqual(this.deviceManufacturer, evaluationContext.deviceManufacturer) && Intrinsics.areEqual(this.minimumOSVersion, evaluationContext.minimumOSVersion) && Intrinsics.areEqual((Object) this.minimumRAMSize, (Object) evaluationContext.minimumRAMSize) && Intrinsics.areEqual(this.customAttributes, evaluationContext.customAttributes);
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final Map<String, String> getCustomAttributes() {
        return this.customAttributes;
    }

    public final String getDeviceManufacturer() {
        return this.deviceManufacturer;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final String getIsoCountryCode() {
        return this.isoCountryCode;
    }

    public final String getMinimumOSVersion() {
        return this.minimumOSVersion;
    }

    public final Double getMinimumRAMSize() {
        return this.minimumRAMSize;
    }

    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    public final String getServiceRegionId() {
        return this.serviceRegionId;
    }

    public int hashCode() {
        String str = this.isoCountryCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.serviceRegionId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.serviceAreaId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.appVersion;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deviceModel;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.deviceManufacturer;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.minimumOSVersion;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Double d2 = this.minimumRAMSize;
        return this.customAttributes.hashCode() + ((iHashCode7 + (d2 != null ? d2.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.isoCountryCode;
        String str2 = this.serviceRegionId;
        String str3 = this.serviceAreaId;
        String str4 = this.appVersion;
        String str5 = this.deviceModel;
        String str6 = this.deviceManufacturer;
        String str7 = this.minimumOSVersion;
        Double d2 = this.minimumRAMSize;
        Map<String, String> map = this.customAttributes;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("EvaluationContext(isoCountryCode=", str, ", serviceRegionId=", str2, ", serviceAreaId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", appVersion=", str4, ", deviceModel=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", deviceManufacturer=", str6, ", minimumOSVersion=");
        sbM.append(str7);
        sbM.append(", minimumRAMSize=");
        sbM.append(d2);
        sbM.append(", customAttributes=");
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, map, sbM);
    }
}

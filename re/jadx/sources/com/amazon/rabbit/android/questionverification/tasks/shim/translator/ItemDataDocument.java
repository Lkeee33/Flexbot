package com.amazon.rabbit.android.questionverification.tasks.shim.translator;

import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemVerificationShimTranslationModels.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÑ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0017HÆ\u0003Jù\u0001\u0010C\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0017HÆ\u0001J\u0014\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010G\u001a\u00020HHÖ\u0081\u0004J\n\u0010I\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001bR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001bR\u001f\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u0006J"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/ItemDataDocument;", "", "serialNumber", "", "serialNumberPlaceholder", "model", "imei", DeviceInformationInspector.MEMORY, "productTitle", "brandName", "ptd", MetricsConfigurationConstants.SIZE_KEY, "type", "subType", "processor", "channel", "Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/ShipmentChannel;", "operatingSystem", "exchangeVerificationCode", "exchangeVerificationSuccessCode", "checkoutVerificationRequestId", "checkoutVerificationVersion", "optionValueByOptionPlaceholderMap", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/ShipmentChannel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getSerialNumber", "()Ljava/lang/String;", "getSerialNumberPlaceholder", "getModel", "getImei", "getMemory", "getProductTitle", "getBrandName", "getPtd", "getSize", "getType", "getSubType", "getProcessor", "getChannel", "()Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/ShipmentChannel;", "getOperatingSystem", "getExchangeVerificationCode", "getExchangeVerificationSuccessCode", "getCheckoutVerificationRequestId", "getCheckoutVerificationVersion", "getOptionValueByOptionPlaceholderMap", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ItemDataDocument {
    private final String brandName;
    private final ShipmentChannel channel;
    private final String checkoutVerificationRequestId;
    private final String checkoutVerificationVersion;
    private final String exchangeVerificationCode;
    private final String exchangeVerificationSuccessCode;
    private final String imei;
    private final String memory;
    private final String model;
    private final String operatingSystem;
    private final Map<String, String> optionValueByOptionPlaceholderMap;
    private final String processor;
    private final String productTitle;
    private final String ptd;
    private final String serialNumber;
    private final String serialNumberPlaceholder;
    private final String size;
    private final String subType;
    private final String type;

    public ItemDataDocument(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, ShipmentChannel shipmentChannel, String str13, String str14, String str15, String str16, String str17, Map<String, String> map) {
        this.serialNumber = str;
        this.serialNumberPlaceholder = str2;
        this.model = str3;
        this.imei = str4;
        this.memory = str5;
        this.productTitle = str6;
        this.brandName = str7;
        this.ptd = str8;
        this.size = str9;
        this.type = str10;
        this.subType = str11;
        this.processor = str12;
        this.channel = shipmentChannel;
        this.operatingSystem = str13;
        this.exchangeVerificationCode = str14;
        this.exchangeVerificationSuccessCode = str15;
        this.checkoutVerificationRequestId = str16;
        this.checkoutVerificationVersion = str17;
        this.optionValueByOptionPlaceholderMap = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItemDataDocument copy$default(ItemDataDocument itemDataDocument, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, ShipmentChannel shipmentChannel, String str13, String str14, String str15, String str16, String str17, Map map, int i2, Object obj) {
        Map map2;
        String str18;
        String str19 = (i2 & 1) != 0 ? itemDataDocument.serialNumber : str;
        String str20 = (i2 & 2) != 0 ? itemDataDocument.serialNumberPlaceholder : str2;
        String str21 = (i2 & 4) != 0 ? itemDataDocument.model : str3;
        String str22 = (i2 & 8) != 0 ? itemDataDocument.imei : str4;
        String str23 = (i2 & 16) != 0 ? itemDataDocument.memory : str5;
        String str24 = (i2 & 32) != 0 ? itemDataDocument.productTitle : str6;
        String str25 = (i2 & 64) != 0 ? itemDataDocument.brandName : str7;
        String str26 = (i2 & 128) != 0 ? itemDataDocument.ptd : str8;
        String str27 = (i2 & 256) != 0 ? itemDataDocument.size : str9;
        String str28 = (i2 & 512) != 0 ? itemDataDocument.type : str10;
        String str29 = (i2 & 1024) != 0 ? itemDataDocument.subType : str11;
        String str30 = (i2 & 2048) != 0 ? itemDataDocument.processor : str12;
        ShipmentChannel shipmentChannel2 = (i2 & 4096) != 0 ? itemDataDocument.channel : shipmentChannel;
        String str31 = (i2 & 8192) != 0 ? itemDataDocument.operatingSystem : str13;
        String str32 = str19;
        String str33 = (i2 & 16384) != 0 ? itemDataDocument.exchangeVerificationCode : str14;
        String str34 = (i2 & 32768) != 0 ? itemDataDocument.exchangeVerificationSuccessCode : str15;
        String str35 = (i2 & 65536) != 0 ? itemDataDocument.checkoutVerificationRequestId : str16;
        String str36 = (i2 & 131072) != 0 ? itemDataDocument.checkoutVerificationVersion : str17;
        if ((i2 & 262144) != 0) {
            str18 = str36;
            map2 = itemDataDocument.optionValueByOptionPlaceholderMap;
        } else {
            map2 = map;
            str18 = str36;
        }
        return itemDataDocument.copy(str32, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, shipmentChannel2, str31, str33, str34, str35, str18, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSerialNumber() {
        return this.serialNumber;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSubType() {
        return this.subType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getProcessor() {
        return this.processor;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final ShipmentChannel getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getOperatingSystem() {
        return this.operatingSystem;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getExchangeVerificationCode() {
        return this.exchangeVerificationCode;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getExchangeVerificationSuccessCode() {
        return this.exchangeVerificationSuccessCode;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getCheckoutVerificationRequestId() {
        return this.checkoutVerificationRequestId;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getCheckoutVerificationVersion() {
        return this.checkoutVerificationVersion;
    }

    public final Map<String, String> component19() {
        return this.optionValueByOptionPlaceholderMap;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSerialNumberPlaceholder() {
        return this.serialNumberPlaceholder;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImei() {
        return this.imei;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMemory() {
        return this.memory;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProductTitle() {
        return this.productTitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBrandName() {
        return this.brandName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPtd() {
        return this.ptd;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSize() {
        return this.size;
    }

    public final ItemDataDocument copy(String serialNumber, String serialNumberPlaceholder, String model, String imei, String memory, String productTitle, String brandName, String ptd, String size, String type, String subType, String processor, ShipmentChannel channel, String operatingSystem, String exchangeVerificationCode, String exchangeVerificationSuccessCode, String checkoutVerificationRequestId, String checkoutVerificationVersion, Map<String, String> optionValueByOptionPlaceholderMap) {
        return new ItemDataDocument(serialNumber, serialNumberPlaceholder, model, imei, memory, productTitle, brandName, ptd, size, type, subType, processor, channel, operatingSystem, exchangeVerificationCode, exchangeVerificationSuccessCode, checkoutVerificationRequestId, checkoutVerificationVersion, optionValueByOptionPlaceholderMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemDataDocument)) {
            return false;
        }
        ItemDataDocument itemDataDocument = (ItemDataDocument) other;
        return Intrinsics.areEqual(this.serialNumber, itemDataDocument.serialNumber) && Intrinsics.areEqual(this.serialNumberPlaceholder, itemDataDocument.serialNumberPlaceholder) && Intrinsics.areEqual(this.model, itemDataDocument.model) && Intrinsics.areEqual(this.imei, itemDataDocument.imei) && Intrinsics.areEqual(this.memory, itemDataDocument.memory) && Intrinsics.areEqual(this.productTitle, itemDataDocument.productTitle) && Intrinsics.areEqual(this.brandName, itemDataDocument.brandName) && Intrinsics.areEqual(this.ptd, itemDataDocument.ptd) && Intrinsics.areEqual(this.size, itemDataDocument.size) && Intrinsics.areEqual(this.type, itemDataDocument.type) && Intrinsics.areEqual(this.subType, itemDataDocument.subType) && Intrinsics.areEqual(this.processor, itemDataDocument.processor) && this.channel == itemDataDocument.channel && Intrinsics.areEqual(this.operatingSystem, itemDataDocument.operatingSystem) && Intrinsics.areEqual(this.exchangeVerificationCode, itemDataDocument.exchangeVerificationCode) && Intrinsics.areEqual(this.exchangeVerificationSuccessCode, itemDataDocument.exchangeVerificationSuccessCode) && Intrinsics.areEqual(this.checkoutVerificationRequestId, itemDataDocument.checkoutVerificationRequestId) && Intrinsics.areEqual(this.checkoutVerificationVersion, itemDataDocument.checkoutVerificationVersion) && Intrinsics.areEqual(this.optionValueByOptionPlaceholderMap, itemDataDocument.optionValueByOptionPlaceholderMap);
    }

    public final String getBrandName() {
        return this.brandName;
    }

    public final ShipmentChannel getChannel() {
        return this.channel;
    }

    public final String getCheckoutVerificationRequestId() {
        return this.checkoutVerificationRequestId;
    }

    public final String getCheckoutVerificationVersion() {
        return this.checkoutVerificationVersion;
    }

    public final String getExchangeVerificationCode() {
        return this.exchangeVerificationCode;
    }

    public final String getExchangeVerificationSuccessCode() {
        return this.exchangeVerificationSuccessCode;
    }

    public final String getImei() {
        return this.imei;
    }

    public final String getMemory() {
        return this.memory;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getOperatingSystem() {
        return this.operatingSystem;
    }

    public final Map<String, String> getOptionValueByOptionPlaceholderMap() {
        return this.optionValueByOptionPlaceholderMap;
    }

    public final String getProcessor() {
        return this.processor;
    }

    public final String getProductTitle() {
        return this.productTitle;
    }

    public final String getPtd() {
        return this.ptd;
    }

    public final String getSerialNumber() {
        return this.serialNumber;
    }

    public final String getSerialNumberPlaceholder() {
        return this.serialNumberPlaceholder;
    }

    public final String getSize() {
        return this.size;
    }

    public final String getSubType() {
        return this.subType;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.serialNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.serialNumberPlaceholder;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.model;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.imei;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.memory;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.productTitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.brandName;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.ptd;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.size;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.type;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.subType;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.processor;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        ShipmentChannel shipmentChannel = this.channel;
        int iHashCode13 = (iHashCode12 + (shipmentChannel == null ? 0 : shipmentChannel.hashCode())) * 31;
        String str13 = this.operatingSystem;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.exchangeVerificationCode;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.exchangeVerificationSuccessCode;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.checkoutVerificationRequestId;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.checkoutVerificationVersion;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        Map<String, String> map = this.optionValueByOptionPlaceholderMap;
        return iHashCode18 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        String str = this.serialNumber;
        String str2 = this.serialNumberPlaceholder;
        String str3 = this.model;
        String str4 = this.imei;
        String str5 = this.memory;
        String str6 = this.productTitle;
        String str7 = this.brandName;
        String str8 = this.ptd;
        String str9 = this.size;
        String str10 = this.type;
        String str11 = this.subType;
        String str12 = this.processor;
        ShipmentChannel shipmentChannel = this.channel;
        String str13 = this.operatingSystem;
        String str14 = this.exchangeVerificationCode;
        String str15 = this.exchangeVerificationSuccessCode;
        String str16 = this.checkoutVerificationRequestId;
        String str17 = this.checkoutVerificationVersion;
        Map<String, String> map = this.optionValueByOptionPlaceholderMap;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ItemDataDocument(serialNumber=", str, ", serialNumberPlaceholder=", str2, ", model=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", imei=", str4, ", memory=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", productTitle=", str6, ", brandName=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str7, ", ptd=", str8, ", size=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str9, ", type=", str10, ", subType=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str11, ", processor=", str12, ", channel=");
        sbM.append(shipmentChannel);
        sbM.append(", operatingSystem=");
        sbM.append(str13);
        sbM.append(", exchangeVerificationCode=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str14, ", exchangeVerificationSuccessCode=", str15, ", checkoutVerificationRequestId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str16, ", checkoutVerificationVersion=", str17, ", optionValueByOptionPlaceholderMap=");
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, map, sbM);
    }
}

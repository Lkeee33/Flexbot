package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util;

import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteEWCCodeOptions.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0010\u001a\u00020\u0011J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/WasteSelectEWCFormConfig;", "", FeedbackDaoConstants.COL_ADDRESS_TYPE, "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/AddressType;", "ewcCode", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/EWCCode;", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/AddressType;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/EWCCode;)V", "getAddressType", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/AddressType;", "setAddressType", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/AddressType;)V", "getEwcCode", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/EWCCode;", "setEwcCode", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/EWCCode;)V", "ready", "", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WasteSelectEWCFormConfig {
    private AddressType addressType;
    private EWCCode ewcCode;

    public WasteSelectEWCFormConfig(AddressType addressType, EWCCode eWCCode) {
        this.addressType = addressType;
        this.ewcCode = eWCCode;
    }

    public static /* synthetic */ WasteSelectEWCFormConfig copy$default(WasteSelectEWCFormConfig wasteSelectEWCFormConfig, AddressType addressType, EWCCode eWCCode, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            addressType = wasteSelectEWCFormConfig.addressType;
        }
        if ((i2 & 2) != 0) {
            eWCCode = wasteSelectEWCFormConfig.ewcCode;
        }
        return wasteSelectEWCFormConfig.copy(addressType, eWCCode);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AddressType getAddressType() {
        return this.addressType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EWCCode getEwcCode() {
        return this.ewcCode;
    }

    public final WasteSelectEWCFormConfig copy(AddressType addressType, EWCCode ewcCode) {
        return new WasteSelectEWCFormConfig(addressType, ewcCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WasteSelectEWCFormConfig)) {
            return false;
        }
        WasteSelectEWCFormConfig wasteSelectEWCFormConfig = (WasteSelectEWCFormConfig) other;
        return this.addressType == wasteSelectEWCFormConfig.addressType && Intrinsics.areEqual(this.ewcCode, wasteSelectEWCFormConfig.ewcCode);
    }

    public final AddressType getAddressType() {
        return this.addressType;
    }

    public final EWCCode getEwcCode() {
        return this.ewcCode;
    }

    public int hashCode() {
        AddressType addressType = this.addressType;
        int iHashCode = (addressType == null ? 0 : addressType.hashCode()) * 31;
        EWCCode eWCCode = this.ewcCode;
        return iHashCode + (eWCCode != null ? eWCCode.hashCode() : 0);
    }

    public final boolean ready() {
        return (this.addressType == null || this.ewcCode == null) ? false : true;
    }

    public final void setAddressType(AddressType addressType) {
        this.addressType = addressType;
    }

    public final void setEwcCode(EWCCode eWCCode) {
        this.ewcCode = eWCCode;
    }

    public String toString() {
        return "WasteSelectEWCFormConfig(addressType=" + this.addressType + ", ewcCode=" + this.ewcCode + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

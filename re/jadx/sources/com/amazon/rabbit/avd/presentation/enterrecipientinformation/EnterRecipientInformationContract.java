package com.amazon.rabbit.avd.presentation.enterrecipientinformation;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.avd.business.models.RecipientInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterRecipientInformationContract.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/enterrecipientinformation/EnterRecipientInformationContract;", "", "minimumAgeRequired", "", "recipientInfo", "Lcom/amazon/rabbit/avd/business/models/RecipientInfo;", "requiredFields", "", "bornBeforeDate", "", "<init>", "(ILcom/amazon/rabbit/avd/business/models/RecipientInfo;Ljava/util/List;Ljava/lang/String;)V", "getMinimumAgeRequired", "()I", "getRecipientInfo", "()Lcom/amazon/rabbit/avd/business/models/RecipientInfo;", "getRequiredFields", "()Ljava/util/List;", "getBornBeforeDate", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EnterRecipientInformationContract {
    private final String bornBeforeDate;
    private final int minimumAgeRequired;
    private final RecipientInfo recipientInfo;
    private final List<RecipientInfo> requiredFields;

    public EnterRecipientInformationContract(int i2, RecipientInfo recipientInfo, List<RecipientInfo> list, String str) {
        this.minimumAgeRequired = i2;
        this.recipientInfo = recipientInfo;
        this.requiredFields = list;
        this.bornBeforeDate = str;
    }

    public /* synthetic */ EnterRecipientInformationContract(int i2, RecipientInfo recipientInfo, List list, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, recipientInfo, list, (i3 & 8) != 0 ? null : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EnterRecipientInformationContract copy$default(EnterRecipientInformationContract enterRecipientInformationContract, int i2, RecipientInfo recipientInfo, List list, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = enterRecipientInformationContract.minimumAgeRequired;
        }
        if ((i3 & 2) != 0) {
            recipientInfo = enterRecipientInformationContract.recipientInfo;
        }
        if ((i3 & 4) != 0) {
            list = enterRecipientInformationContract.requiredFields;
        }
        if ((i3 & 8) != 0) {
            str = enterRecipientInformationContract.bornBeforeDate;
        }
        return enterRecipientInformationContract.copy(i2, recipientInfo, list, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMinimumAgeRequired() {
        return this.minimumAgeRequired;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RecipientInfo getRecipientInfo() {
        return this.recipientInfo;
    }

    public final List<RecipientInfo> component3() {
        return this.requiredFields;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBornBeforeDate() {
        return this.bornBeforeDate;
    }

    public final EnterRecipientInformationContract copy(int minimumAgeRequired, RecipientInfo recipientInfo, List<RecipientInfo> requiredFields, String bornBeforeDate) {
        return new EnterRecipientInformationContract(minimumAgeRequired, recipientInfo, requiredFields, bornBeforeDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnterRecipientInformationContract)) {
            return false;
        }
        EnterRecipientInformationContract enterRecipientInformationContract = (EnterRecipientInformationContract) other;
        return this.minimumAgeRequired == enterRecipientInformationContract.minimumAgeRequired && Intrinsics.areEqual(this.recipientInfo, enterRecipientInformationContract.recipientInfo) && Intrinsics.areEqual(this.requiredFields, enterRecipientInformationContract.requiredFields) && Intrinsics.areEqual(this.bornBeforeDate, enterRecipientInformationContract.bornBeforeDate);
    }

    public final String getBornBeforeDate() {
        return this.bornBeforeDate;
    }

    public final int getMinimumAgeRequired() {
        return this.minimumAgeRequired;
    }

    public final RecipientInfo getRecipientInfo() {
        return this.recipientInfo;
    }

    public final List<RecipientInfo> getRequiredFields() {
        return this.requiredFields;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.minimumAgeRequired) * 31;
        RecipientInfo recipientInfo = this.recipientInfo;
        int iHashCode2 = (iHashCode + (recipientInfo == null ? 0 : recipientInfo.hashCode())) * 31;
        List<RecipientInfo> list = this.requiredFields;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.bornBeforeDate;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        int i2 = this.minimumAgeRequired;
        RecipientInfo recipientInfo = this.recipientInfo;
        List<RecipientInfo> list = this.requiredFields;
        String str = this.bornBeforeDate;
        StringBuilder sb = new StringBuilder("EnterRecipientInformationContract(minimumAgeRequired=");
        sb.append(i2);
        sb.append(", recipientInfo=");
        sb.append(recipientInfo);
        sb.append(", requiredFields=");
        return FloatFloatMap$$ExternalSyntheticOutline0.m(", bornBeforeDate=", str, CrashDetailKeys.CLOSED_PARENTHESIS, sb, list);
    }
}

package com.amazon.rabbit.blockextension.extensionoffertoast;

import com.amazon.rds.alert.RDSAlertType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ExtensionOfferToastType.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/blockextension/extensionoffertoast/ExtensionOfferToastType;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "ERROR", "INFORMATIONAL", "rdsAlertType", "Lcom/amazon/rds/alert/RDSAlertType;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ExtensionOfferToastType {
    SUCCESS,
    ERROR,
    INFORMATIONAL;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: ExtensionOfferToastType.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExtensionOfferToastType.values().length];
            try {
                iArr[ExtensionOfferToastType.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExtensionOfferToastType.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExtensionOfferToastType.INFORMATIONAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<ExtensionOfferToastType> getEntries() {
        return $ENTRIES;
    }

    public final RDSAlertType rdsAlertType() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return RDSAlertType.Success;
        }
        if (i2 == 2) {
            return RDSAlertType.Error;
        }
        if (i2 == 3) {
            return RDSAlertType.Informational;
        }
        throw new NoWhenBranchMatchedException();
    }
}

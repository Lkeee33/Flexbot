package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wasteselectewcform;

import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.WasteSelectEWCFormConfig;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteSelectEWCFormInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormCommand;", "", "<init>", "()V", "DelegateHelpOptionClicked", "FinishWasteDetails", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormCommand$DelegateHelpOptionClicked;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormCommand$FinishWasteDetails;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WasteSelectEWCFormCommand {

    /* JADX INFO: compiled from: WasteSelectEWCFormInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormCommand$DelegateHelpOptionClicked;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormCommand;", "tag", "", "<init>", "(Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DelegateHelpOptionClicked extends WasteSelectEWCFormCommand {
        private final String tag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DelegateHelpOptionClicked(String tag) {
            super(null);
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.tag = tag;
        }

        public static /* synthetic */ DelegateHelpOptionClicked copy$default(DelegateHelpOptionClicked delegateHelpOptionClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = delegateHelpOptionClicked.tag;
            }
            return delegateHelpOptionClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        public final DelegateHelpOptionClicked copy(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            return new DelegateHelpOptionClicked(tag);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DelegateHelpOptionClicked) && Intrinsics.areEqual(this.tag, ((DelegateHelpOptionClicked) other).tag);
        }

        public final String getTag() {
            return this.tag;
        }

        public int hashCode() {
            return this.tag.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("DelegateHelpOptionClicked(tag=", this.tag, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: WasteSelectEWCFormInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormCommand$FinishWasteDetails;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormCommand;", "response", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/WasteSelectEWCFormConfig;", "onDemandOverride", "", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/WasteSelectEWCFormConfig;Z)V", "getResponse", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/WasteSelectEWCFormConfig;", "getOnDemandOverride", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FinishWasteDetails extends WasteSelectEWCFormCommand {
        private final boolean onDemandOverride;
        private final WasteSelectEWCFormConfig response;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FinishWasteDetails(WasteSelectEWCFormConfig response, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(response, "response");
            this.response = response;
            this.onDemandOverride = z2;
        }

        public static /* synthetic */ FinishWasteDetails copy$default(FinishWasteDetails finishWasteDetails, WasteSelectEWCFormConfig wasteSelectEWCFormConfig, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                wasteSelectEWCFormConfig = finishWasteDetails.response;
            }
            if ((i2 & 2) != 0) {
                z2 = finishWasteDetails.onDemandOverride;
            }
            return finishWasteDetails.copy(wasteSelectEWCFormConfig, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final WasteSelectEWCFormConfig getResponse() {
            return this.response;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getOnDemandOverride() {
            return this.onDemandOverride;
        }

        public final FinishWasteDetails copy(WasteSelectEWCFormConfig response, boolean onDemandOverride) {
            Intrinsics.checkNotNullParameter(response, "response");
            return new FinishWasteDetails(response, onDemandOverride);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FinishWasteDetails)) {
                return false;
            }
            FinishWasteDetails finishWasteDetails = (FinishWasteDetails) other;
            return Intrinsics.areEqual(this.response, finishWasteDetails.response) && this.onDemandOverride == finishWasteDetails.onDemandOverride;
        }

        public final boolean getOnDemandOverride() {
            return this.onDemandOverride;
        }

        public final WasteSelectEWCFormConfig getResponse() {
            return this.response;
        }

        public int hashCode() {
            return Boolean.hashCode(this.onDemandOverride) + (this.response.hashCode() * 31);
        }

        public String toString() {
            return "FinishWasteDetails(response=" + this.response + ", onDemandOverride=" + this.onDemandOverride + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private WasteSelectEWCFormCommand() {
    }

    public /* synthetic */ WasteSelectEWCFormCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

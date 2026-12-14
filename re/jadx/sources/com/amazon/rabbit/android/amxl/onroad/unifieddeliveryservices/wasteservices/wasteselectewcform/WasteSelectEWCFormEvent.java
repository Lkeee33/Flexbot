package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wasteselectewcform;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteSelectEWCFormInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormEvent;", "", "<init>", "()V", "ScreenLaunched", "HelpOptionClicked", "EWasteFormTypeSelected", "ContinuePressed", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormEvent$ContinuePressed;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormEvent$EWasteFormTypeSelected;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormEvent$HelpOptionClicked;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormEvent$ScreenLaunched;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WasteSelectEWCFormEvent {

    /* JADX INFO: compiled from: WasteSelectEWCFormInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormEvent$ContinuePressed;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormEvent;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ContinuePressed extends WasteSelectEWCFormEvent {
        public static final ContinuePressed INSTANCE = new ContinuePressed();

        private ContinuePressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WasteSelectEWCFormInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormEvent$EWasteFormTypeSelected;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormEvent;", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "", "ewcCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAddress", "()Ljava/lang/String;", "getEwcCode", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class EWasteFormTypeSelected extends WasteSelectEWCFormEvent {
        private final String address;
        private final String ewcCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EWasteFormTypeSelected(String address, String ewcCode) {
            super(null);
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(ewcCode, "ewcCode");
            this.address = address;
            this.ewcCode = ewcCode;
        }

        public static /* synthetic */ EWasteFormTypeSelected copy$default(EWasteFormTypeSelected eWasteFormTypeSelected, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = eWasteFormTypeSelected.address;
            }
            if ((i2 & 2) != 0) {
                str2 = eWasteFormTypeSelected.ewcCode;
            }
            return eWasteFormTypeSelected.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAddress() {
            return this.address;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEwcCode() {
            return this.ewcCode;
        }

        public final EWasteFormTypeSelected copy(String address, String ewcCode) {
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(ewcCode, "ewcCode");
            return new EWasteFormTypeSelected(address, ewcCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EWasteFormTypeSelected)) {
                return false;
            }
            EWasteFormTypeSelected eWasteFormTypeSelected = (EWasteFormTypeSelected) other;
            return Intrinsics.areEqual(this.address, eWasteFormTypeSelected.address) && Intrinsics.areEqual(this.ewcCode, eWasteFormTypeSelected.ewcCode);
        }

        public final String getAddress() {
            return this.address;
        }

        public final String getEwcCode() {
            return this.ewcCode;
        }

        public int hashCode() {
            return this.ewcCode.hashCode() + (this.address.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("EWasteFormTypeSelected(address=", this.address, ", ewcCode=", this.ewcCode, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: WasteSelectEWCFormInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormEvent$HelpOptionClicked;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormEvent;", "tag", "", "<init>", "(Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HelpOptionClicked extends WasteSelectEWCFormEvent {
        private final String tag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HelpOptionClicked(String tag) {
            super(null);
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.tag = tag;
        }

        public static /* synthetic */ HelpOptionClicked copy$default(HelpOptionClicked helpOptionClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = helpOptionClicked.tag;
            }
            return helpOptionClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        public final HelpOptionClicked copy(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            return new HelpOptionClicked(tag);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HelpOptionClicked) && Intrinsics.areEqual(this.tag, ((HelpOptionClicked) other).tag);
        }

        public final String getTag() {
            return this.tag;
        }

        public int hashCode() {
            return this.tag.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("HelpOptionClicked(tag=", this.tag, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: WasteSelectEWCFormInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormEvent$ScreenLaunched;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteselectewcform/WasteSelectEWCFormEvent;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScreenLaunched extends WasteSelectEWCFormEvent {
        public static final ScreenLaunched INSTANCE = new ScreenLaunched();

        private ScreenLaunched() {
            super(null);
        }
    }

    private WasteSelectEWCFormEvent() {
    }

    public /* synthetic */ WasteSelectEWCFormEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

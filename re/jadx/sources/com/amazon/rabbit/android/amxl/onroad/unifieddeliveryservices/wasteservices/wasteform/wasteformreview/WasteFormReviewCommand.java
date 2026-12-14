package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wasteform.wasteformreview;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteFormReviewInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wasteformreview/WasteFormReviewCommand;", "", "<init>", "()V", "WasteFormCompleted", "WasteFormUnavailable", "GetSignature", "DelegateHelpOptionClicked", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wasteformreview/WasteFormReviewCommand$DelegateHelpOptionClicked;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wasteformreview/WasteFormReviewCommand$GetSignature;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wasteformreview/WasteFormReviewCommand$WasteFormCompleted;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wasteformreview/WasteFormReviewCommand$WasteFormUnavailable;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WasteFormReviewCommand {

    /* JADX INFO: compiled from: WasteFormReviewInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wasteformreview/WasteFormReviewCommand$DelegateHelpOptionClicked;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wasteformreview/WasteFormReviewCommand;", "tag", "", "<init>", "(Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DelegateHelpOptionClicked extends WasteFormReviewCommand {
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

    /* JADX INFO: compiled from: WasteFormReviewInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wasteformreview/WasteFormReviewCommand$GetSignature;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wasteformreview/WasteFormReviewCommand;", "identifier", "", "<init>", "(Ljava/lang/String;)V", "getIdentifier", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GetSignature extends WasteFormReviewCommand {
        private final String identifier;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetSignature(String identifier) {
            super(null);
            Intrinsics.checkNotNullParameter(identifier, "identifier");
            this.identifier = identifier;
        }

        public static /* synthetic */ GetSignature copy$default(GetSignature getSignature, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = getSignature.identifier;
            }
            return getSignature.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIdentifier() {
            return this.identifier;
        }

        public final GetSignature copy(String identifier) {
            Intrinsics.checkNotNullParameter(identifier, "identifier");
            return new GetSignature(identifier);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetSignature) && Intrinsics.areEqual(this.identifier, ((GetSignature) other).identifier);
        }

        public final String getIdentifier() {
            return this.identifier;
        }

        public int hashCode() {
            return this.identifier.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("GetSignature(identifier=", this.identifier, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: WasteFormReviewInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wasteformreview/WasteFormReviewCommand$WasteFormCompleted;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wasteformreview/WasteFormReviewCommand;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class WasteFormCompleted extends WasteFormReviewCommand {
        public static final WasteFormCompleted INSTANCE = new WasteFormCompleted();

        private WasteFormCompleted() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WasteFormReviewInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wasteformreview/WasteFormReviewCommand$WasteFormUnavailable;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wasteformreview/WasteFormReviewCommand;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class WasteFormUnavailable extends WasteFormReviewCommand {
        public static final WasteFormUnavailable INSTANCE = new WasteFormUnavailable();

        private WasteFormUnavailable() {
            super(null);
        }
    }

    private WasteFormReviewCommand() {
    }

    public /* synthetic */ WasteFormReviewCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package com.amazon.rabbit.business.nfcscan.nfclatecheckin;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NFCLateCheckinInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/nfclatecheckin/NFCLateCheckinViewState;", "", "<init>", "()V", "Display", "Lcom/amazon/rabbit/business/nfcscan/nfclatecheckin/NFCLateCheckinViewState$Display;", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NFCLateCheckinViewState {

    /* JADX INFO: compiled from: NFCLateCheckinInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/nfclatecheckin/NFCLateCheckinViewState$Display;", "Lcom/amazon/rabbit/business/nfcscan/nfclatecheckin/NFCLateCheckinViewState;", "primaryButtonText", "", "<init>", "(Ljava/lang/String;)V", "getPrimaryButtonText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Display extends NFCLateCheckinViewState {
        private final String primaryButtonText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Display(String primaryButtonText) {
            super(null);
            Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
            this.primaryButtonText = primaryButtonText;
        }

        public static /* synthetic */ Display copy$default(Display display, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = display.primaryButtonText;
            }
            return display.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPrimaryButtonText() {
            return this.primaryButtonText;
        }

        public final Display copy(String primaryButtonText) {
            Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
            return new Display(primaryButtonText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Display) && Intrinsics.areEqual(this.primaryButtonText, ((Display) other).primaryButtonText);
        }

        public final String getPrimaryButtonText() {
            return this.primaryButtonText;
        }

        public int hashCode() {
            return this.primaryButtonText.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Display(primaryButtonText=", this.primaryButtonText, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private NFCLateCheckinViewState() {
    }

    public /* synthetic */ NFCLateCheckinViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

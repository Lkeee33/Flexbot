package com.amazon.rabbit.android.dvic.presentation.drivertovehiclelegacy.scanvin;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanVINInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINViewState;", "", "<init>", "()V", "Setup", "Idle", "ShowAlert", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINViewState$Idle;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINViewState$Setup;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINViewState$ShowAlert;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanVINViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ScanVINInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINViewState$Idle;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Idle extends ScanVINViewState {
        public static final int $stable = 0;
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Idle);
        }

        public int hashCode() {
            return -285885760;
        }

        public String toString() {
            return "Idle";
        }
    }

    /* JADX INFO: compiled from: ScanVINInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINViewState$Setup;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends ScanVINViewState {
        public static final int $stable = 0;
        public static final Setup INSTANCE = new Setup();

        private Setup() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Setup);
        }

        public int hashCode() {
            return -263250671;
        }

        public String toString() {
            return "Setup";
        }
    }

    /* JADX INFO: compiled from: ScanVINInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINViewState$ShowAlert;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINViewState;", "title", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowAlert extends ScanVINViewState {
        public static final int $stable = 0;
        private final String message;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowAlert(String title, String message) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            this.title = title;
            this.message = message;
        }

        public static /* synthetic */ ShowAlert copy$default(ShowAlert showAlert, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = showAlert.title;
            }
            if ((i2 & 2) != 0) {
                str2 = showAlert.message;
            }
            return showAlert.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final ShowAlert copy(String title, String message) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            return new ShowAlert(title, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowAlert)) {
                return false;
            }
            ShowAlert showAlert = (ShowAlert) other;
            return Intrinsics.areEqual(this.title, showAlert.title) && Intrinsics.areEqual(this.message, showAlert.message);
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.message.hashCode() + (this.title.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("ShowAlert(title=", this.title, ", message=", this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ScanVINViewState() {
    }

    public /* synthetic */ ScanVINViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

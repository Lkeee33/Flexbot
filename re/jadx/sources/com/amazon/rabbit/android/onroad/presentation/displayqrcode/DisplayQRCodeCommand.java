package com.amazon.rabbit.android.onroad.presentation.displayqrcode;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand;", "", "<init>", "()V", "CreateBitmaps", "Complete", "IncreaseBrightness", "RestoreBrightness", "ToggleBackPress", "ShowQRCodeContent", "DismissQRCodeContent", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand$Complete;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand$CreateBitmaps;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand$DismissQRCodeContent;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand$IncreaseBrightness;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand$RestoreBrightness;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand$ShowQRCodeContent;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand$ToggleBackPress;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DisplayQRCodeCommand {

    /* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand$Complete;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand;", "action", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeAction;", "<init>", "(Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeAction;)V", "getAction$RabbitAndroidOnRoad_release", "()Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeAction;", "component1", "component1$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends DisplayQRCodeCommand {
        private final DisplayQRCodeAction action;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(DisplayQRCodeAction action) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, DisplayQRCodeAction displayQRCodeAction, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                displayQRCodeAction = complete.action;
            }
            return complete.copy(displayQRCodeAction);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
        public final DisplayQRCodeAction getAction() {
            return this.action;
        }

        public final Complete copy(DisplayQRCodeAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new Complete(action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && this.action == ((Complete) other).action;
        }

        public final DisplayQRCodeAction getAction$RabbitAndroidOnRoad_release() {
            return this.action;
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        public String toString() {
            return "Complete(action=" + this.action + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\nJ\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0004HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand$CreateBitmaps;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand;", "qrCodes", "", "", "<init>", "(Ljava/util/List;)V", "getQrCodes$RabbitAndroidOnRoad_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CreateBitmaps extends DisplayQRCodeCommand {
        private final List<String> qrCodes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreateBitmaps(List<String> qrCodes) {
            super(null);
            Intrinsics.checkNotNullParameter(qrCodes, "qrCodes");
            this.qrCodes = qrCodes;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CreateBitmaps copy$default(CreateBitmaps createBitmaps, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = createBitmaps.qrCodes;
            }
            return createBitmaps.copy(list);
        }

        public final List<String> component1$RabbitAndroidOnRoad_release() {
            return this.qrCodes;
        }

        public final CreateBitmaps copy(List<String> qrCodes) {
            Intrinsics.checkNotNullParameter(qrCodes, "qrCodes");
            return new CreateBitmaps(qrCodes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CreateBitmaps) && Intrinsics.areEqual(this.qrCodes, ((CreateBitmaps) other).qrCodes);
        }

        public final List<String> getQrCodes$RabbitAndroidOnRoad_release() {
            return this.qrCodes;
        }

        public int hashCode() {
            return this.qrCodes.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("CreateBitmaps(qrCodes=", CrashDetailKeys.CLOSED_PARENTHESIS, this.qrCodes);
        }
    }

    /* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand$DismissQRCodeContent;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DismissQRCodeContent extends DisplayQRCodeCommand {
        public static final DismissQRCodeContent INSTANCE = new DismissQRCodeContent();

        private DismissQRCodeContent() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand$IncreaseBrightness;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class IncreaseBrightness extends DisplayQRCodeCommand {
        public static final IncreaseBrightness INSTANCE = new IncreaseBrightness();

        private IncreaseBrightness() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand$RestoreBrightness;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RestoreBrightness extends DisplayQRCodeCommand {
        public static final RestoreBrightness INSTANCE = new RestoreBrightness();

        private RestoreBrightness() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\nJ\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0004HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand$ShowQRCodeContent;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand;", "qrCodes", "", "", "<init>", "(Ljava/util/List;)V", "getQrCodes$RabbitAndroidOnRoad_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowQRCodeContent extends DisplayQRCodeCommand {
        private final List<String> qrCodes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowQRCodeContent(List<String> qrCodes) {
            super(null);
            Intrinsics.checkNotNullParameter(qrCodes, "qrCodes");
            this.qrCodes = qrCodes;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ShowQRCodeContent copy$default(ShowQRCodeContent showQRCodeContent, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = showQRCodeContent.qrCodes;
            }
            return showQRCodeContent.copy(list);
        }

        public final List<String> component1$RabbitAndroidOnRoad_release() {
            return this.qrCodes;
        }

        public final ShowQRCodeContent copy(List<String> qrCodes) {
            Intrinsics.checkNotNullParameter(qrCodes, "qrCodes");
            return new ShowQRCodeContent(qrCodes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowQRCodeContent) && Intrinsics.areEqual(this.qrCodes, ((ShowQRCodeContent) other).qrCodes);
        }

        public final List<String> getQrCodes$RabbitAndroidOnRoad_release() {
            return this.qrCodes;
        }

        public int hashCode() {
            return this.qrCodes.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("ShowQRCodeContent(qrCodes=", CrashDetailKeys.CLOSED_PARENTHESIS, this.qrCodes);
        }
    }

    /* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand$ToggleBackPress;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ToggleBackPress extends DisplayQRCodeCommand {
        public static final ToggleBackPress INSTANCE = new ToggleBackPress();

        private ToggleBackPress() {
            super(null);
        }
    }

    private DisplayQRCodeCommand() {
    }

    public /* synthetic */ DisplayQRCodeCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

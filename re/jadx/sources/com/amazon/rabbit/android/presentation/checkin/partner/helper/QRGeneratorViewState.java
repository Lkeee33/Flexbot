package com.amazon.rabbit.android.presentation.checkin.partner.helper;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.util.ErrorAlertContext;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QRGeneratorInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/partner/helper/QRGeneratorViewState;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "instructionTitle", "getInstructionTitle", "instruction", "getInstruction", "Setup", "DisplayQRCode", "Lcom/amazon/rabbit/android/presentation/checkin/partner/helper/QRGeneratorViewState$DisplayQRCode;", "Lcom/amazon/rabbit/android/presentation/checkin/partner/helper/QRGeneratorViewState$Setup;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class QRGeneratorViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: QRGeneratorInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003JK\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/partner/helper/QRGeneratorViewState$DisplayQRCode;", "Lcom/amazon/rabbit/android/presentation/checkin/partner/helper/QRGeneratorViewState;", "title", "", "instructionTitle", "instruction", "errorAlertContext", "Lcom/amazon/rabbit/android/presentation/util/ErrorAlertContext;", "bitmap", "Landroid/graphics/Bitmap;", "qrCodeCaptionText", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/presentation/util/ErrorAlertContext;Landroid/graphics/Bitmap;Ljava/lang/CharSequence;)V", "getTitle", "()Ljava/lang/String;", "getInstructionTitle", "getInstruction", "getErrorAlertContext", "()Lcom/amazon/rabbit/android/presentation/util/ErrorAlertContext;", "getBitmap", "()Landroid/graphics/Bitmap;", "getQrCodeCaptionText", "()Ljava/lang/CharSequence;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayQRCode extends QRGeneratorViewState {
        public static final int $stable = 8;
        private final Bitmap bitmap;
        private final ErrorAlertContext errorAlertContext;
        private final String instruction;
        private final String instructionTitle;
        private final CharSequence qrCodeCaptionText;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayQRCode(String title, String instructionTitle, String instruction, ErrorAlertContext errorAlertContext, Bitmap bitmap, CharSequence charSequence) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(instructionTitle, "instructionTitle");
            Intrinsics.checkNotNullParameter(instruction, "instruction");
            this.title = title;
            this.instructionTitle = instructionTitle;
            this.instruction = instruction;
            this.errorAlertContext = errorAlertContext;
            this.bitmap = bitmap;
            this.qrCodeCaptionText = charSequence;
        }

        public /* synthetic */ DisplayQRCode(String str, String str2, String str3, ErrorAlertContext errorAlertContext, Bitmap bitmap, CharSequence charSequence, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i2 & 8) != 0 ? null : errorAlertContext, bitmap, charSequence);
        }

        public static /* synthetic */ DisplayQRCode copy$default(DisplayQRCode displayQRCode, String str, String str2, String str3, ErrorAlertContext errorAlertContext, Bitmap bitmap, CharSequence charSequence, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = displayQRCode.title;
            }
            if ((i2 & 2) != 0) {
                str2 = displayQRCode.instructionTitle;
            }
            if ((i2 & 4) != 0) {
                str3 = displayQRCode.instruction;
            }
            if ((i2 & 8) != 0) {
                errorAlertContext = displayQRCode.errorAlertContext;
            }
            if ((i2 & 16) != 0) {
                bitmap = displayQRCode.bitmap;
            }
            if ((i2 & 32) != 0) {
                charSequence = displayQRCode.qrCodeCaptionText;
            }
            Bitmap bitmap2 = bitmap;
            CharSequence charSequence2 = charSequence;
            return displayQRCode.copy(str, str2, str3, errorAlertContext, bitmap2, charSequence2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getInstructionTitle() {
            return this.instructionTitle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getInstruction() {
            return this.instruction;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final ErrorAlertContext getErrorAlertContext() {
            return this.errorAlertContext;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final CharSequence getQrCodeCaptionText() {
            return this.qrCodeCaptionText;
        }

        public final DisplayQRCode copy(String title, String instructionTitle, String instruction, ErrorAlertContext errorAlertContext, Bitmap bitmap, CharSequence qrCodeCaptionText) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(instructionTitle, "instructionTitle");
            Intrinsics.checkNotNullParameter(instruction, "instruction");
            return new DisplayQRCode(title, instructionTitle, instruction, errorAlertContext, bitmap, qrCodeCaptionText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayQRCode)) {
                return false;
            }
            DisplayQRCode displayQRCode = (DisplayQRCode) other;
            return Intrinsics.areEqual(this.title, displayQRCode.title) && Intrinsics.areEqual(this.instructionTitle, displayQRCode.instructionTitle) && Intrinsics.areEqual(this.instruction, displayQRCode.instruction) && Intrinsics.areEqual(this.errorAlertContext, displayQRCode.errorAlertContext) && Intrinsics.areEqual(this.bitmap, displayQRCode.bitmap) && Intrinsics.areEqual(this.qrCodeCaptionText, displayQRCode.qrCodeCaptionText);
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final ErrorAlertContext getErrorAlertContext() {
            return this.errorAlertContext;
        }

        @Override // com.amazon.rabbit.android.presentation.checkin.partner.helper.QRGeneratorViewState
        public String getInstruction() {
            return this.instruction;
        }

        @Override // com.amazon.rabbit.android.presentation.checkin.partner.helper.QRGeneratorViewState
        public String getInstructionTitle() {
            return this.instructionTitle;
        }

        public final CharSequence getQrCodeCaptionText() {
            return this.qrCodeCaptionText;
        }

        @Override // com.amazon.rabbit.android.presentation.checkin.partner.helper.QRGeneratorViewState
        public String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.instructionTitle), 31, this.instruction);
            ErrorAlertContext errorAlertContext = this.errorAlertContext;
            int iHashCode = (iM + (errorAlertContext == null ? 0 : errorAlertContext.hashCode())) * 31;
            Bitmap bitmap = this.bitmap;
            int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
            CharSequence charSequence = this.qrCodeCaptionText;
            return iHashCode2 + (charSequence != null ? charSequence.hashCode() : 0);
        }

        public String toString() {
            String str = this.title;
            String str2 = this.instructionTitle;
            String str3 = this.instruction;
            ErrorAlertContext errorAlertContext = this.errorAlertContext;
            Bitmap bitmap = this.bitmap;
            CharSequence charSequence = this.qrCodeCaptionText;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("DisplayQRCode(title=", str, ", instructionTitle=", str2, ", instruction=");
            sbM.append(str3);
            sbM.append(", errorAlertContext=");
            sbM.append(errorAlertContext);
            sbM.append(", bitmap=");
            sbM.append(bitmap);
            sbM.append(", qrCodeCaptionText=");
            sbM.append((Object) charSequence);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: QRGeneratorInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/partner/helper/QRGeneratorViewState$Setup;", "Lcom/amazon/rabbit/android/presentation/checkin/partner/helper/QRGeneratorViewState;", "title", "", "instructionTitle", "instruction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getInstructionTitle", "getInstruction", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends QRGeneratorViewState {
        public static final int $stable = 0;
        private final String instruction;
        private final String instructionTitle;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(String title, String instructionTitle, String instruction) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(instructionTitle, "instructionTitle");
            Intrinsics.checkNotNullParameter(instruction, "instruction");
            this.title = title;
            this.instructionTitle = instructionTitle;
            this.instruction = instruction;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = setup.title;
            }
            if ((i2 & 2) != 0) {
                str2 = setup.instructionTitle;
            }
            if ((i2 & 4) != 0) {
                str3 = setup.instruction;
            }
            return setup.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getInstructionTitle() {
            return this.instructionTitle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getInstruction() {
            return this.instruction;
        }

        public final Setup copy(String title, String instructionTitle, String instruction) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(instructionTitle, "instructionTitle");
            Intrinsics.checkNotNullParameter(instruction, "instruction");
            return new Setup(title, instructionTitle, instruction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Setup)) {
                return false;
            }
            Setup setup = (Setup) other;
            return Intrinsics.areEqual(this.title, setup.title) && Intrinsics.areEqual(this.instructionTitle, setup.instructionTitle) && Intrinsics.areEqual(this.instruction, setup.instruction);
        }

        @Override // com.amazon.rabbit.android.presentation.checkin.partner.helper.QRGeneratorViewState
        public String getInstruction() {
            return this.instruction;
        }

        @Override // com.amazon.rabbit.android.presentation.checkin.partner.helper.QRGeneratorViewState
        public String getInstructionTitle() {
            return this.instructionTitle;
        }

        @Override // com.amazon.rabbit.android.presentation.checkin.partner.helper.QRGeneratorViewState
        public String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.instruction.hashCode() + c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.instructionTitle);
        }

        public String toString() {
            String str = this.title;
            String str2 = this.instructionTitle;
            return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Setup(title=", str, ", instructionTitle=", str2, ", instruction="), this.instruction, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private QRGeneratorViewState() {
    }

    public /* synthetic */ QRGeneratorViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getInstruction();

    public abstract String getInstructionTitle();

    public abstract String getTitle();
}

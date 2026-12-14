package com.amazon.rabbit.localrushretail.business.returns.noworlater;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowOrLaterInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterCommand;", "", "<init>", "()V", "ButtonPressed", "Continue", "Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterCommand$ButtonPressed;", "Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterCommand$Continue;", "RabbitLocalRushRetail-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NowOrLaterCommand {

    /* JADX INFO: compiled from: NowOrLaterInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterCommand$ButtonPressed;", "Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterCommand;", "buttonType", "Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/ButtonType;", "<init>", "(Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/ButtonType;)V", "getButtonType", "()Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/ButtonType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitLocalRushRetail-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ButtonPressed extends NowOrLaterCommand {
        private final ButtonType buttonType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ButtonPressed(ButtonType buttonType) {
            super(null);
            Intrinsics.checkNotNullParameter(buttonType, "buttonType");
            this.buttonType = buttonType;
        }

        public static /* synthetic */ ButtonPressed copy$default(ButtonPressed buttonPressed, ButtonType buttonType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                buttonType = buttonPressed.buttonType;
            }
            return buttonPressed.copy(buttonType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ButtonType getButtonType() {
            return this.buttonType;
        }

        public final ButtonPressed copy(ButtonType buttonType) {
            Intrinsics.checkNotNullParameter(buttonType, "buttonType");
            return new ButtonPressed(buttonType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ButtonPressed) && this.buttonType == ((ButtonPressed) other).buttonType;
        }

        public final ButtonType getButtonType() {
            return this.buttonType;
        }

        public int hashCode() {
            return this.buttonType.hashCode();
        }

        public String toString() {
            return "ButtonPressed(buttonType=" + this.buttonType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: NowOrLaterInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterCommand$Continue;", "Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterCommand;", "<init>", "()V", "RabbitLocalRushRetail-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Continue extends NowOrLaterCommand {
        public static final Continue INSTANCE = new Continue();

        private Continue() {
            super(null);
        }
    }

    private NowOrLaterCommand() {
    }

    public /* synthetic */ NowOrLaterCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

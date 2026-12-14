package com.amazon.rabbit.doorstepservices.presentation.presentcustomerchoice;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.business.exchange.EVCValue;
import com.amazon.rabbit.doorstepservices.business.exchange.ExchangeResultType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentExchangeCustomerChoiceConfirmationInteractor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/presentcustomerchoice/PresentExchangeCustomerChoiceConfirmationViewState;", "", "<init>", "()V", "Setup", "DisplayConfirmationScreen", "Lcom/amazon/rabbit/doorstepservices/presentation/presentcustomerchoice/PresentExchangeCustomerChoiceConfirmationViewState$DisplayConfirmationScreen;", "Lcom/amazon/rabbit/doorstepservices/presentation/presentcustomerchoice/PresentExchangeCustomerChoiceConfirmationViewState$Setup;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PresentExchangeCustomerChoiceConfirmationViewState {

    /* JADX INFO: compiled from: PresentExchangeCustomerChoiceConfirmationInteractor.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/presentcustomerchoice/PresentExchangeCustomerChoiceConfirmationViewState$DisplayConfirmationScreen;", "Lcom/amazon/rabbit/doorstepservices/presentation/presentcustomerchoice/PresentExchangeCustomerChoiceConfirmationViewState;", "choice", "Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "evcValue", "Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "currencyCode", "", "<init>", "(Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;Ljava/lang/String;)V", "getChoice", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "getEvcValue", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "getCurrencyCode", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayConfirmationScreen extends PresentExchangeCustomerChoiceConfirmationViewState {
        private final ExchangeResultType choice;
        private final String currencyCode;
        private final EVCValue evcValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayConfirmationScreen(ExchangeResultType choice, EVCValue evcValue, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(choice, "choice");
            Intrinsics.checkNotNullParameter(evcValue, "evcValue");
            this.choice = choice;
            this.evcValue = evcValue;
            this.currencyCode = str;
        }

        public static /* synthetic */ DisplayConfirmationScreen copy$default(DisplayConfirmationScreen displayConfirmationScreen, ExchangeResultType exchangeResultType, EVCValue eVCValue, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                exchangeResultType = displayConfirmationScreen.choice;
            }
            if ((i2 & 2) != 0) {
                eVCValue = displayConfirmationScreen.evcValue;
            }
            if ((i2 & 4) != 0) {
                str = displayConfirmationScreen.currencyCode;
            }
            return displayConfirmationScreen.copy(exchangeResultType, eVCValue, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ExchangeResultType getChoice() {
            return this.choice;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final EVCValue getEvcValue() {
            return this.evcValue;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCurrencyCode() {
            return this.currencyCode;
        }

        public final DisplayConfirmationScreen copy(ExchangeResultType choice, EVCValue evcValue, String currencyCode) {
            Intrinsics.checkNotNullParameter(choice, "choice");
            Intrinsics.checkNotNullParameter(evcValue, "evcValue");
            return new DisplayConfirmationScreen(choice, evcValue, currencyCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayConfirmationScreen)) {
                return false;
            }
            DisplayConfirmationScreen displayConfirmationScreen = (DisplayConfirmationScreen) other;
            return this.choice == displayConfirmationScreen.choice && Intrinsics.areEqual(this.evcValue, displayConfirmationScreen.evcValue) && Intrinsics.areEqual(this.currencyCode, displayConfirmationScreen.currencyCode);
        }

        public final ExchangeResultType getChoice() {
            return this.choice;
        }

        public final String getCurrencyCode() {
            return this.currencyCode;
        }

        public final EVCValue getEvcValue() {
            return this.evcValue;
        }

        public int hashCode() {
            int iHashCode = (this.evcValue.hashCode() + (this.choice.hashCode() * 31)) * 31;
            String str = this.currencyCode;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            ExchangeResultType exchangeResultType = this.choice;
            EVCValue eVCValue = this.evcValue;
            String str = this.currencyCode;
            StringBuilder sb = new StringBuilder("DisplayConfirmationScreen(choice=");
            sb.append(exchangeResultType);
            sb.append(", evcValue=");
            sb.append(eVCValue);
            sb.append(", currencyCode=");
            return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: PresentExchangeCustomerChoiceConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/presentcustomerchoice/PresentExchangeCustomerChoiceConfirmationViewState$Setup;", "Lcom/amazon/rabbit/doorstepservices/presentation/presentcustomerchoice/PresentExchangeCustomerChoiceConfirmationViewState;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Setup extends PresentExchangeCustomerChoiceConfirmationViewState {
        public static final Setup INSTANCE = new Setup();

        private Setup() {
            super(null);
        }
    }

    private PresentExchangeCustomerChoiceConfirmationViewState() {
    }

    public /* synthetic */ PresentExchangeCustomerChoiceConfirmationViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

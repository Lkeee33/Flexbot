package com.amazon.rabbit.doorstepservices.business.exchange.calculation;

import com.amazon.Codigo.currency;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EvaluationExpressionAttribute.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/exchange/calculation/EvaluationExpressionAttribute;", "", "<init>", "()V", "CurrencyElement", "StringElement", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class EvaluationExpressionAttribute {

    /* JADX INFO: compiled from: EvaluationExpressionAttribute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/exchange/calculation/EvaluationExpressionAttribute$CurrencyElement;", "Lcom/amazon/rabbit/doorstepservices/business/exchange/calculation/EvaluationExpressionAttribute;", "currency", "Lcom/amazon/Codigo/currency;", "<init>", "(Lcom/amazon/Codigo/currency;)V", "getCurrency", "()Lcom/amazon/Codigo/currency;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CurrencyElement extends EvaluationExpressionAttribute {
        private final currency currency;

        public CurrencyElement(currency currency) {
            Intrinsics.checkNotNullParameter(currency, "currency");
            this.currency = currency;
        }

        public static /* synthetic */ CurrencyElement copy$default(CurrencyElement currencyElement, currency currencyVar, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                currencyVar = currencyElement.currency;
            }
            return currencyElement.copy(currencyVar);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final currency getCurrency() {
            return this.currency;
        }

        public final CurrencyElement copy(currency currency) {
            Intrinsics.checkNotNullParameter(currency, "currency");
            return new CurrencyElement(currency);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CurrencyElement) && Intrinsics.areEqual(this.currency, ((CurrencyElement) other).currency);
        }

        public final currency getCurrency() {
            return this.currency;
        }

        public int hashCode() {
            return this.currency.hashCode();
        }

        public String toString() {
            return "CurrencyElement(currency=" + this.currency + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EvaluationExpressionAttribute.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/exchange/calculation/EvaluationExpressionAttribute$StringElement;", "Lcom/amazon/rabbit/doorstepservices/business/exchange/calculation/EvaluationExpressionAttribute;", "string", "", "<init>", "(Ljava/lang/String;)V", "getString", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StringElement extends EvaluationExpressionAttribute {
        private final String string;

        public StringElement(String string) {
            Intrinsics.checkNotNullParameter(string, "string");
            this.string = string;
        }

        public static /* synthetic */ StringElement copy$default(StringElement stringElement, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stringElement.string;
            }
            return stringElement.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getString() {
            return this.string;
        }

        public final StringElement copy(String string) {
            Intrinsics.checkNotNullParameter(string, "string");
            return new StringElement(string);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StringElement) && Intrinsics.areEqual(this.string, ((StringElement) other).string);
        }

        public final String getString() {
            return this.string;
        }

        public int hashCode() {
            return this.string.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("StringElement(string=", this.string, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }
}

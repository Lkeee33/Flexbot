package com.amazon.rabbit.unifiedpickups.presentation.customerreturn.singlepackagescan;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: ProductBarcodeMatcher.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/ProductBarcodeMatch;", "", "Scanned", "Duplicate", "Mismatch", "NoPendingMatch", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/ProductBarcodeMatch$Duplicate;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/ProductBarcodeMatch$Mismatch;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/ProductBarcodeMatch$NoPendingMatch;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/ProductBarcodeMatch$Scanned;", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ProductBarcodeMatch {

    /* JADX INFO: compiled from: ProductBarcodeMatcher.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/ProductBarcodeMatch$Duplicate;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/ProductBarcodeMatch;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Duplicate implements ProductBarcodeMatch {
        public static final Duplicate INSTANCE = new Duplicate();

        private Duplicate() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Duplicate);
        }

        public int hashCode() {
            return -209326400;
        }

        public String toString() {
            return "Duplicate";
        }
    }

    /* JADX INFO: compiled from: ProductBarcodeMatcher.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/ProductBarcodeMatch$Mismatch;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/ProductBarcodeMatch;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Mismatch implements ProductBarcodeMatch {
        public static final Mismatch INSTANCE = new Mismatch();

        private Mismatch() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Mismatch);
        }

        public int hashCode() {
            return 1651402105;
        }

        public String toString() {
            return "Mismatch";
        }
    }

    /* JADX INFO: compiled from: ProductBarcodeMatcher.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/ProductBarcodeMatch$NoPendingMatch;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/ProductBarcodeMatch;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NoPendingMatch implements ProductBarcodeMatch {
        public static final NoPendingMatch INSTANCE = new NoPendingMatch();

        private NoPendingMatch() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NoPendingMatch);
        }

        public int hashCode() {
            return 1995421242;
        }

        public String toString() {
            return "NoPendingMatch";
        }
    }

    /* JADX INFO: compiled from: ProductBarcodeMatcher.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/ProductBarcodeMatch$Scanned;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/ProductBarcodeMatch;", "productIndex", "", "<init>", "(I)V", "getProductIndex", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Scanned implements ProductBarcodeMatch {
        private final int productIndex;

        public Scanned(int i2) {
            this.productIndex = i2;
        }

        public static /* synthetic */ Scanned copy$default(Scanned scanned, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = scanned.productIndex;
            }
            return scanned.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getProductIndex() {
            return this.productIndex;
        }

        public final Scanned copy(int productIndex) {
            return new Scanned(productIndex);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Scanned) && this.productIndex == ((Scanned) other).productIndex;
        }

        public final int getProductIndex() {
            return this.productIndex;
        }

        public int hashCode() {
            return Integer.hashCode(this.productIndex);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.productIndex, "Scanned(productIndex=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }
}

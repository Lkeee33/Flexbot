package com.amazon.rabbit.unifiedpickups.presentation.customerreturn.instructions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CustomerReturnInstructionsInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsEvent;", "", "<init>", "()V", "Initialize", "PrimaryClicked", "SecondaryClicked", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsEvent$Initialize;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsEvent$PrimaryClicked;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsEvent$SecondaryClicked;", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CustomerReturnInstructionsEvent {

    /* JADX INFO: compiled from: CustomerReturnInstructionsInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsEvent$Initialize;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialize extends CustomerReturnInstructionsEvent {
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Initialize);
        }

        public int hashCode() {
            return -751371518;
        }

        public String toString() {
            return "Initialize";
        }
    }

    /* JADX INFO: compiled from: CustomerReturnInstructionsInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsEvent$PrimaryClicked;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PrimaryClicked extends CustomerReturnInstructionsEvent {
        public static final PrimaryClicked INSTANCE = new PrimaryClicked();

        private PrimaryClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PrimaryClicked);
        }

        public int hashCode() {
            return 2034162231;
        }

        public String toString() {
            return "PrimaryClicked";
        }
    }

    /* JADX INFO: compiled from: CustomerReturnInstructionsInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsEvent$SecondaryClicked;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SecondaryClicked extends CustomerReturnInstructionsEvent {
        public static final SecondaryClicked INSTANCE = new SecondaryClicked();

        private SecondaryClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SecondaryClicked);
        }

        public int hashCode() {
            return -670548475;
        }

        public String toString() {
            return "SecondaryClicked";
        }
    }

    private CustomerReturnInstructionsEvent() {
    }

    public /* synthetic */ CustomerReturnInstructionsEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

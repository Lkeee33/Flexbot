package com.amazon.rabbit.doorstepservices.business.exchange.calculation;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpressionOperator.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH&j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/exchange/calculation/ExpressionOperator;", "", "<init>", "(Ljava/lang/String;I)V", "ADD", "SUBTRACT", "MIN", "MAX", "operation", "", "operand1", "operand2", "Companion", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ExpressionOperator {
    ADD { // from class: com.amazon.rabbit.doorstepservices.business.exchange.calculation.ExpressionOperator.ADD
        @Override // com.amazon.rabbit.doorstepservices.business.exchange.calculation.ExpressionOperator
        public double operation(double operand1, double operand2) {
            return operand1 + operand2;
        }
    },
    SUBTRACT { // from class: com.amazon.rabbit.doorstepservices.business.exchange.calculation.ExpressionOperator.SUBTRACT
        @Override // com.amazon.rabbit.doorstepservices.business.exchange.calculation.ExpressionOperator
        public double operation(double operand1, double operand2) {
            return operand1 - operand2;
        }
    },
    MIN { // from class: com.amazon.rabbit.doorstepservices.business.exchange.calculation.ExpressionOperator.MIN
        @Override // com.amazon.rabbit.doorstepservices.business.exchange.calculation.ExpressionOperator
        public double operation(double operand1, double operand2) {
            return Math.min(operand1, operand2);
        }
    },
    MAX { // from class: com.amazon.rabbit.doorstepservices.business.exchange.calculation.ExpressionOperator.MAX
        @Override // com.amazon.rabbit.doorstepservices.business.exchange.calculation.ExpressionOperator
        public double operation(double operand1, double operand2) {
            return Math.max(operand1, operand2);
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ExpressionOperator.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/exchange/calculation/ExpressionOperator$Companion;", "", "<init>", "()V", "contains", "", "value", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean contains(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            EnumEntries<ExpressionOperator> entries = ExpressionOperator.getEntries();
            if (entries != null && entries.isEmpty()) {
                return false;
            }
            Iterator<ExpressionOperator> it = entries.iterator();
            while (it.hasNext()) {
                if (it.next().toString().equals(value)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* synthetic */ ExpressionOperator(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static EnumEntries<ExpressionOperator> getEntries() {
        return $ENTRIES;
    }

    public abstract double operation(double operand1, double operand2);
}

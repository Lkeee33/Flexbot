package com.amazon.rabbit.android.adaptiveguardrails.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompositeConditionConditionsInner.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/models/CompositeConditionConditionsInner;", "", "<init>", "()V", "TypeCompositeCondition", "TypeFieldCondition", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/CompositeConditionConditionsInner$TypeCompositeCondition;", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/CompositeConditionConditionsInner$TypeFieldCondition;", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CompositeConditionConditionsInner {

    /* JADX INFO: compiled from: CompositeConditionConditionsInner.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/models/CompositeConditionConditionsInner$TypeCompositeCondition;", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/CompositeConditionConditionsInner;", "compositeCondition", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/CompositeCondition;", "<init>", "(Lcom/amazon/rabbit/android/adaptiveguardrails/models/CompositeCondition;)V", "getCompositeCondition", "()Lcom/amazon/rabbit/android/adaptiveguardrails/models/CompositeCondition;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TypeCompositeCondition extends CompositeConditionConditionsInner {
        private final CompositeCondition compositeCondition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TypeCompositeCondition(CompositeCondition compositeCondition) {
            super(null);
            Intrinsics.checkNotNullParameter(compositeCondition, "compositeCondition");
            this.compositeCondition = compositeCondition;
        }

        public static /* synthetic */ TypeCompositeCondition copy$default(TypeCompositeCondition typeCompositeCondition, CompositeCondition compositeCondition, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                compositeCondition = typeCompositeCondition.compositeCondition;
            }
            return typeCompositeCondition.copy(compositeCondition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CompositeCondition getCompositeCondition() {
            return this.compositeCondition;
        }

        public final TypeCompositeCondition copy(CompositeCondition compositeCondition) {
            Intrinsics.checkNotNullParameter(compositeCondition, "compositeCondition");
            return new TypeCompositeCondition(compositeCondition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TypeCompositeCondition) && Intrinsics.areEqual(this.compositeCondition, ((TypeCompositeCondition) other).compositeCondition);
        }

        public final CompositeCondition getCompositeCondition() {
            return this.compositeCondition;
        }

        public int hashCode() {
            return this.compositeCondition.hashCode();
        }

        public String toString() {
            return "TypeCompositeCondition(compositeCondition=" + this.compositeCondition + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CompositeConditionConditionsInner.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/models/CompositeConditionConditionsInner$TypeFieldCondition;", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/CompositeConditionConditionsInner;", "fieldCondition", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/FieldCondition;", "<init>", "(Lcom/amazon/rabbit/android/adaptiveguardrails/models/FieldCondition;)V", "getFieldCondition", "()Lcom/amazon/rabbit/android/adaptiveguardrails/models/FieldCondition;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TypeFieldCondition extends CompositeConditionConditionsInner {
        private final FieldCondition fieldCondition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TypeFieldCondition(FieldCondition fieldCondition) {
            super(null);
            Intrinsics.checkNotNullParameter(fieldCondition, "fieldCondition");
            this.fieldCondition = fieldCondition;
        }

        public static /* synthetic */ TypeFieldCondition copy$default(TypeFieldCondition typeFieldCondition, FieldCondition fieldCondition, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                fieldCondition = typeFieldCondition.fieldCondition;
            }
            return typeFieldCondition.copy(fieldCondition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FieldCondition getFieldCondition() {
            return this.fieldCondition;
        }

        public final TypeFieldCondition copy(FieldCondition fieldCondition) {
            Intrinsics.checkNotNullParameter(fieldCondition, "fieldCondition");
            return new TypeFieldCondition(fieldCondition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TypeFieldCondition) && Intrinsics.areEqual(this.fieldCondition, ((TypeFieldCondition) other).fieldCondition);
        }

        public final FieldCondition getFieldCondition() {
            return this.fieldCondition;
        }

        public int hashCode() {
            return this.fieldCondition.hashCode();
        }

        public String toString() {
            return "TypeFieldCondition(fieldCondition=" + this.fieldCondition + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private CompositeConditionConditionsInner() {
    }

    public /* synthetic */ CompositeConditionConditionsInner(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

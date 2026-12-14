package com.withpersona.sdk2.jsonlogic;

import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonLogicResult.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/JsonLogicResult;", "", "<init>", "()V", CommunicationMetricFailedReason.SUCCESS, "Failure", "Lcom/withpersona/sdk2/jsonlogic/JsonLogicResult$Failure;", "Lcom/withpersona/sdk2/jsonlogic/JsonLogicResult$Success;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class JsonLogicResult {

    /* JADX INFO: compiled from: JsonLogicResult.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/JsonLogicResult$Failure;", "Lcom/withpersona/sdk2/jsonlogic/JsonLogicResult;", "<init>", "()V", "NullResult", "EmptyExpression", "MissingOperation", "Lcom/withpersona/sdk2/jsonlogic/JsonLogicResult$Failure$EmptyExpression;", "Lcom/withpersona/sdk2/jsonlogic/JsonLogicResult$Failure$MissingOperation;", "Lcom/withpersona/sdk2/jsonlogic/JsonLogicResult$Failure$NullResult;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Failure extends JsonLogicResult {

        /* JADX INFO: compiled from: JsonLogicResult.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/JsonLogicResult$Failure$EmptyExpression;", "Lcom/withpersona/sdk2/jsonlogic/JsonLogicResult$Failure;", "<init>", "()V", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class EmptyExpression extends Failure {
            public static final EmptyExpression INSTANCE = new EmptyExpression();

            private EmptyExpression() {
                super(0);
            }
        }

        /* JADX INFO: compiled from: JsonLogicResult.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/JsonLogicResult$Failure$MissingOperation;", "Lcom/withpersona/sdk2/jsonlogic/JsonLogicResult$Failure;", "<init>", "()V", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class MissingOperation extends Failure {
            public static final MissingOperation INSTANCE = new MissingOperation();

            private MissingOperation() {
                super(0);
            }
        }

        /* JADX INFO: compiled from: JsonLogicResult.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/JsonLogicResult$Failure$NullResult;", "Lcom/withpersona/sdk2/jsonlogic/JsonLogicResult$Failure;", "<init>", "()V", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NullResult extends Failure {
            public static final NullResult INSTANCE = new NullResult();

            private NullResult() {
                super(0);
            }
        }

        private Failure() {
            super(0);
        }

        public /* synthetic */ Failure(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: JsonLogicResult.kt */
    public static final class Success extends JsonLogicResult {
        public final Object value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(Object value) {
            super(0);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static Success copy$default(Success success, Object value, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                value = success.value;
            }
            success.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            return new Success(value);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Success) && Intrinsics.areEqual(this.value, ((Success) obj).value);
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public final String toString() {
            return AesCmacKeyManager$$ExternalSyntheticLambda0.m(this.value, "Success(value=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private JsonLogicResult() {
    }

    public /* synthetic */ JsonLogicResult(int i2) {
        this();
    }
}

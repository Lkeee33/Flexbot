package com.amazon.nebulasdk.gateways.base;

import androidx.exifinterface.media.ExifInterface;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OperationCommandValidatedResult.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "Valid", "Invalid", "Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Invalid;", "Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Valid;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OperationCommandValidatedResult<T> {

    /* JADX INFO: compiled from: OperationCommandValidatedResult.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0002\u000f\u0010B!\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0007¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r\u0082\u0001\u0002\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Invalid;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult;", "first", "", "others", "", "<init>", "(Ljava/lang/String;[Ljava/lang/String;)V", "getFirst", "()Ljava/lang/String;", "getOthers", "()[Ljava/lang/String;", "[Ljava/lang/String;", "JsonScheme", "Data", "Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Invalid$Data;", "Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Invalid$JsonScheme;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Invalid<T> extends OperationCommandValidatedResult<T> {
        private final String first;
        private final String[] others;

        /* JADX INFO: compiled from: OperationCommandValidatedResult.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\u0018\u0000 \n*\b\b\u0002\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\nB#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0007\"\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Invalid$Data;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Invalid;", "first", "", "others", "", "<init>", "(Ljava/lang/String;[Ljava/lang/String;)V", "Companion", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Data<T> extends Invalid<T> {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: compiled from: OperationCommandValidatedResult.kt */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\b\b\u0003\u0010\u0006*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\n\"\u00020\b¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Invalid$Data$Companion;", "", "<init>", "()V", "invalidData", "Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Invalid$Data;", ExifInterface.GPS_DIRECTION_TRUE, "first", "", "others", "", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Invalid$Data;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final <T> Data<T> invalidData(String first, String... others) {
                    Intrinsics.checkNotNullParameter(first, "first");
                    Intrinsics.checkNotNullParameter(others, "others");
                    return new Data<>(first, (String[]) Arrays.copyOf(others, others.length));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Data(String first, String... others) {
                super(first, others, null);
                Intrinsics.checkNotNullParameter(first, "first");
                Intrinsics.checkNotNullParameter(others, "others");
            }
        }

        /* JADX INFO: compiled from: OperationCommandValidatedResult.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\u0018\u0000 \n*\b\b\u0002\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\nB#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0007\"\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Invalid$JsonScheme;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Invalid;", "first", "", "others", "", "<init>", "(Ljava/lang/String;[Ljava/lang/String;)V", "Companion", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class JsonScheme<T> extends Invalid<T> {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: compiled from: OperationCommandValidatedResult.kt */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\b\b\u0003\u0010\u0006*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\n\"\u00020\b¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Invalid$JsonScheme$Companion;", "", "<init>", "()V", "invalidJsonScheme", "Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Invalid$JsonScheme;", ExifInterface.GPS_DIRECTION_TRUE, "first", "", "others", "", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Invalid$JsonScheme;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final <T> JsonScheme<T> invalidJsonScheme(String first, String... others) {
                    Intrinsics.checkNotNullParameter(first, "first");
                    Intrinsics.checkNotNullParameter(others, "others");
                    return new JsonScheme<>(first, (String[]) Arrays.copyOf(others, others.length));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public JsonScheme(String first, String... others) {
                super(first, others, null);
                Intrinsics.checkNotNullParameter(first, "first");
                Intrinsics.checkNotNullParameter(others, "others");
            }
        }

        private Invalid(String str, String[] strArr) {
            super(null);
            this.first = str;
            this.others = strArr;
        }

        public /* synthetic */ Invalid(String str, String[] strArr, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, strArr);
        }

        public final String getFirst() {
            return this.first;
        }

        public final String[] getOthers() {
            return this.others;
        }
    }

    /* JADX INFO: compiled from: OperationCommandValidatedResult.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \n*\b\b\u0001\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\nB\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0004\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Valid;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult;", "result", "<init>", "(Ljava/lang/Object;)V", "getResult", "()Ljava/lang/Object;", "Ljava/lang/Object;", "Companion", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Valid<T> extends OperationCommandValidatedResult<T> {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final T result;

        /* JADX INFO: compiled from: OperationCommandValidatedResult.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\b\b\u0002\u0010\u0006*\u00020\u00012\u0006\u0010\u0007\u001a\u0002H\u0006¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Valid$Companion;", "", "<init>", "()V", "valid", "Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Valid;", ExifInterface.GPS_DIRECTION_TRUE, "result", "(Ljava/lang/Object;)Lcom/amazon/nebulasdk/gateways/base/OperationCommandValidatedResult$Valid;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final <T> Valid<T> valid(T result) {
                Intrinsics.checkNotNullParameter(result, "result");
                return new Valid<>(result);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Valid(T result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public final T getResult() {
            return this.result;
        }
    }

    private OperationCommandValidatedResult() {
    }

    public /* synthetic */ OperationCommandValidatedResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

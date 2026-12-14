package com.amazon.rabbit.returns.framework.returnsreminderservice;

import android.database.sqlite.SQLiteException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnsMessageBusEnqueueError.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/returns/framework/returnsreminderservice/ReturnsMessageBusEnqueueError;", "", "errorType", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getErrorType", "()Ljava/lang/String;", "MESSAGEBUS_NOT_READY", "DATABASE_ERROR", "UNEXPECTED", "Companion", "RabbitReturnsFramework-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ReturnsMessageBusEnqueueError {
    MESSAGEBUS_NOT_READY("MESSAGEBUS_NOT_READY"),
    DATABASE_ERROR("DATABASE_ERROR"),
    UNEXPECTED("UNEXPECTED");

    private final String errorType;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ReturnsMessageBusEnqueueError.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/returns/framework/returnsreminderservice/ReturnsMessageBusEnqueueError$Companion;", "", "<init>", "()V", "from", "Lcom/amazon/rabbit/returns/framework/returnsreminderservice/ReturnsMessageBusEnqueueError;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "RabbitReturnsFramework-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ReturnsMessageBusEnqueueError from(Exception e2) {
            Intrinsics.checkNotNullParameter(e2, "e");
            if (e2 instanceof IllegalStateException) {
                return ReturnsMessageBusEnqueueError.MESSAGEBUS_NOT_READY;
            }
            return e2 instanceof SQLiteException ? ReturnsMessageBusEnqueueError.DATABASE_ERROR : ReturnsMessageBusEnqueueError.UNEXPECTED;
        }
    }

    ReturnsMessageBusEnqueueError(String str) {
        this.errorType = str;
    }

    public static EnumEntries<ReturnsMessageBusEnqueueError> getEntries() {
        return $ENTRIES;
    }

    public final String getErrorType() {
        return this.errorType;
    }
}

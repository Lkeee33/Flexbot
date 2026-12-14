package aws.smithy.kotlin.runtime.client;

import com.amazon.rabbit.android.lasthundredyards.overview.taskhandlers.DetermineFulfillmentStateMachineOutcomeTask;
import com.amazon.rabbit.smartpackage.SmartPackageBuildingMatcherImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogMode.kt */
/* JADX INFO: loaded from: classes22.dex */
public abstract class LogMode {
    public static final Companion Companion = new Companion(0);
    public final int mask;

    /* JADX INFO: compiled from: LogMode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/client/LogMode$Companion;", "", "<init>", "()V", "smithy-client"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: LogMode.kt */
    public static final class Composite extends LogMode {
    }

    /* JADX INFO: compiled from: LogMode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/client/LogMode$Default;", "Laws/smithy/kotlin/runtime/client/LogMode;", "<init>", "()V", "smithy-client"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Default extends LogMode {
        public static final Default INSTANCE = new Default();

        private Default() {
            super(0);
        }

        @Override // aws.smithy.kotlin.runtime.client.LogMode
        public final String toString() {
            return DetermineFulfillmentStateMachineOutcomeTask.DEFAULT;
        }
    }

    /* JADX INFO: compiled from: LogMode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/client/LogMode$LogRequest;", "Laws/smithy/kotlin/runtime/client/LogMode;", "<init>", "()V", "smithy-client"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LogRequest extends LogMode {
        public static final LogRequest INSTANCE = new LogRequest();

        private LogRequest() {
            super(1);
        }

        @Override // aws.smithy.kotlin.runtime.client.LogMode
        public final String toString() {
            return "LogRequest";
        }
    }

    /* JADX INFO: compiled from: LogMode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/client/LogMode$LogRequestWithBody;", "Laws/smithy/kotlin/runtime/client/LogMode;", "<init>", "()V", "smithy-client"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LogRequestWithBody extends LogMode {
        public static final LogRequestWithBody INSTANCE = new LogRequestWithBody();

        private LogRequestWithBody() {
            super(3);
        }

        @Override // aws.smithy.kotlin.runtime.client.LogMode
        public final String toString() {
            return "LogRequestWithBody";
        }
    }

    /* JADX INFO: compiled from: LogMode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/client/LogMode$LogResponse;", "Laws/smithy/kotlin/runtime/client/LogMode;", "<init>", "()V", "smithy-client"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LogResponse extends LogMode {
        public static final LogResponse INSTANCE = new LogResponse();

        private LogResponse() {
            super(4);
        }

        @Override // aws.smithy.kotlin.runtime.client.LogMode
        public final String toString() {
            return "LogResponse";
        }
    }

    /* JADX INFO: compiled from: LogMode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/client/LogMode$LogResponseWithBody;", "Laws/smithy/kotlin/runtime/client/LogMode;", "<init>", "()V", "smithy-client"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LogResponseWithBody extends LogMode {
        public static final LogResponseWithBody INSTANCE = new LogResponseWithBody();

        private LogResponseWithBody() {
            super(12);
        }

        @Override // aws.smithy.kotlin.runtime.client.LogMode
        public final String toString() {
            return "LogResponseWithBody";
        }
    }

    public LogMode(int i2) {
        this.mask = i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LogMode) {
            return this.mask == ((LogMode) obj).mask;
        }
        return false;
    }

    public final boolean isEnabled(LogMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i2 = mode.mask;
        return (this.mask & i2) == i2;
    }

    public String toString() {
        Companion.getClass();
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new LogMode[]{LogRequest.INSTANCE, LogRequestWithBody.INSTANCE, LogResponse.INSTANCE, LogResponseWithBody.INSTANCE});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (isEnabled((LogMode) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, SmartPackageBuildingMatcherImpl.PIPE_DELIMITER, null, null, 0, null, null, 62, null);
    }
}

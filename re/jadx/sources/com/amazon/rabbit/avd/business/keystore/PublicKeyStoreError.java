package com.amazon.rabbit.avd.business.keystore;

import a.P$$ExternalSyntheticLambda6;
import androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2;
import androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda30;
import aws.smithy.kotlin.runtime.time.ParsersKt$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PublicKeyStore.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u0000 \t2\u00060\u0001j\u0002`\u0002:\u0001\tB\u001d\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/avd/business/keystore/PublicKeyStoreError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Companion", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PublicKeyStoreError extends Exception {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Function1<Throwable, PublicKeyStoreError> SERIALIZATION = new P$$ExternalSyntheticLambda6(9);
    private static final Function1<Throwable, PublicKeyStoreError> DESERIALIZATION = new ParsersKt$$ExternalSyntheticLambda0(11);
    private static final Function1<Throwable, PublicKeyStoreError> STORAGE_WRITE = new SaversKt$$ExternalSyntheticLambda2(13);
    private static final Function1<Throwable, PublicKeyStoreError> STORAGE_READ = new SaversKt$$ExternalSyntheticLambda30(8);
    private static final Function1<Throwable, PublicKeyStoreError> STORAGE_DELETE = new PublicKeyStoreError$$ExternalSyntheticLambda4(0);

    /* JADX INFO: compiled from: PublicKeyStore.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/avd/business/keystore/PublicKeyStoreError$Companion;", "", "<init>", "()V", "SERIALIZATION", "Lkotlin/Function1;", "", "Lcom/amazon/rabbit/avd/business/keystore/PublicKeyStoreError;", "getSERIALIZATION", "()Lkotlin/jvm/functions/Function1;", "DESERIALIZATION", "getDESERIALIZATION", "STORAGE_WRITE", "getSTORAGE_WRITE", "STORAGE_READ", "getSTORAGE_READ", "STORAGE_DELETE", "getSTORAGE_DELETE", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Function1<Throwable, PublicKeyStoreError> getDESERIALIZATION() {
            return PublicKeyStoreError.DESERIALIZATION;
        }

        public final Function1<Throwable, PublicKeyStoreError> getSERIALIZATION() {
            return PublicKeyStoreError.SERIALIZATION;
        }

        public final Function1<Throwable, PublicKeyStoreError> getSTORAGE_DELETE() {
            return PublicKeyStoreError.STORAGE_DELETE;
        }

        public final Function1<Throwable, PublicKeyStoreError> getSTORAGE_READ() {
            return PublicKeyStoreError.STORAGE_READ;
        }

        public final Function1<Throwable, PublicKeyStoreError> getSTORAGE_WRITE() {
            return PublicKeyStoreError.STORAGE_WRITE;
        }
    }

    private PublicKeyStoreError(String str, Throwable th) {
        super(str, th);
    }

    public /* synthetic */ PublicKeyStoreError(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PublicKeyStoreError DESERIALIZATION$lambda$0(Throwable e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
        return new PublicKeyStoreError("Failed to deserialize data", e2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PublicKeyStoreError SERIALIZATION$lambda$0(Throwable e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
        return new PublicKeyStoreError("Failed to serialize data", e2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PublicKeyStoreError STORAGE_DELETE$lambda$0(Throwable e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
        return new PublicKeyStoreError("Failed to delete from storage", e2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PublicKeyStoreError STORAGE_READ$lambda$0(Throwable e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
        return new PublicKeyStoreError("Failed to read from storage", e2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PublicKeyStoreError STORAGE_WRITE$lambda$0(Throwable e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
        return new PublicKeyStoreError("Failed to write to storage", e2);
    }
}

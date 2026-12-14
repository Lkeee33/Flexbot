package com.amazon.rabbit.android.raus;

/* JADX INFO: compiled from: RausGate.kt */
/* JADX INFO: loaded from: classes10.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/raus/RausGate;", "", "isInteractorEnabled", "", "isBatchingEnabled", "isTimestampPersistEnabled", "isIntegrityCheckEnabled", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RausGate {

    /* JADX INFO: compiled from: RausGate.kt */
    @kotlin.Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean isIntegrityCheckEnabled(RausGate rausGate) {
            return RausGate.super.isIntegrityCheckEnabled();
        }
    }

    boolean isBatchingEnabled();

    default boolean isIntegrityCheckEnabled() {
        return false;
    }

    boolean isInteractorEnabled();

    boolean isTimestampPersistEnabled();
}

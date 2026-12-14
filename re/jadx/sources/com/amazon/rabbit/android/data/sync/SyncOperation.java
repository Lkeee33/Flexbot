package com.amazon.rabbit.android.data.sync;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;

/* JADX INFO: compiled from: SyncOperation.kt */
/* JADX INFO: loaded from: classes28.dex */
@Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE})
@Retention(RetentionPolicy.SOURCE)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/sync/SyncOperation;", "", "Companion", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public @interface SyncOperation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int OPERATION_ACTIVE_DEVICE_STATUS_SYNC = 9;
    public static final int OPERATION_DEPOSIT_REFUND_ORDER = 19;
    public static final int OPERATION_FAST_SYNC = 5;
    public static final int OPERATION_FETCH_CREATE_REMOTE_CONFIG = 22;
    public static final int OPERATION_GEOTRACE_SYNC = 24;
    public static final int OPERATION_INVALID = 16;
    public static final int OPERATION_ITAS_UPDATE_SYNC = 14;
    public static final int OPERATION_MESSAGE_BROKER = 20;
    public static final int OPERATION_NEW_OFFERS_SYNC = 8;
    public static final int OPERATION_POST_LOGIN = 3;
    public static final int OPERATION_POST_ON_DUTY = 6;
    public static final int OPERATION_POST_SWITCH_DEVICES_SYNC = 10;
    public static final int OPERATION_PRE_LOGIN = 2;
    public static final int OPERATION_PRE_LOGOUT = 4;
    public static final int OPERATION_PRE_OFF_DUTY = 7;
    public static final int OPERATION_PRIORITY_SYNC = 11;
    public static final int OPERATION_RISE = 18;
    public static final int OPERATION_SYNC = 1;
    public static final int OPERATION_SYNC_REMOTE_CONFIG = 17;
    public static final int OPERATION_SYNC_TRS = 12;
    public static final int OPERATION_UPLOAD_TRS_AND_ITEMS_SYNC = 21;
    public static final int OPERATION_USER_INACTIVE = 15;

    /* JADX INFO: compiled from: SyncOperation.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/data/sync/SyncOperation$Companion;", "", "<init>", "()V", "OPERATION_SYNC", "", "OPERATION_PRE_LOGIN", "OPERATION_POST_LOGIN", "OPERATION_PRE_LOGOUT", "OPERATION_FAST_SYNC", "OPERATION_POST_ON_DUTY", "OPERATION_PRE_OFF_DUTY", "OPERATION_NEW_OFFERS_SYNC", "OPERATION_ACTIVE_DEVICE_STATUS_SYNC", "OPERATION_POST_SWITCH_DEVICES_SYNC", "OPERATION_PRIORITY_SYNC", "OPERATION_SYNC_TRS", "OPERATION_ITAS_UPDATE_SYNC", "OPERATION_USER_INACTIVE", "OPERATION_INVALID", "OPERATION_SYNC_REMOTE_CONFIG", "OPERATION_RISE", "OPERATION_DEPOSIT_REFUND_ORDER", "OPERATION_MESSAGE_BROKER", "OPERATION_UPLOAD_TRS_AND_ITEMS_SYNC", "OPERATION_FETCH_CREATE_REMOTE_CONFIG", "OPERATION_GEOTRACE_SYNC", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int OPERATION_ACTIVE_DEVICE_STATUS_SYNC = 9;
        public static final int OPERATION_DEPOSIT_REFUND_ORDER = 19;
        public static final int OPERATION_FAST_SYNC = 5;
        public static final int OPERATION_FETCH_CREATE_REMOTE_CONFIG = 22;
        public static final int OPERATION_GEOTRACE_SYNC = 24;
        public static final int OPERATION_INVALID = 16;
        public static final int OPERATION_ITAS_UPDATE_SYNC = 14;
        public static final int OPERATION_MESSAGE_BROKER = 20;
        public static final int OPERATION_NEW_OFFERS_SYNC = 8;
        public static final int OPERATION_POST_LOGIN = 3;
        public static final int OPERATION_POST_ON_DUTY = 6;
        public static final int OPERATION_POST_SWITCH_DEVICES_SYNC = 10;
        public static final int OPERATION_PRE_LOGIN = 2;
        public static final int OPERATION_PRE_LOGOUT = 4;
        public static final int OPERATION_PRE_OFF_DUTY = 7;
        public static final int OPERATION_PRIORITY_SYNC = 11;
        public static final int OPERATION_RISE = 18;
        public static final int OPERATION_SYNC = 1;
        public static final int OPERATION_SYNC_REMOTE_CONFIG = 17;
        public static final int OPERATION_SYNC_TRS = 12;
        public static final int OPERATION_UPLOAD_TRS_AND_ITEMS_SYNC = 21;
        public static final int OPERATION_USER_INACTIVE = 15;

        private Companion() {
        }
    }
}

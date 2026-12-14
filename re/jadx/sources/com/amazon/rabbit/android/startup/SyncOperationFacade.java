package com.amazon.rabbit.android.startup;

import com.amazon.rabbit.android.data.sync.SyncOperation;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SyncTaskHandler.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0010\b\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH'j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/startup/SyncOperationFacade;", "", "<init>", "(Ljava/lang/String;I)V", "PRE_LOGIN_SYNC", "RISE_SYNC", "POST_LOGIN_SYNC", "POST_ON_DUTY_SYNC", "FETCH_CREATE_REMOTE_CONFIG_SYNC", "getOperation", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SyncOperationFacade {
    PRE_LOGIN_SYNC { // from class: com.amazon.rabbit.android.startup.SyncOperationFacade.PRE_LOGIN_SYNC
        @Override // com.amazon.rabbit.android.startup.SyncOperationFacade
        public int getOperation() {
            return 2;
        }
    },
    RISE_SYNC { // from class: com.amazon.rabbit.android.startup.SyncOperationFacade.RISE_SYNC
        @Override // com.amazon.rabbit.android.startup.SyncOperationFacade
        public int getOperation() {
            return 18;
        }
    },
    POST_LOGIN_SYNC { // from class: com.amazon.rabbit.android.startup.SyncOperationFacade.POST_LOGIN_SYNC
        @Override // com.amazon.rabbit.android.startup.SyncOperationFacade
        public int getOperation() {
            return 3;
        }
    },
    POST_ON_DUTY_SYNC { // from class: com.amazon.rabbit.android.startup.SyncOperationFacade.POST_ON_DUTY_SYNC
        @Override // com.amazon.rabbit.android.startup.SyncOperationFacade
        public int getOperation() {
            return 6;
        }
    },
    FETCH_CREATE_REMOTE_CONFIG_SYNC { // from class: com.amazon.rabbit.android.startup.SyncOperationFacade.FETCH_CREATE_REMOTE_CONFIG_SYNC
        @Override // com.amazon.rabbit.android.startup.SyncOperationFacade
        public int getOperation() {
            return 22;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ SyncOperationFacade(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static EnumEntries<SyncOperationFacade> getEntries() {
        return $ENTRIES;
    }

    @SyncOperation
    public abstract int getOperation();
}

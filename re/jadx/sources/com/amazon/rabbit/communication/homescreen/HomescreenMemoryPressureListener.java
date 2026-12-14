package com.amazon.rabbit.communication.homescreen;

import com.amazon.rabbit.android.data.sync.MemoryPressureEvent;
import com.amazon.rabbit.android.data.sync.MemoryPressureLevel;
import com.amazon.rabbit.android.data.sync.MemoryPressureListener;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.communication.homescreen.dao.NewsfeedItemsDAO;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomescreenMemoryPressureListener.kt */
/* JADX INFO: loaded from: classes26.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/HomescreenMemoryPressureListener;", "Lcom/amazon/rabbit/android/data/sync/MemoryPressureListener;", "newsfeedItemsDAO", "Lcom/amazon/rabbit/communication/homescreen/dao/NewsfeedItemsDAO;", "<init>", "(Lcom/amazon/rabbit/communication/homescreen/dao/NewsfeedItemsDAO;)V", "onMemoryPressure", "", "event", "Lcom/amazon/rabbit/android/data/sync/MemoryPressureEvent;", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HomescreenMemoryPressureListener implements MemoryPressureListener {
    private final NewsfeedItemsDAO newsfeedItemsDAO;

    /* JADX INFO: compiled from: HomescreenMemoryPressureListener.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MemoryPressureLevel.values().length];
            try {
                iArr[MemoryPressureLevel.MODERATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MemoryPressureLevel.LOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MemoryPressureLevel.CRITICAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public HomescreenMemoryPressureListener(NewsfeedItemsDAO newsfeedItemsDAO) {
        Intrinsics.checkNotNullParameter(newsfeedItemsDAO, "newsfeedItemsDAO");
        this.newsfeedItemsDAO = newsfeedItemsDAO;
    }

    @Override // com.amazon.rabbit.android.data.sync.MemoryPressureListener
    public void onMemoryPressure(MemoryPressureEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i2 = WhenMappings.$EnumSwitchMapping$0[event.getLevel().ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                RLog.w("HomescreenMemoryPressureListener", "Memory pressure LOW: clearing newsfeed cache", (Throwable) null);
                this.newsfeedItemsDAO.clearAllData();
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                RLog.w("HomescreenMemoryPressureListener", "Memory pressure CRITICAL: clearing newsfeed cache", (Throwable) null);
                this.newsfeedItemsDAO.clearAllData();
            }
        }
    }
}

package com.amazon.rabbit.android.accesspoints.data.lockers;

import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import java.util.List;
import kotlin.Metadata;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: LockerQRCodeOutput.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0002\u001a\u0018\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0002¨\u0006\u0006"}, d2 = {"count", "", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "", "", "stringify", "RabbitAndroidAccessPoints_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LockerQRCodeOutputKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int count(List<String> list) {
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String stringify(List<String> list) {
        String string;
        return (list == null || (string = list.toString()) == null) ? HttpUrl.PATH_SEGMENT_ENCODE_SET_URI : string;
    }
}

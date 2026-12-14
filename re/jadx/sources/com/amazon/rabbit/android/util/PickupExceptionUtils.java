package com.amazon.rabbit.android.util;

import com.amazon.rabbit.android.data.pickup.PackageException;
import com.amazon.rabbit.android.data.pickup.PickupException;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupExceptionUtils.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u001a\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001¨\u0006\n"}, d2 = {"filterExceptionsByScannableIds", "", "Lcom/amazon/rabbit/android/data/pickup/PickupException;", "pickupExceptions", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "", "", "getPickupExceptionsFromExceptionTypeAndScannableIds", "exceptionType", "Lcom/amazon/rabbit/android/data/pickup/PackageException;", "app_StandaloneDefaultPermProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PickupExceptionUtils {
    public static final List<PickupException> filterExceptionsByScannableIds(List<PickupException> pickupExceptions, Set<String> scannableIds) {
        Intrinsics.checkNotNullParameter(pickupExceptions, "pickupExceptions");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        ArrayList arrayList = new ArrayList();
        for (Object obj : pickupExceptions) {
            if (scannableIds.contains(((PickupException) obj).getScannableId())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final List<PickupException> getPickupExceptionsFromExceptionTypeAndScannableIds(PackageException exceptionType, List<String> scannableIds) {
        Intrinsics.checkNotNullParameter(exceptionType, "exceptionType");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        List<String> list = scannableIds;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new PickupException((String) it.next(), exceptionType));
        }
        return arrayList;
    }
}

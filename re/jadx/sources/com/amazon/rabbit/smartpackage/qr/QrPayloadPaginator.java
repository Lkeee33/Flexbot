package com.amazon.rabbit.smartpackage.qr;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.smartpackage.SmartPackageBuildingMatcherImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: QrPayloadPaginator.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0001\u0018\u0000 \f2\u00020\u0001:\u0001\fB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/smartpackage/qr/QrPayloadPaginator;", "", "<init>", "()V", "paginate", "", "Lcom/amazon/rabbit/smartpackage/qr/QrCodePayload;", "securityKey", "", "residentLines", "estimateHeaderSize", "", "Companion", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class QrPayloadPaginator {
    public static final int $stable = 0;
    private static final int HEADER_OVERHEAD_BYTES = 10;
    public static final int MAX_PAYLOAD_BYTES = 1600;
    private static final int NEWLINE_SEPARATOR_BYTES = 1;

    @Inject
    public QrPayloadPaginator() {
    }

    private final int estimateHeaderSize(String securityKey) {
        byte[] bytes = securityKey.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes.length + 10;
    }

    public final List<QrCodePayload> paginate(String securityKey, List<String> residentLines) {
        Intrinsics.checkNotNullParameter(securityKey, "securityKey");
        Intrinsics.checkNotNullParameter(residentLines, "residentLines");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iEstimateHeaderSize = estimateHeaderSize(securityKey);
        for (String str : residentLines) {
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            int length = bytes.length + 1;
            if (iEstimateHeaderSize + length > 1600 && !arrayList2.isEmpty()) {
                arrayList.add(arrayList2);
                arrayList2 = new ArrayList();
                iEstimateHeaderSize = estimateHeaderSize(securityKey);
            }
            arrayList2.add(str);
            iEstimateHeaderSize += length;
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(arrayList2);
        }
        int size = arrayList.size();
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            arrayList3.add(QrCodePayload.m19577boximpl(QrCodePayload.m19578constructorimpl(CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsJVMKt.listOf(securityKey + SmartPackageBuildingMatcherImpl.PIPE_DELIMITER + size + SmartPackageBuildingMatcherImpl.PIPE_DELIMITER + i3), (Iterable) obj), "\n", null, null, 0, null, null, 62, null))));
            i2 = i3;
        }
        return arrayList3;
    }
}

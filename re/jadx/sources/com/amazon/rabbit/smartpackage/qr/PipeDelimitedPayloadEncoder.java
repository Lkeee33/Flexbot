package com.amazon.rabbit.smartpackage.qr;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.smartpackage.SmartPackageBuildingMatcherImpl;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: PipeDelimitedPayloadEncoder.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0002¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/smartpackage/qr/PipeDelimitedPayloadEncoder;", "Lcom/amazon/rabbit/smartpackage/qr/QrPayloadEncoder;", "<init>", "()V", "buildResidentLine", "", "resident", "Lcom/amazon/rabbit/smartpackage/qr/ResidentData;", "sanitize", "value", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PipeDelimitedPayloadEncoder implements QrPayloadEncoder {
    public static final int $stable = 0;

    @Inject
    public PipeDelimitedPayloadEncoder() {
    }

    private final String sanitize(String value) {
        return StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(value, SmartPackageBuildingMatcherImpl.PIPE_DELIMITER, "/", false, 4, (Object) null), "\n", " ", false, 4, (Object) null);
    }

    @Override // com.amazon.rabbit.smartpackage.qr.QrPayloadEncoder
    public String buildResidentLine(ResidentData resident) {
        Intrinsics.checkNotNullParameter(resident, "resident");
        StringBuilder sb = new StringBuilder();
        sb.append(sanitize(resident.getPostcode()));
        sb.append(SmartPackageBuildingMatcherImpl.PIPE_DELIMITER);
        sb.append(sanitize(resident.getAddress()));
        sb.append(SmartPackageBuildingMatcherImpl.PIPE_DELIMITER);
        sb.append(sanitize(resident.getName()));
        for (String str : resident.getTrackingNumbers()) {
            sb.append(SmartPackageBuildingMatcherImpl.PIPE_DELIMITER);
            sb.append(str);
        }
        return sb.toString();
    }
}

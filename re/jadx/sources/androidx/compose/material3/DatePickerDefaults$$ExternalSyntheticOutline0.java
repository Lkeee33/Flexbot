package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import com.amazon.minerva.client.thirdparty.compliance.ChildProfileVerifier;
import com.amazon.rabbit.android.ees.gateway.EesSyncManager;
import com.amazon.rabbit.android.log.RLog;
import java.util.Arrays;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class DatePickerDefaults$$ExternalSyntheticOutline0 implements ChildProfileVerifier {
    public static String m(String str, String str2, int i2, Object[] objArr) {
        String str3 = String.format(str, Arrays.copyOf(objArr, i2));
        Intrinsics.checkNotNullExpressionValue(str3, str2);
        return str3;
    }

    public static void m(Composer composer, int i2, Function2 function2) {
        function2.invoke(composer, Integer.valueOf(i2));
        composer.endNode();
        composer.endReplaceGroup();
    }

    public static void m(String str, String str2, String str3) {
        RLog.e(str3, str + str2);
    }

    @Override // com.amazon.minerva.client.thirdparty.compliance.ChildProfileVerifier
    public boolean isChildProfile() {
        return EesSyncManager.lambda$new$1();
    }
}

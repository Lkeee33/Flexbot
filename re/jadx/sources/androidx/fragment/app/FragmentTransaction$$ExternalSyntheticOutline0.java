package androidx.fragment.app;

import com.amazon.device.utils.det.Domain;
import com.amazon.device.utils.det.DomainChooser;
import com.google.gson.JsonSyntaxException;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class FragmentTransaction$$ExternalSyntheticOutline0 implements DomainChooser {
    public static String m(String str, int i2, int i3, StringBuilder sb) {
        sb.append(i2);
        sb.append(str);
        sb.append(i3);
        return sb.toString();
    }

    public static String m(String str, String str2, String str3, String str4, List list) {
        return str + str2 + str3 + list + str4;
    }

    public static void m(JsonSyntaxException jsonSyntaxException, CancellableContinuation cancellableContinuation) {
        cancellableContinuation.resumeWith(Result.m21538constructorimpl(ResultKt.createFailure(jsonSyntaxException)));
    }

    @Override // com.amazon.device.utils.det.DomainChooser
    public Domain chooseDomain() {
        return Domain.PROD;
    }
}

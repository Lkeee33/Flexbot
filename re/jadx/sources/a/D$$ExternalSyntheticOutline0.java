package a;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import io.ktor.utils.io.core.internal.NumbersKt;
import java.util.List;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D$$ExternalSyntheticOutline0 implements Continuation {
    public static String m(StringBuilder sb, List list, String str) {
        sb.append(list);
        sb.append(str);
        return sb.toString();
    }

    public static KotlinNothingValueException m(long j2, String str) {
        NumbersKt.failLongToIntConversion(j2, str);
        return new KotlinNothingValueException();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return FcmBroadcastProcessor.lambda$startMessagingService$1(task);
    }
}

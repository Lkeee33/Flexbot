package aws.smithy.kotlin.runtime.telemetry.logging.slf4j;

import java.util.function.Supplier;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class Slf4j2xLogRecordBuilderAdapter$$ExternalSyntheticLambda0 implements Supplier {
    public final /* synthetic */ Function0 f$0;

    public /* synthetic */ Slf4j2xLogRecordBuilderAdapter$$ExternalSyntheticLambda0(Function0 function0) {
        this.f$0 = function0;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return Slf4j2xLogRecordBuilderAdapter.setMessage$lambda$0(this.f$0);
    }
}

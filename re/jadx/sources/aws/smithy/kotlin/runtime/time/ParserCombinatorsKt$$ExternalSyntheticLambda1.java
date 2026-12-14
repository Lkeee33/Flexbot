package aws.smithy.kotlin.runtime.time;

import android.content.Context;
import com.amazon.rabbit.android.presentation.activityhub.ActivityHubStateMachineActivity;
import com.amazon.rabbit.android.presentation.workhour.WorkHourSession;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class ParserCombinatorsKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ParserCombinatorsKt$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i2) {
            case 0:
                return ParserCombinatorsKt.tag$lambda$2((String) obj3, (String) obj, ((Integer) obj2).intValue());
            case 1:
                return ActivityHubStateMachineActivity.onCreate$lambda$0((ActivityHubStateMachineActivity) obj3, (Context) obj, (String) obj2);
            default:
                return Boolean.valueOf(WorkHourSession.isReminderAlreadyPopulated$lambda$0((WorkHourSession) obj3, (String) obj, ((Long) obj2).longValue()));
        }
    }
}

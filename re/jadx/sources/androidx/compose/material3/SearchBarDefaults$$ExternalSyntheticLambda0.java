package androidx.compose.material3;

import androidx.compose.runtime.saveable.MapSaverKt;
import androidx.compose.ui.focus.FocusState;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class SearchBarDefaults$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function1 f$0;

    public /* synthetic */ SearchBarDefaults$$ExternalSyntheticLambda0(Function1 function1, int i2) {
        this.$r8$classId = i2;
        this.f$0 = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Function1 function1 = this.f$0;
        switch (i2) {
            case 0:
                return SearchBarDefaults.InputField$lambda$38$lambda$37(function1, (FocusState) obj);
            default:
                return MapSaverKt.mapSaver$lambda$1(function1, (List) obj);
        }
    }
}

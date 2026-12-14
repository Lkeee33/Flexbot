package aws.smithy.kotlin.runtime.time;

import a.F$$ExternalSyntheticOutline3;
import androidx.room.InvalidationTracker$Companion$$ExternalSyntheticOutline0;
import aws.smithy.kotlin.runtime.SdkBaseException;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;

/* JADX INFO: compiled from: ParserCombinators.kt */
/* JADX INFO: loaded from: classes22.dex */
public class ParseException extends SdkBaseException {
    /* JADX WARN: Illegal instructions before constructor call */
    public ParseException(String str, String str2, int i2) {
        StringBuilder sbM = InvalidationTracker$Companion$$ExternalSyntheticOutline0.m(str, HistoryManagerImpl.INPUT_KEY, str2, "message", "parse `");
        F$$ExternalSyntheticOutline3.m(i2, str, "`: error at ", ": ", sbM);
        sbM.append(str2);
        super(sbM.toString());
    }
}

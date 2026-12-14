package com.amazon.rabbit.android.data.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.model.DocumentExtensionsKt;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.instruction.client.kotlin.Content;
import com.amazon.rabbit.instruction.client.kotlin.Document;
import com.amazon.rabbit.instruction.client.kotlin.Instruction;
import com.amazon.rabbit.instruction.client.kotlin.InstructionListContent;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: InstructionRepositoryImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/data/manager/DocumentWrapper;", "", "document", "Lcom/amazon/rabbit/instruction/client/kotlin/Document;", "lastUpdateTime", "Lorg/joda/time/DateTime;", "eTag", "", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/Document;Lorg/joda/time/DateTime;Ljava/lang/String;)V", "getDocument", "()Lcom/amazon/rabbit/instruction/client/kotlin/Document;", "getLastUpdateTime", "()Lorg/joda/time/DateTime;", "getETag", "()Ljava/lang/String;", "getInstructions", "", "Lcom/amazon/rabbit/instruction/client/kotlin/Instruction;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class DocumentWrapper {
    public static final int $stable = 8;
    private final Document document;
    private final String eTag;
    private final DateTime lastUpdateTime;

    public DocumentWrapper(Document document, DateTime lastUpdateTime, String eTag) {
        Intrinsics.checkNotNullParameter(document, "document");
        Intrinsics.checkNotNullParameter(lastUpdateTime, "lastUpdateTime");
        Intrinsics.checkNotNullParameter(eTag, "eTag");
        this.document = document;
        this.lastUpdateTime = lastUpdateTime;
        this.eTag = eTag;
    }

    public /* synthetic */ DocumentWrapper(Document document, DateTime dateTime, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(document, dateTime, (i2 & 4) != 0 ? "" : str);
    }

    public final Document getDocument() {
        return this.document;
    }

    public final String getETag() {
        return this.eTag;
    }

    public final List<Instruction> getInstructions() {
        if (!DocumentExtensionsKt.isInstructionDocument(this.document)) {
            RLog.wtf("DocumentWrapper", "The document is not an instruction document", (Throwable) null);
        }
        Content content = this.document.getContent();
        Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.InstructionListContent");
        return ((InstructionListContent) content).getInstructionList();
    }

    public final DateTime getLastUpdateTime() {
        return this.lastUpdateTime;
    }
}

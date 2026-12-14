package com.amazon.lastmile.polaroid;

import com.amazon.lastmile.itinerary.models.ItineraryQueries;
import com.withpersona.sdk2.inquiry.document.DocumentFile;
import com.withpersona.sdk2.inquiry.document.DocumentWorkflow;
import com.withpersona.sdk2.jsonlogic.operations.numeric.Addition;
import java.io.InputStream;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class ImageLoaderProvider$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ImageLoaderProvider$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ImageLoaderProvider.tryBitmapFactoryDecode$lambda$0((InputStream) obj);
            case 1:
                return ItineraryQueries.clearStopPositions$lambda$0((Function1) obj);
            case 2:
                return DocumentWorkflow.render$lambda$24((DocumentFile.Remote) obj);
            default:
                return Addition.evaluateLogic$lambda$0((List) obj);
        }
    }
}

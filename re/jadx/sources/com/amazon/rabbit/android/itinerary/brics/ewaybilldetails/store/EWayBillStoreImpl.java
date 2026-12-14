package com.amazon.rabbit.android.itinerary.brics.ewaybilldetails.store;

import android.content.Context;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.RLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EWayBillStoreImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0016\u0010\u000f\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/store/EWayBillStoreImpl;", "Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/store/EWayBillStore;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "billExists", "", "scannableId", "", "persistBill", "", "pdfBytes", "", "getReadableBillPath", "deleteStaleFiles", "currentScannableIds", "", "Companion", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EWayBillStoreImpl implements EWayBillStore {
    private static final String EWAY_BILL_FOLDER = "EWayBills";
    private static final String FILE_EXTENSION = ".pdf";
    private final Context context;

    @Inject
    public EWayBillStoreImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.amazon.rabbit.android.itinerary.brics.ewaybilldetails.store.EWayBillStore
    public boolean billExists(String scannableId) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        return new File(new File(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(this.context.getFilesDir().getPath(), "/EWayBills")), JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(scannableId, FILE_EXTENSION)).exists();
    }

    @Override // com.amazon.rabbit.android.itinerary.brics.ewaybilldetails.store.EWayBillStore
    public void deleteStaleFiles(List<String> currentScannableIds) {
        Intrinsics.checkNotNullParameter(currentScannableIds, "currentScannableIds");
        File file = new File(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(this.context.getFilesDir().getPath(), "/EWayBills"));
        if (file.exists() && file.isDirectory()) {
            List<String> list = currentScannableIds;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((String) it.next()) + FILE_EXTENSION);
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                int length = fileArrListFiles.length;
                for (int i2 = 0; i2 < length; i2++) {
                    File file2 = fileArrListFiles[i2];
                    if (!CollectionsKt___CollectionsKt.contains(arrayList, file2 != null ? file2.getName() : null) && file2 != null) {
                        file2.delete();
                    }
                }
            }
        }
    }

    @Override // com.amazon.rabbit.android.itinerary.brics.ewaybilldetails.store.EWayBillStore
    public String getReadableBillPath(String scannableId) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        String absolutePath = new File(new File(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(this.context.getFilesDir().getPath(), "/EWayBills")), JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(scannableId, FILE_EXTENSION)).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    @Override // com.amazon.rabbit.android.itinerary.brics.ewaybilldetails.store.EWayBillStore
    public void persistBill(byte[] pdfBytes, String scannableId) {
        Intrinsics.checkNotNullParameter(pdfBytes, "pdfBytes");
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        File file = new File(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(this.context.getFilesDir().getPath(), "/EWayBills"));
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file, JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(scannableId, FILE_EXTENSION)));
            try {
                fileOutputStream.write(pdfBytes);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (IOException e2) {
            RLog.e("EWayBillStoreImpl", "Exception occurred while saving files to disk", e2);
        }
    }
}

package androidx.compose.foundation.lazy.layout;

import a.Z$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVector;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;

/* JADX INFO: compiled from: IntervalList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a&\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0001H\u0002¨\u0006\u0006"}, d2 = {"binarySearch", "", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/lazy/layout/IntervalList$Interval;", "itemIndex", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class IntervalListKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> int binarySearch(MutableVector<IntervalList.Interval<T>> mutableVector, int i2) {
        int size = mutableVector.getSize() - 1;
        int i3 = 0;
        while (i3 < size) {
            int iM = Z$$ExternalSyntheticOutline0.m(size, i3, 2, i3);
            int startIndex = mutableVector.content[iM].getStartIndex();
            if (startIndex != i2) {
                if (startIndex < i2) {
                    i3 = iM + 1;
                    if (i2 < mutableVector.content[i3].getStartIndex()) {
                    }
                } else {
                    size = iM - 1;
                }
            }
            return iM;
        }
        return i3;
    }
}

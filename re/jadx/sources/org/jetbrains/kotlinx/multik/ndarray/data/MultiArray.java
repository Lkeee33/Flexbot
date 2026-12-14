package org.jetbrains.kotlinx.multik.ndarray.data;

import java.util.Iterator;
import java.util.List;
import kotlin.ranges.IntRange;
import org.jetbrains.kotlinx.multik.ndarray.data.Dimension;

/* JADX INFO: compiled from: MultiArrays.kt */
/* JADX INFO: loaded from: classes21.dex */
public interface MultiArray<T, D extends Dimension> {

    /* JADX INFO: compiled from: MultiArrays.kt */
    public static final class DefaultImpls {
        public static /* synthetic */ NDArray cat$default(MultiArray multiArray, List list, int i2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cat");
            }
            if ((i3 & 2) != 0) {
                i2 = 0;
            }
            return multiArray.cat(i2, list);
        }

        public static /* synthetic */ NDArray cat$default(MultiArray multiArray, MultiArray multiArray2, int i2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cat");
            }
            if ((i3 & 2) != 0) {
                i2 = 0;
            }
            return multiArray.cat(multiArray2, i2);
        }

        public static <T, D extends Dimension> DataType getDtype(MultiArray<T, D> multiArray) {
            return multiArray.getData().getDtype();
        }
    }

    NDArray cat(int i2, List list);

    NDArray<T, D> cat(MultiArray<T, D> multiArray, int i2);

    NDArray copy();

    NDArray deepCopy();

    NDArray flatten();

    MultiArray<T, ? extends Dimension> getBase();

    boolean getConsistent();

    MemoryView getData();

    D getDim();

    DataType getDtype();

    IntRange getIndices();

    MultiIndexProgression getMultiIndices();

    int getOffset();

    int[] getShape();

    int getSize();

    int[] getStrides();

    boolean isEmpty();

    boolean isNotEmpty();

    Iterator<T> iterator();

    NDArray unsqueeze(int... iArr);
}

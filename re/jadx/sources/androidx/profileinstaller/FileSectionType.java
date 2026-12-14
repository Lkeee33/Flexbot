package androidx.profileinstaller;

import androidx.room.AmbiguousColumnResolver$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes22.dex */
enum FileSectionType {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);

    private final long mValue;

    FileSectionType(long j2) {
        this.mValue = j2;
    }

    public static FileSectionType fromValue(long j2) {
        FileSectionType[] fileSectionTypeArrValues = values();
        for (int i2 = 0; i2 < fileSectionTypeArrValues.length; i2++) {
            if (fileSectionTypeArrValues[i2].getValue() == j2) {
                return fileSectionTypeArrValues[i2];
            }
        }
        throw new IllegalArgumentException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "Unsupported FileSection Type "));
    }

    public long getValue() {
        return this.mValue;
    }
}

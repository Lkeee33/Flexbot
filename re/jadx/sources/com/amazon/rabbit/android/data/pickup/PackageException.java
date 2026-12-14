package com.amazon.rabbit.android.data.pickup;

import com.amazon.rabbit.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PickupException.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/data/pickup/PackageException;", "", "text", "", "<init>", "(Ljava/lang/String;II)V", "getText", "()I", "MISSING_PACKAGE", "CUBE_OUT", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PackageException {
    MISSING_PACKAGE(R.string.package_exception_missing),
    CUBE_OUT(R.string.package_exception_cube_out);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int text;

    PackageException(int i2) {
        this.text = i2;
    }

    public static EnumEntries<PackageException> getEntries() {
        return $ENTRIES;
    }

    public final int getText() {
        return this.text;
    }
}

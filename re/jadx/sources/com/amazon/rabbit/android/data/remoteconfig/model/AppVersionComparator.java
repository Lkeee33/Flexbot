package com.amazon.rabbit.android.data.remoteconfig.model;

import com.amazonaws.services.s3.model.InstructionFileId;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: AppVersionComparator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 \u00112\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u00032\u00020\u0004:\u0001\u0011B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0002J\u001e\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bH\u0002¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/data/remoteconfig/model/AppVersionComparator;", "Ljava/util/Comparator;", "", "Lkotlin/Comparator;", "Ljava/io/Serializable;", "<init>", "()V", "compare", "", "version1", "version2", "compareVersions", "hasNonZeroRemaining", "", "parts", "", "startIndex", "Companion", "RabbitAndroidRemoteConfig-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppVersionComparator implements Comparator<String>, Serializable {
    private static final long serialVersionUID = 1;

    private final int compareVersions(String version1, String version2) {
        List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) version1, new String[]{InstructionFileId.DOT}, false, 0, 6, (Object) null);
        List<String> listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) version2, new String[]{InstructionFileId.DOT}, false, 0, 6, (Object) null);
        int iMin = Math.min(listSplit$default.size(), listSplit$default2.size());
        for (int i2 = 0; i2 < iMin; i2++) {
            if (!Intrinsics.areEqual(listSplit$default.get(i2), listSplit$default2.get(i2))) {
                return Intrinsics.compare(Long.parseLong(listSplit$default.get(i2)), Long.parseLong(listSplit$default2.get(i2)));
            }
        }
        if (listSplit$default.size() < listSplit$default2.size()) {
            return hasNonZeroRemaining(listSplit$default2, listSplit$default.size()) ? -1 : 0;
        }
        return (listSplit$default.size() <= listSplit$default2.size() || !hasNonZeroRemaining(listSplit$default, listSplit$default2.size())) ? 0 : 1;
    }

    private final boolean hasNonZeroRemaining(List<String> parts, int startIndex) {
        List<String> listSubList = parts.subList(startIndex, parts.size());
        if ((listSubList instanceof Collection) && listSubList.isEmpty()) {
            return false;
        }
        Iterator<T> it = listSubList.iterator();
        while (it.hasNext()) {
            if (Long.parseLong((String) it.next()) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Comparator
    public int compare(String version1, String version2) {
        Intrinsics.checkNotNullParameter(version1, "version1");
        Intrinsics.checkNotNullParameter(version2, "version2");
        if (StringsKt__StringsKt.contains$default((CharSequence) version1, (CharSequence) "3.x", false, 2, (Object) null)) {
            return 1;
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) version2, (CharSequence) "3.x", false, 2, (Object) null)) {
            return -1;
        }
        return compareVersions(version1, version2);
    }
}

package androidx.camera.core.processing;

import a.Q$$ExternalSyntheticOutline0;
import androidx.annotation.NonNull;
import androidx.core.util.Preconditions;
import com.amazon.rabbit.smartpackage.SmartPackageBuildingMatcherImpl;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class TargetUtils {
    private TargetUtils() {
    }

    public static void checkSupportedTargets(@NonNull Collection<Integer> collection, int i2) {
        boolean zContains = collection.contains(Integer.valueOf(i2));
        Locale locale = Locale.US;
        Preconditions.checkArgument(zContains, Q$$ExternalSyntheticOutline0.m("Effects target ", getHumanReadableName(i2), " is not in the supported list ", getHumanReadableNames(collection), InstructionFileId.DOT));
    }

    @NonNull
    public static String getHumanReadableName(int i2) {
        ArrayList arrayList = new ArrayList();
        if ((i2 & 4) != 0) {
            arrayList.add("IMAGE_CAPTURE");
        }
        if ((i2 & 1) != 0) {
            arrayList.add("PREVIEW");
        }
        if ((i2 & 2) != 0) {
            arrayList.add("VIDEO_CAPTURE");
        }
        return String.join(SmartPackageBuildingMatcherImpl.PIPE_DELIMITER, arrayList);
    }

    @NonNull
    private static String getHumanReadableNames(@NonNull Collection<Integer> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(getHumanReadableName(it.next().intValue()));
        }
        return "[" + String.join(", ", arrayList) + "]";
    }

    public static int getNumberOfTargets(int i2) {
        int i3 = 0;
        while (i2 != 0) {
            i3 += i2 & 1;
            i2 >>= 1;
        }
        return i3;
    }

    public static boolean isSuperset(int i2, int i3) {
        return (i2 & i3) == i3;
    }
}

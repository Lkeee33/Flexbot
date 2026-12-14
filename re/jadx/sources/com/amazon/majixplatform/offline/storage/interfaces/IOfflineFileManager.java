package com.amazon.majixplatform.offline.storage.interfaces;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: IOfflineFileManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001:\u0002-.J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H&J*\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H&J\u001a\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H&J(\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u0014\u001a\u00020\u0015H¦@¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\bH&J\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00052\u0006\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\bH&J\u0018\u0010\"\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0011J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050$2\u0006\u0010%\u001a\u00020\bH&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\bH&J\u0010\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\bH&J\u0010\u0010)\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\bH&J\u0010\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\bH&J\b\u0010,\u001a\u00020\u0005H&¨\u0006/À\u0006\u0003"}, d2 = {"Lcom/amazon/majixplatform/offline/storage/interfaces/IOfflineFileManager;", "", "createDirectory", "", "file", "Ljava/io/File;", "createFileIfNotPresent", RabbitGeoStudioLaunchContext.PARAM_PATH, "", "moveRecursively", "src", "dest", "moveRecursivelyAsync", "overwrite", "(Ljava/io/File;Ljava/io/File;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFile", "deleteRecursively", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRegionDirectory", "regionId", "mapCategory", "Lcom/amazon/majixplatform/offline/storage/interfaces/IOfflineFileManager$OfflineMapCategory;", "getTemporaryRegionDirectory", "deleteRegionDirectory", TypedValues.AttributesType.S_TARGET, "Lcom/amazon/majixplatform/offline/storage/interfaces/IOfflineFileManager$TargetDirectory;", "(Ljava/lang/String;Lcom/amazon/majixplatform/offline/storage/interfaces/IOfflineFileManager$TargetDirectory;Lcom/amazon/majixplatform/offline/storage/interfaces/IOfflineFileManager$OfflineMapCategory;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasRoomToDownload", "bufferedRegionSize", "", "createTempRegionDirectories", "createFile", "parent", "child", "calcMd5", "contentsOfDirectory", "", "dirPath", "deleteAllFilesInDirectory", "getCacheDir", "uniqueName", "getTotalSizeOfDir", "getTileStagingDirectory", "cellBasedRegionId", "getResourceStagingDirectory", "TargetDirectory", "OfflineMapCategory", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IOfflineFileManager {

    /* JADX INFO: compiled from: IOfflineFileManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: compiled from: IOfflineFileManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/majixplatform/offline/storage/interfaces/IOfflineFileManager$OfflineMapCategory;", "", "<init>", "(Ljava/lang/String;I)V", "CELL_BASED", "STATION_BASED", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum OfflineMapCategory {
        CELL_BASED,
        STATION_BASED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<OfflineMapCategory> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: IOfflineFileManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/majixplatform/offline/storage/interfaces/IOfflineFileManager$TargetDirectory;", "", "<init>", "(Ljava/lang/String;I)V", "MAIN", "TEMPORARY", "BOTH", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum TargetDirectory {
        MAIN,
        TEMPORARY,
        BOTH;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<TargetDirectory> getEntries() {
            return $ENTRIES;
        }
    }

    static /* synthetic */ Object deleteRegionDirectory$default(IOfflineFileManager iOfflineFileManager, String str, TargetDirectory targetDirectory, OfflineMapCategory offlineMapCategory, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteRegionDirectory");
        }
        if ((i2 & 4) != 0) {
            offlineMapCategory = OfflineMapCategory.STATION_BASED;
        }
        return iOfflineFileManager.deleteRegionDirectory(str, targetDirectory, offlineMapCategory, continuation);
    }

    static /* synthetic */ File getRegionDirectory$default(IOfflineFileManager iOfflineFileManager, String str, OfflineMapCategory offlineMapCategory, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRegionDirectory");
        }
        if ((i2 & 2) != 0) {
            offlineMapCategory = OfflineMapCategory.STATION_BASED;
        }
        return iOfflineFileManager.getRegionDirectory(str, offlineMapCategory);
    }

    static /* synthetic */ File getTemporaryRegionDirectory$default(IOfflineFileManager iOfflineFileManager, String str, OfflineMapCategory offlineMapCategory, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTemporaryRegionDirectory");
        }
        if ((i2 & 2) != 0) {
            offlineMapCategory = OfflineMapCategory.STATION_BASED;
        }
        return iOfflineFileManager.getTemporaryRegionDirectory(str, offlineMapCategory);
    }

    static /* synthetic */ Object moveRecursivelyAsync$default(IOfflineFileManager iOfflineFileManager, File file, File file2, boolean z2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: moveRecursivelyAsync");
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        return iOfflineFileManager.moveRecursivelyAsync(file, file2, z2, continuation);
    }

    Object calcMd5(File file, Continuation<? super String> continuation);

    List<File> contentsOfDirectory(String dirPath);

    boolean createDirectory(File file);

    File createFile(File parent, String child);

    File createFileIfNotPresent(String path);

    boolean createTempRegionDirectories(String regionId);

    boolean deleteAllFilesInDirectory(String dirPath);

    boolean deleteFile(File file);

    Object deleteRecursively(File file, Continuation<? super Boolean> continuation);

    Object deleteRegionDirectory(String str, TargetDirectory targetDirectory, OfflineMapCategory offlineMapCategory, Continuation<? super Boolean> continuation);

    File getCacheDir(String uniqueName);

    File getRegionDirectory(String regionId, OfflineMapCategory mapCategory);

    File getResourceStagingDirectory();

    File getTemporaryRegionDirectory(String regionId, OfflineMapCategory mapCategory);

    File getTileStagingDirectory(String cellBasedRegionId);

    long getTotalSizeOfDir(String dirPath);

    boolean hasRoomToDownload(long bufferedRegionSize);

    File moveRecursively(File src, File dest);

    Object moveRecursivelyAsync(File file, File file2, boolean z2, Continuation<? super File> continuation);
}

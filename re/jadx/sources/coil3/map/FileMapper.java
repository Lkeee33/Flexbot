package coil3.map;

import coil3.Uri;
import coil3.UriKt;
import coil3.request.Options;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: compiled from: FileMapper.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcoil3/map/FileMapper;", "Lcoil3/map/Mapper;", "Ljava/io/File;", "Lcoil3/Uri;", "<init>", "()V", "coil-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileMapper implements Mapper<File, Uri> {
    @Override // coil3.map.Mapper
    public final Uri map(Object obj, Options options) {
        return UriKt.Uri$default("file", null, ((File) obj).getPath(), null, null, null, 58, null);
    }
}

package com.withpersona.sdk2.inquiry.network.directFileUploader;

import com.withpersona.sdk2.inquiry.shared.VideoChunk;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-70a29783d277fb27d8fa9392e6d2debe48a31a47ff0536ee4b747c4b7b169cf9 */
/* JADX INFO: loaded from: classes19.dex */
public final class VideoChunkUtilsKt {
    public static final List<Pair<String, String>> toDirectFileUploadExtras(VideoChunk videoChunk) {
        videoChunk.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("chunk_number", videoChunk.chunkIndex);
        jSONObject.put("recording_start_time", videoChunk.startTime);
        jSONObject.put("is_last_chunk", videoChunk.isFinalChunk);
        return CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to("additional_file_metadata", jSONObject.toString()));
    }
}

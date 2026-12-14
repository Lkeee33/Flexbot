package androidx.media3.muxer;

import androidx.collection.SieveCacheKt;
import androidx.media3.common.C;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Util;
import androidx.media3.container.MdtaMetadataEntry;
import com.google.common.base.Preconditions;
import com.google.common.collect.Range;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes22.dex */
final class Mp4Writer {
    private static final int DEFAULT_MOOV_BOX_SIZE_BYTES = 400000;
    private static final String FREE_BOX_TYPE = "free";
    private static final long INTERLEAVE_DURATION_US = 1000000;
    private static final long MOOV_BOX_UPDATE_INTERVAL_US = 1000000;
    private final AnnexBToAvccConverter annexBToAvccConverter;
    private final List<Track> auxiliaryTracks;
    private boolean canWriteMoovAtStart;
    private final int freeSpaceAfterFtypInBytes;
    private final AtomicBoolean hasWrittenSamples;
    private Range<Long> lastMoovWritten;
    private long lastMoovWrittenAtSampleTimestampUs;
    private final int lastSampleDurationBehavior;
    private final LinearByteBufferAllocator linearByteBufferAllocator;
    private long mdatDataEnd;
    private long mdatEnd;
    private long mdatStart;
    private final MetadataCollector metadataCollector;
    private final SeekableMuxerOutput muxerOutput;
    private long reservedMoovSpaceEnd;
    private long reservedMoovSpaceStart;
    private final boolean sampleBatchingEnabled;
    private final boolean sampleCopyEnabled;
    private final List<Track> tracks;

    public Mp4Writer(SeekableMuxerOutput seekableMuxerOutput, MetadataCollector metadataCollector, AnnexBToAvccConverter annexBToAvccConverter, int i2, boolean z2, boolean z3, boolean z4, int i3) {
        this.muxerOutput = seekableMuxerOutput;
        this.metadataCollector = metadataCollector;
        this.annexBToAvccConverter = annexBToAvccConverter;
        this.lastSampleDurationBehavior = i2;
        this.sampleCopyEnabled = z2;
        this.sampleBatchingEnabled = z3;
        this.freeSpaceAfterFtypInBytes = i3 <= 0 ? z4 ? DEFAULT_MOOV_BOX_SIZE_BYTES : 0 : i3;
        this.tracks = new ArrayList();
        this.auxiliaryTracks = new ArrayList();
        this.hasWrittenSamples = new AtomicBoolean(false);
        this.canWriteMoovAtStart = z4;
        this.lastMoovWritten = Range.closed(0L, 0L);
        this.lastMoovWrittenAtSampleTimestampUs = 0L;
        this.linearByteBufferAllocator = new LinearByteBufferAllocator(0);
    }

    private ByteBuffer assembleCurrentMoovData() {
        return Boxes.moov(this.tracks, this.metadataCollector, false, this.lastSampleDurationBehavior);
    }

    private void doInterleave() throws IOException {
        boolean zMaybeWritePendingTrackSamples = maybeWritePendingTrackSamples(this.tracks);
        maybeWritePendingTrackSamples(this.auxiliaryTracks);
        if (zMaybeWritePendingTrackSamples && this.canWriteMoovAtStart) {
            maybeWriteMoovAtStart();
        }
    }

    private ByteBuffer getAxteBox() {
        ByteBuffer byteBufferFtyp = Boxes.ftyp();
        MetadataCollector metadataCollector = new MetadataCollector();
        MuxerUtil.populateAuxiliaryTracksMetadata(metadataCollector, this.metadataCollector.timestampData, true, this.auxiliaryTracks);
        ByteBuffer byteBufferMoov = Boxes.moov(this.auxiliaryTracks, metadataCollector, false, this.lastSampleDurationBehavior);
        return BoxUtils.concatenateBuffers(Boxes.getAxteBoxHeader(byteBufferMoov.remaining() + byteBufferFtyp.remaining()), byteBufferFtyp, byteBufferMoov);
    }

    private long getMdatExtensionAmount(long j2) {
        return Math.min(C.NANOS_PER_SECOND, Math.max(500000L, (long) (j2 * 0.2f)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$addAuxiliaryTrack$1(Track track, Track track2) {
        return Integer.compare(track.sortKey, track2.sortKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$addTrack$0(Track track, Track track2) {
        return Integer.compare(track.sortKey, track2.sortKey);
    }

    private void maybeExtendMdatAndRewriteMoov(long j2) throws IOException {
        if (this.canWriteMoovAtStart) {
            return;
        }
        long j3 = this.mdatDataEnd;
        if (j3 + j2 >= this.mdatEnd) {
            rewriteMoovWithMdatEmptySpace(getMdatExtensionAmount(j3) + j2);
        }
    }

    private void maybeWriteMoovAtStart() throws IOException {
        ByteBuffer byteBufferAssembleCurrentMoovData = assembleCurrentMoovData();
        int iRemaining = byteBufferAssembleCurrentMoovData.remaining();
        long jRemaining = byteBufferAssembleCurrentMoovData.remaining() + 8;
        long j2 = this.reservedMoovSpaceEnd;
        long j3 = this.reservedMoovSpaceStart;
        if (jRemaining <= j2 - j3) {
            this.muxerOutput.setPosition(j3);
            this.muxerOutput.write(byteBufferAssembleCurrentMoovData);
            this.muxerOutput.write(BoxUtils.wrapIntoBox(FREE_BOX_TYPE, ByteBuffer.allocate((int) ((this.reservedMoovSpaceEnd - this.muxerOutput.getPosition()) - 8))));
        } else {
            this.canWriteMoovAtStart = false;
            long j4 = this.mdatDataEnd;
            this.mdatEnd = j4;
            this.muxerOutput.setPosition(j4);
            this.muxerOutput.write(byteBufferAssembleCurrentMoovData);
            this.lastMoovWritten = Range.closed(Long.valueOf(this.mdatEnd), Long.valueOf(this.mdatEnd + ((long) iRemaining)));
            ByteBuffer byteBufferWrapIntoBox = BoxUtils.wrapIntoBox(FREE_BOX_TYPE, ByteBuffer.allocate((int) ((this.reservedMoovSpaceEnd - this.reservedMoovSpaceStart) - 8)));
            this.muxerOutput.setPosition(this.reservedMoovSpaceStart);
            this.muxerOutput.write(byteBufferWrapIntoBox);
        }
        updateMdatSize(this.mdatDataEnd - this.mdatStart);
    }

    private boolean maybeWritePendingTrackSamples(List<Track> list) throws IOException {
        boolean z2 = false;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Track track = list.get(i2);
            if (track.pendingSamplesBufferInfo.size() > 2) {
                if (((BufferInfo) Preconditions.checkNotNull(track.pendingSamplesBufferInfo.peekLast())).presentationTimeUs - ((BufferInfo) Preconditions.checkNotNull(track.pendingSamplesBufferInfo.peekFirst())).presentationTimeUs > 1000000) {
                    writePendingTrackSamples(track);
                    z2 = true;
                }
            }
        }
        return z2;
    }

    private void rewriteMoovWithMdatEmptySpace(long j2) throws IOException {
        safelyReplaceMoovAtEnd(Math.max(this.mdatEnd + j2, ((Long) this.lastMoovWritten.upperBound.endpoint()).longValue()), assembleCurrentMoovData());
    }

    private void safelyReplaceMoovAtEnd(long j2, ByteBuffer byteBuffer) throws IOException {
        Preconditions.checkState(j2 >= ((Long) this.lastMoovWritten.upperBound.endpoint()).longValue());
        Preconditions.checkState(j2 >= this.mdatEnd);
        this.muxerOutput.setPosition(j2);
        this.muxerOutput.write(BoxUtils.wrapIntoBox(FREE_BOX_TYPE, byteBuffer.duplicate()));
        long j3 = 8 + j2;
        this.mdatEnd = j3;
        updateMdatSize(j3 - this.mdatStart);
        this.lastMoovWritten = Range.closed(Long.valueOf(j2), Long.valueOf(j2 + ((long) byteBuffer.remaining())));
    }

    private void updateMdatSize(long j2) throws IOException {
        this.muxerOutput.setPosition(this.mdatStart + 8);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putLong(j2);
        byteBufferAllocate.flip();
        this.muxerOutput.write(byteBufferAllocate);
    }

    private void writeAxteBox() throws IOException {
        MdtaMetadataEntry auxiliaryTracksOffsetMetadata = MuxerUtil.getAuxiliaryTracksOffsetMetadata(0L);
        this.metadataCollector.addMetadata(auxiliaryTracksOffsetMetadata);
        ByteBuffer axteBox = getAxteBox();
        this.metadataCollector.addMetadata(MuxerUtil.getAuxiliaryTracksLengthMetadata(axteBox.remaining()));
        finalizeMoovBox();
        this.metadataCollector.removeMdtaMetadataEntry(auxiliaryTracksOffsetMetadata);
        this.metadataCollector.addMetadata(MuxerUtil.getAuxiliaryTracksOffsetMetadata(this.muxerOutput.getSize()));
        long size = this.muxerOutput.getSize();
        finalizeMoovBox();
        Preconditions.checkState(size == this.muxerOutput.getSize());
        SeekableMuxerOutput seekableMuxerOutput = this.muxerOutput;
        seekableMuxerOutput.setPosition(seekableMuxerOutput.getSize());
        this.muxerOutput.write(axteBox);
    }

    private void writeHeader() throws IOException {
        this.muxerOutput.setPosition(0L);
        this.muxerOutput.write(Boxes.ftyp());
        if (this.freeSpaceAfterFtypInBytes > 0) {
            this.reservedMoovSpaceStart = this.muxerOutput.getPosition();
            this.muxerOutput.write(BoxUtils.wrapIntoBox(FREE_BOX_TYPE, ByteBuffer.allocate(this.freeSpaceAfterFtypInBytes)));
            this.reservedMoovSpaceEnd = this.muxerOutput.getPosition();
        }
        this.mdatStart = this.muxerOutput.getPosition();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
        byteBufferAllocate.putInt(1);
        byteBufferAllocate.put(Util.getUtf8Bytes("mdat"));
        byteBufferAllocate.putLong(16L);
        byteBufferAllocate.flip();
        this.muxerOutput.write(byteBufferAllocate);
        long j2 = this.mdatStart + 16;
        this.mdatDataEnd = j2;
        if (this.canWriteMoovAtStart) {
            j2 = Long.MAX_VALUE;
        }
        this.mdatEnd = j2;
    }

    private void writePendingTrackSamples(Track track) throws IOException {
        Preconditions.checkState(track.pendingSamplesByteBuffer.size() == track.pendingSamplesBufferInfo.size());
        if (track.pendingSamplesBufferInfo.isEmpty()) {
            return;
        }
        if (!this.hasWrittenSamples.getAndSet(true)) {
            writeHeader();
        }
        Iterator<ByteBuffer> it = track.pendingSamplesByteBuffer.iterator();
        long jLimit = 0;
        while (it.hasNext()) {
            jLimit += (long) it.next().limit();
        }
        maybeExtendMdatAndRewriteMoov(jLimit);
        track.writtenChunkOffsets.add(Long.valueOf(this.mdatDataEnd));
        track.writtenChunkSampleCounts.add(Integer.valueOf(track.pendingSamplesBufferInfo.size()));
        do {
            BufferInfo bufferInfoRemoveFirst = track.pendingSamplesBufferInfo.removeFirst();
            ByteBuffer byteBufferRemoveFirst = track.pendingSamplesByteBuffer.removeFirst();
            if (AnnexBUtils.doesSampleContainAnnexBNalUnits(track.format)) {
                byteBufferRemoveFirst = this.annexBToAvccConverter.process(byteBufferRemoveFirst, this.linearByteBufferAllocator);
                bufferInfoRemoveFirst = new BufferInfo(bufferInfoRemoveFirst.presentationTimeUs, byteBufferRemoveFirst.remaining(), bufferInfoRemoveFirst.flags);
            }
            maybeExtendMdatAndRewriteMoov(byteBufferRemoveFirst.remaining());
            this.muxerOutput.setPosition(this.mdatDataEnd);
            this.mdatDataEnd += (long) this.muxerOutput.write(byteBufferRemoveFirst);
            this.linearByteBufferAllocator.reset();
            track.writtenSamples.add(bufferInfoRemoveFirst);
        } while (!track.pendingSamplesBufferInfo.isEmpty());
        Preconditions.checkState(this.mdatDataEnd <= this.mdatEnd);
    }

    public Track addAuxiliaryTrack(int i2, int i3, Format format) {
        Track track = new Track(i2, format, i3, this.sampleCopyEnabled);
        this.auxiliaryTracks.add(track);
        Collections.sort(this.auxiliaryTracks, new Mp4Writer$$ExternalSyntheticLambda0());
        return track;
    }

    public Track addTrack(int i2, int i3, Format format) {
        Track track = new Track(i2, format, i3, this.sampleCopyEnabled);
        this.tracks.add(track);
        Collections.sort(this.tracks, new Mp4Writer$$ExternalSyntheticLambda1());
        return track;
    }

    public void finalizeMoovBox() throws IOException {
        if (this.canWriteMoovAtStart) {
            maybeWriteMoovAtStart();
            return;
        }
        ByteBuffer byteBufferAssembleCurrentMoovData = assembleCurrentMoovData();
        int iRemaining = byteBufferAssembleCurrentMoovData.remaining();
        long j2 = iRemaining + 8;
        if (this.mdatEnd - this.mdatDataEnd < j2) {
            safelyReplaceMoovAtEnd(((Long) this.lastMoovWritten.upperBound.endpoint()).longValue() + j2, byteBufferAssembleCurrentMoovData);
            Preconditions.checkState(this.mdatEnd - this.mdatDataEnd >= j2);
        }
        long j3 = this.mdatDataEnd;
        this.muxerOutput.setPosition(j3);
        this.muxerOutput.write(byteBufferAssembleCurrentMoovData);
        long j4 = ((long) iRemaining) + j3;
        long jLongValue = ((Long) this.lastMoovWritten.upperBound.endpoint()).longValue() - j4;
        Preconditions.checkState(jLongValue < SieveCacheKt.NodeLinkMask);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putInt((int) jLongValue);
        byteBufferAllocate.put(Util.getUtf8Bytes(FREE_BOX_TYPE));
        byteBufferAllocate.flip();
        this.muxerOutput.write(byteBufferAllocate);
        this.mdatEnd = j3;
        updateMdatSize(j3 - this.mdatStart);
        this.lastMoovWritten = Range.closed(Long.valueOf(j3), Long.valueOf(j3 + ((long) byteBufferAssembleCurrentMoovData.limit())));
        this.muxerOutput.truncate(j4);
    }

    public void finishWritingSamplesAndFinalizeMoovBox() throws IOException {
        for (int i2 = 0; i2 < this.tracks.size(); i2++) {
            writePendingTrackSamples(this.tracks.get(i2));
        }
        for (int i3 = 0; i3 < this.auxiliaryTracks.size(); i3++) {
            writePendingTrackSamples(this.auxiliaryTracks.get(i3));
        }
        if (this.hasWrittenSamples.get()) {
            finalizeMoovBox();
            if (this.auxiliaryTracks.isEmpty()) {
                return;
            }
            writeAxteBox();
        }
    }

    public void writeSampleData(Track track, ByteBuffer byteBuffer, BufferInfo bufferInfo) throws IOException {
        if (Objects.equals(track.format.sampleMimeType, MimeTypes.VIDEO_AV1) && track.format.initializationData.isEmpty() && track.parsedCsd == null) {
            track.parsedCsd = Av1ConfigUtil.createAv1CodecConfigurationRecord(byteBuffer.duplicate());
        }
        track.writeSampleData(byteBuffer, bufferInfo);
        if (this.sampleBatchingEnabled) {
            doInterleave();
            return;
        }
        writePendingTrackSamples(track);
        boolean zContains = this.tracks.contains(track);
        long j2 = bufferInfo.presentationTimeUs;
        if (zContains && this.canWriteMoovAtStart && j2 - this.lastMoovWrittenAtSampleTimestampUs >= 1000000) {
            maybeWriteMoovAtStart();
            this.lastMoovWrittenAtSampleTimestampUs = j2;
        }
    }
}

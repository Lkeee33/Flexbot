package com.amazon.ion.impl;

import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes24.dex */
final class UnifiedSavePointManagerX {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int FREE_LIST_LIMIT = 20;
    UnifiedInputBufferX _buffer;
    int _free_count;
    int _open_save_points;
    UnifiedInputStreamX _stream;
    SavePoint _inuse = null;
    SavePoint _free = null;
    SavePoint _active_stack = null;

    public static class SavePoint {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private int _end_idx;
        private int _end_pos;
        private SavePoint _next;
        private SavePoint _next_active;
        private UnifiedSavePointManagerX _owner;
        private SavePoint _prev;
        private int _prev_idx;
        private int _prev_limit;
        private long _prev_line_count;
        private long _prev_line_start;
        private int _prev_pos;
        private int _start_idx;
        private long _start_line_count;
        private long _start_line_start;
        private int _start_pos;
        private SavePointState _state;

        public enum SavePointState {
            CLEAR,
            DEFINED,
            ACTIVE
        }

        public SavePoint(UnifiedSavePointManagerX unifiedSavePointManagerX) {
            clear();
            this._owner = unifiedSavePointManagerX;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void set_end_pos(int i2, int i3) {
            this._end_idx = i2;
            this._end_pos = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void set_prev_pos(int i2, int i3, int i4, long j2, long j3) {
            this._prev_idx = i2;
            this._prev_pos = i3;
            this._prev_limit = i4;
            this._prev_line_count = j2;
            this._prev_line_start = j3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void set_start_pos(int i2, int i3, long j2, long j3) {
            this._state = SavePointState.DEFINED;
            this._start_idx = i2;
            this._start_pos = i3;
            this._start_line_count = j2;
            this._start_line_start = j3;
        }

        public final void clear() {
            if (isDefined()) {
                this._owner.save_point_clear(this);
            }
            this._state = SavePointState.CLEAR;
            this._start_idx = -1;
            this._end_idx = -1;
            this._prev_idx = -1;
        }

        public final void free() {
            this._owner.savePointFree(this);
        }

        public final long getEndFilePosition() {
            int i2 = this._end_idx;
            if (i2 == -1) {
                return -1L;
            }
            return this._owner._buffer.getPage(i2).getFilePosition(this._end_pos);
        }

        public final int getEndIdx() {
            return this._end_idx;
        }

        public final int getEndPos() {
            return this._end_pos;
        }

        public final int getPrevIdx() {
            return this._prev_idx;
        }

        public final int getPrevLimit() {
            return this._prev_limit;
        }

        public final long getPrevLineNumber() {
            return this._prev_line_count;
        }

        public final long getPrevLineStart() {
            return this._prev_line_start;
        }

        public final int getPrevPos() {
            return this._prev_pos;
        }

        public final long getStartFilePosition() {
            int i2 = this._start_idx;
            if (i2 == -1) {
                return -1L;
            }
            return this._owner._buffer.getPage(i2).getFilePosition(this._start_pos);
        }

        public final int getStartIdx() {
            return this._start_idx;
        }

        public final long getStartLineNumber() {
            return this._start_line_count;
        }

        public final long getStartLineStart() {
            return this._start_line_start;
        }

        public final int getStartPos() {
            return this._start_pos;
        }

        public final boolean isActive() {
            return this._state == SavePointState.ACTIVE;
        }

        public final boolean isClear() {
            return this._state == SavePointState.CLEAR;
        }

        public final boolean isDefined() {
            SavePointState savePointState = this._state;
            return savePointState == SavePointState.DEFINED || savePointState == SavePointState.ACTIVE;
        }

        public final long length() {
            if (this._start_idx == -1 || this._end_idx == -1) {
                return 0L;
            }
            return this._owner.lengthOf(this);
        }

        public final void markEnd() {
            this._owner.save_point_mark_end(this, 0);
        }

        public final void markEnd(int i2) {
            this._owner.save_point_mark_end(this, i2);
        }

        public final void set_active() {
            this._state = SavePointState.ACTIVE;
        }

        public final void set_inactive() {
            this._state = SavePointState.DEFINED;
        }

        public final void start(long j2, long j3) {
            this._owner.save_point_start(this, j2, j3);
        }
    }

    public UnifiedSavePointManagerX(UnifiedInputStreamX unifiedInputStreamX) {
        this._stream = unifiedInputStreamX;
        this._buffer = unifiedInputStreamX._buffer;
    }

    private final void end_point_too_far(int i2) {
        throw new IllegalArgumentException(ExifInterface$$ExternalSyntheticOutline0.m("]", this._buffer.getCurrentPageIdx(), Recorder$$ExternalSyntheticLambda17.m(i2, "end point [", "] must be within 1 page of current [")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void save_point_clear(SavePoint savePoint) {
        if (savePoint.isClear()) {
            return;
        }
        int startIdx = savePoint.getStartIdx();
        if ((savePoint.getEndIdx() == -1 && startIdx == -1) || startIdx == -1) {
            return;
        }
        this._open_save_points--;
        save_point_unpin(savePoint);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void save_point_mark_end(SavePoint savePoint, int i2) {
        if (savePoint.isActive()) {
            throw new IllegalArgumentException("you can't start an active save point");
        }
        UnifiedDataPageX currentPage = this._buffer.getCurrentPage();
        int currentPageIdx = this._buffer.getCurrentPageIdx();
        int bufferLimit = this._stream._pos + i2;
        if (i2 != 0) {
            if (bufferLimit >= currentPage.getBufferLimit()) {
                bufferLimit -= currentPage.getOriginalStartingOffset();
                currentPageIdx++;
                currentPage = this._buffer.getPage(currentPageIdx);
            } else if (bufferLimit < currentPage.getStartingOffset()) {
                int originalStartingOffset = bufferLimit - currentPage.getOriginalStartingOffset();
                currentPageIdx--;
                currentPage = this._buffer.getPage(currentPageIdx);
                bufferLimit = currentPage.getBufferLimit() - originalStartingOffset;
            }
            if (currentPage == null || bufferLimit >= currentPage.getBufferLimit() || bufferLimit < currentPage.getStartingOffset()) {
                end_point_too_far(currentPageIdx);
            }
        }
        savePoint.set_end_pos(currentPageIdx, bufferLimit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SavePoint save_point_start(SavePoint savePoint, long j2, long j3) {
        if (savePoint.isDefined()) {
            throw new IllegalArgumentException("you can't start an active save point");
        }
        int currentPageIdx = this._buffer.getCurrentPageIdx();
        this._buffer.incLock();
        savePoint.set_start_pos(currentPageIdx, this._stream._pos, j2, j3);
        this._open_save_points++;
        return savePoint;
    }

    private final void save_point_unpin(SavePoint savePoint) {
        if (savePoint.isActive()) {
            throw new IllegalArgumentException("you can't release an active save point");
        }
        if (this._buffer.decLock() && this._open_save_points == 0) {
            this._buffer.resetToCurrentPage();
        }
    }

    public final boolean isSavePointOpen() {
        return this._open_save_points > 0;
    }

    public final long lengthOf(SavePoint savePoint) {
        int startIdx = savePoint.getStartIdx();
        int endIdx = savePoint.getEndIdx();
        if (startIdx == -1 || endIdx == -1) {
            return 0L;
        }
        if (startIdx == endIdx) {
            return savePoint.getEndPos() - savePoint.getStartPos();
        }
        UnifiedDataPageX page = this._buffer.getPage(startIdx);
        return this._buffer.getPage(endIdx).getFilePosition(savePoint.getEndPos()) - page.getFilePosition(savePoint.getStartPos());
    }

    public final SavePoint savePointActiveTop() {
        return this._active_stack;
    }

    public final SavePoint savePointAllocate() {
        SavePoint savePoint = this._free;
        if (savePoint != null) {
            this._free = savePoint._next;
            this._free_count--;
            savePoint.clear();
        } else {
            savePoint = new SavePoint(this);
        }
        savePoint._next = this._inuse;
        savePoint._prev = null;
        SavePoint savePoint2 = this._inuse;
        if (savePoint2 != null) {
            savePoint2._prev = savePoint;
            return savePoint;
        }
        this._inuse = savePoint;
        return savePoint;
    }

    public final void savePointFree(SavePoint savePoint) {
        if (this._free_count >= 20) {
            return;
        }
        if (savePoint._prev == null) {
            savePoint._prev = savePoint._next;
        } else {
            this._inuse = savePoint._next;
        }
        if (savePoint._next != null) {
            savePoint._next._prev = savePoint._prev;
        }
        savePoint._next = this._free;
        this._free = savePoint;
        this._free_count++;
    }

    public final void savePointPopActive(SavePoint savePoint) {
        if (savePoint != this._active_stack) {
            throw new IllegalArgumentException("save point being released isn't currently active");
        }
        this._active_stack = savePoint._next_active;
        savePoint._next_active = null;
        savePoint.set_inactive();
        this._stream.save_point_reset_to_prev(savePoint);
    }

    public final void savePointPushActive(SavePoint savePoint, long j2, long j3) {
        int currentPageIdx = this._buffer.getCurrentPageIdx();
        UnifiedInputStreamX unifiedInputStreamX = this._stream;
        int i2 = unifiedInputStreamX._pos;
        int i3 = unifiedInputStreamX._limit;
        this._buffer.getPage(currentPageIdx);
        savePoint.set_prev_pos(currentPageIdx, i2, i3, j2, j3);
        savePoint._next_active = this._active_stack;
        this._active_stack = savePoint;
        savePoint.set_active();
        int startIdx = savePoint.getStartIdx();
        int startPos = savePoint.getStartPos();
        UnifiedDataPageX page = this._buffer.getPage(startIdx);
        this._stream.make_page_current(page, startIdx, startPos, savePoint.getEndIdx() != savePoint.getStartIdx() ? page.getBufferLimit() : savePoint.getEndPos());
    }
}

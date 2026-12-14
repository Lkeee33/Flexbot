package com.amazon.ion;

import com.amazon.ion.BufferConfiguration;
import com.amazon.ion.impl._Private_IonConstants;

/* JADX INFO: loaded from: classes24.dex */
public abstract class BufferConfiguration<Configuration extends BufferConfiguration<Configuration>> {
    private final DataHandler dataHandler;
    private final int initialBufferSize;
    private final int maximumBufferSize;
    private final OversizedValueHandler oversizedValueHandler;

    public static abstract class Builder<Configuration extends BufferConfiguration<Configuration>, BuilderType extends Builder<Configuration, BuilderType>> {
        static final int DEFAULT_INITIAL_BUFFER_SIZE = 32768;
        private int initialBufferSize = 32768;
        private int maximumBufferSize = _Private_IonConstants.ARRAY_MAXIMUM_SIZE;
        private OversizedValueHandler oversizedValueHandler = null;
        private DataHandler dataHandler = null;

        public abstract Configuration build();

        public final DataHandler getDataHandler() {
            return this.dataHandler;
        }

        public final int getInitialBufferSize() {
            return this.initialBufferSize;
        }

        public int getMaximumBufferSize() {
            return this.maximumBufferSize;
        }

        public abstract int getMinimumMaximumBufferSize();

        public abstract DataHandler getNoOpDataHandler();

        public abstract OversizedValueHandler getNoOpOversizedValueHandler();

        public final OversizedValueHandler getOversizedValueHandler() {
            return this.oversizedValueHandler;
        }

        public abstract OversizedValueHandler getThrowingOversizedValueHandler();

        public final BuilderType onData(DataHandler dataHandler) {
            this.dataHandler = dataHandler;
            return this;
        }

        public final BuilderType onOversizedValue(OversizedValueHandler oversizedValueHandler) {
            this.oversizedValueHandler = oversizedValueHandler;
            return this;
        }

        public final BuilderType withInitialBufferSize(int i2) {
            this.initialBufferSize = i2;
            return this;
        }

        public final BuilderType withMaximumBufferSize(int i2) {
            this.maximumBufferSize = i2;
            return this;
        }
    }

    @FunctionalInterface
    public interface DataHandler {
        void onData(int i2);
    }

    @FunctionalInterface
    public interface OversizedValueHandler {
        void onOversizedValue();
    }

    public BufferConfiguration(Builder<Configuration, ?> builder) {
        int initialBufferSize = builder.getInitialBufferSize();
        this.initialBufferSize = initialBufferSize;
        int maximumBufferSize = builder.getMaximumBufferSize();
        this.maximumBufferSize = maximumBufferSize;
        if (initialBufferSize > maximumBufferSize) {
            throw new IllegalArgumentException("Initial buffer size may not exceed the maximum buffer size.");
        }
        if (maximumBufferSize < builder.getMinimumMaximumBufferSize()) {
            throw new IllegalArgumentException(String.format("Maximum buffer size must be at least %d bytes.", Integer.valueOf(builder.getMinimumMaximumBufferSize())));
        }
        if (builder.getOversizedValueHandler() == null) {
            requireMaximumBufferSize();
            this.oversizedValueHandler = builder.getThrowingOversizedValueHandler();
        } else {
            this.oversizedValueHandler = builder.getOversizedValueHandler();
        }
        if (builder.getDataHandler() == null) {
            this.dataHandler = builder.getNoOpDataHandler();
        } else {
            this.dataHandler = builder.getDataHandler();
        }
    }

    public final DataHandler getDataHandler() {
        return this.dataHandler;
    }

    public final int getInitialBufferSize() {
        return this.initialBufferSize;
    }

    public final int getMaximumBufferSize() {
        return this.maximumBufferSize;
    }

    public final OversizedValueHandler getOversizedValueHandler() {
        return this.oversizedValueHandler;
    }

    public void requireMaximumBufferSize() {
        if (this.maximumBufferSize < 2147483639) {
            throw new IllegalArgumentException("Must specify an OversizedValueHandler when a custom maximum buffer size is specified.");
        }
    }
}

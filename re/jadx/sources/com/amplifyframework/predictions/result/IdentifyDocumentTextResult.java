package com.amplifyframework.predictions.result;

import androidx.annotation.NonNull;
import com.amplifyframework.predictions.models.BoundedKeyValue;
import com.amplifyframework.predictions.models.IdentifiedText;
import com.amplifyframework.predictions.models.Selection;
import com.amplifyframework.predictions.models.Table;
import com.amplifyframework.util.Immutable;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public final class IdentifyDocumentTextResult implements IdentifyResult {
    private final String fullText;
    private final List<BoundedKeyValue> keyValues;
    private final List<IdentifiedText> lines;
    private final List<String> rawLineText;
    private final List<Selection> selections;
    private final List<Table> tables;
    private final List<IdentifiedText> words;

    public static final class Builder {
        private String fullText;
        private List<BoundedKeyValue> keyValues;
        private List<IdentifiedText> lines;
        private List<String> rawLineText;
        private List<Selection> selections;
        private List<Table> tables;
        private List<IdentifiedText> words;

        private Builder() {
            List list = Collections.EMPTY_LIST;
            this.rawLineText = list;
            this.words = list;
            this.lines = list;
            this.selections = list;
            this.tables = list;
            this.keyValues = list;
        }

        public /* synthetic */ Builder(int i2) {
            this();
        }

        @NonNull
        public IdentifyDocumentTextResult build() {
            return new IdentifyDocumentTextResult(this, 0);
        }

        @NonNull
        public Builder fullText(@NonNull String str) {
            Objects.requireNonNull(str);
            this.fullText = str;
            return this;
        }

        @NonNull
        public String getFullText() {
            String str = this.fullText;
            Objects.requireNonNull(str);
            return str;
        }

        @NonNull
        public List<BoundedKeyValue> getKeyValues() {
            List<BoundedKeyValue> list = this.keyValues;
            Objects.requireNonNull(list);
            return list;
        }

        @NonNull
        public List<IdentifiedText> getLines() {
            List<IdentifiedText> list = this.lines;
            Objects.requireNonNull(list);
            return list;
        }

        @NonNull
        public List<String> getRawLineText() {
            List<String> list = this.rawLineText;
            Objects.requireNonNull(list);
            return list;
        }

        @NonNull
        public List<Selection> getSelections() {
            List<Selection> list = this.selections;
            Objects.requireNonNull(list);
            return list;
        }

        @NonNull
        public List<Table> getTables() {
            List<Table> list = this.tables;
            Objects.requireNonNull(list);
            return list;
        }

        @NonNull
        public List<IdentifiedText> getWords() {
            List<IdentifiedText> list = this.words;
            Objects.requireNonNull(list);
            return list;
        }

        @NonNull
        public Builder keyValues(@NonNull List<BoundedKeyValue> list) {
            Objects.requireNonNull(list);
            this.keyValues = list;
            return this;
        }

        @NonNull
        public Builder lines(@NonNull List<IdentifiedText> list) {
            Objects.requireNonNull(list);
            this.lines = list;
            return this;
        }

        @NonNull
        public Builder rawLineText(@NonNull List<String> list) {
            Objects.requireNonNull(list);
            this.rawLineText = list;
            return this;
        }

        @NonNull
        public Builder selections(@NonNull List<Selection> list) {
            Objects.requireNonNull(list);
            this.selections = list;
            return this;
        }

        @NonNull
        public Builder tables(@NonNull List<Table> list) {
            Objects.requireNonNull(list);
            this.tables = list;
            return this;
        }

        @NonNull
        public Builder words(@NonNull List<IdentifiedText> list) {
            Objects.requireNonNull(list);
            this.words = list;
            return this;
        }
    }

    private IdentifyDocumentTextResult(Builder builder) {
        this.fullText = builder.getFullText();
        this.rawLineText = builder.getRawLineText();
        this.words = builder.getWords();
        this.lines = builder.getLines();
        this.selections = builder.getSelections();
        this.tables = builder.getTables();
        this.keyValues = builder.getKeyValues();
    }

    public /* synthetic */ IdentifyDocumentTextResult(Builder builder, int i2) {
        this(builder);
    }

    @NonNull
    public static Builder builder() {
        return new Builder(0);
    }

    @NonNull
    public String getFullText() {
        return this.fullText;
    }

    @NonNull
    public List<BoundedKeyValue> getKeyValues() {
        return Immutable.of(this.keyValues);
    }

    @NonNull
    public List<IdentifiedText> getLines() {
        return Immutable.of(this.lines);
    }

    @NonNull
    public List<String> getRawLineText() {
        return Immutable.of(this.rawLineText);
    }

    @NonNull
    public List<Selection> getSelections() {
        return Immutable.of(this.selections);
    }

    @NonNull
    public List<Table> getTables() {
        return Immutable.of(this.tables);
    }

    @NonNull
    public List<IdentifiedText> getWords() {
        return Immutable.of(this.words);
    }
}

package com.ppy.nfclib.reader;

import android.nfc.NfcAdapter;
import android.nfc.Tag;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Landroid/nfc/NfcAdapter$ReaderCallback;"}, k = 3, mv = {1, 5, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
final class KikKatCardReader$mReaderCallback$2 extends Lambda implements Function0<NfcAdapter.ReaderCallback> {
    final KikKatCardReader this$0;

    KikKatCardReader$mReaderCallback$2(KikKatCardReader kikKatCardReader) {
        super(0);
        this.this$0 = kikKatCardReader;
    }

    public static final void m167invoke$lambda0(KikKatCardReader this$0, Tag tag) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullExpressionValue(tag, "tag");
        this$0.dispatchTag(tag);
    }

    @Override // kotlin.jvm.functions.Function0
    public final NfcAdapter.ReaderCallback invoke() {
        final KikKatCardReader kikKatCardReader = this.this$0;
        return new NfcAdapter.ReaderCallback() {
            @Override // android.nfc.NfcAdapter.ReaderCallback
            public final void onTagDiscovered(Tag tag) {
                KikKatCardReader$mReaderCallback$2.m167invoke$lambda0(kikKatCardReader, tag);
            }
        };
    }
}

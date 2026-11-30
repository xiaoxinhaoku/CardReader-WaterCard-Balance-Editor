package com.ppy.nfclib.reader;

import android.app.Activity;
import android.nfc.NfcAdapter;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ppy.nfclib.CardReaderInnerCallback;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KikKatCardReader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/ppy/nfclib/reader/KikKatCardReader;", "Lcom/ppy/nfclib/reader/BaseCardReader;", "activity", "Landroid/app/Activity;", "mCardReaderInnerCallback", "Lcom/ppy/nfclib/CardReaderInnerCallback;", "(Landroid/app/Activity;Lcom/ppy/nfclib/CardReaderInnerCallback;)V", "getActivity", "()Landroid/app/Activity;", "extra", "Landroid/os/Bundle;", "getExtra", "()Landroid/os/Bundle;", "extra$delegate", "Lkotlin/Lazy;", "getMCardReaderInnerCallback", "()Lcom/ppy/nfclib/CardReaderInnerCallback;", "mReaderCallback", "Landroid/nfc/NfcAdapter$ReaderCallback;", "getMReaderCallback", "()Landroid/nfc/NfcAdapter$ReaderCallback;", "mReaderCallback$delegate", "disableCardReader", "", "enableCardReader", "enablePlatformSound", "enableSound", "", "setReaderPresenceCheckDelay", "delay", "", "Companion", "nfclib_release"}, k = 1, mv = {1, 5, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class KikKatCardReader extends BaseCardReader {
    private static final int PLATFORM_SOUND = 256;
    private final Activity activity;

    /* JADX INFO: renamed from: extra$delegate, reason: from kotlin metadata */
    private final Lazy extra;
    private final CardReaderInnerCallback mCardReaderInnerCallback;

    /* JADX INFO: renamed from: mReaderCallback$delegate, reason: from kotlin metadata */
    private final Lazy mReaderCallback;
    private static int READER_FLAG = 129;

    @Override // com.ppy.nfclib.reader.BaseCardReader, com.ppy.nfclib.reader.NfcCardReader
    public Activity getActivity() {
        return this.activity;
    }

    @Override // com.ppy.nfclib.reader.BaseCardReader, com.ppy.nfclib.reader.NfcCardReader
    public CardReaderInnerCallback getMCardReaderInnerCallback() {
        return this.mCardReaderInnerCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KikKatCardReader(Activity activity, CardReaderInnerCallback cardReaderInnerCallback) {
        super(activity, cardReaderInnerCallback);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.mCardReaderInnerCallback = cardReaderInnerCallback;
        this.mReaderCallback = LazyKt.lazy(new KikKatCardReader$mReaderCallback$2(this));
        this.extra = LazyKt.lazy(new Function0<Bundle>() { // from class: com.ppy.nfclib.reader.KikKatCardReader$extra$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Bundle invoke() {
                return new Bundle();
            }
        });
    }

    private final NfcAdapter.ReaderCallback getMReaderCallback() {
        return (NfcAdapter.ReaderCallback) this.mReaderCallback.getValue();
    }

    private final Bundle getExtra() {
        return (Bundle) this.extra.getValue();
    }

    @Override // com.ppy.nfclib.reader.NfcCardReader
    public void enableCardReader() {
        if (getExtra().getInt("presence", -1) > 0) {
            NfcAdapter mDefaultNfcAdapter = getMDefaultNfcAdapter();
            if (mDefaultNfcAdapter == null) {
                return;
            }
            mDefaultNfcAdapter.enableReaderMode(getActivity(), getMReaderCallback(), READER_FLAG, getExtra());
            return;
        }
        NfcAdapter mDefaultNfcAdapter2 = getMDefaultNfcAdapter();
        if (mDefaultNfcAdapter2 == null) {
            return;
        }
        mDefaultNfcAdapter2.enableReaderMode(getActivity(), getMReaderCallback(), READER_FLAG, null);
    }

    @Override // com.ppy.nfclib.reader.BaseCardReader, com.ppy.nfclib.reader.NfcCardReader
    public void disableCardReader() {
        super.disableCardReader();
        NfcAdapter mDefaultNfcAdapter = getMDefaultNfcAdapter();
        if (mDefaultNfcAdapter == null) {
            return;
        }
        mDefaultNfcAdapter.disableReaderMode(getActivity());
    }

    @Override // com.ppy.nfclib.reader.BaseCardReader, com.ppy.nfclib.reader.NfcCardReader
    public void enablePlatformSound(boolean enableSound) {
        if (enableSound) {
            return;
        }
        READER_FLAG |= 256;
    }

    @Override // com.ppy.nfclib.reader.BaseCardReader, com.ppy.nfclib.reader.NfcCardReader
    public void setReaderPresenceCheckDelay(int delay) {
        getExtra().putInt("presence", delay);
    }
}

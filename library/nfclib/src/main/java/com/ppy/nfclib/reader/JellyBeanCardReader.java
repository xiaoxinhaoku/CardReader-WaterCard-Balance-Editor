package com.ppy.nfclib.reader;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.nfc.NfcAdapter;
import android.nfc.tech.IsoDep;
import android.nfc.tech.NfcA;
import android.nfc.tech.NfcF;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ppy.nfclib.CardReaderInnerCallback;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JellyBeanCardReader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/ppy/nfclib/reader/JellyBeanCardReader;", "Lcom/ppy/nfclib/reader/BaseCardReader;", "activity", "Landroid/app/Activity;", "mCardReaderInnerCallback", "Lcom/ppy/nfclib/CardReaderInnerCallback;", "(Landroid/app/Activity;Lcom/ppy/nfclib/CardReaderInnerCallback;)V", "getActivity", "()Landroid/app/Activity;", "getMCardReaderInnerCallback", "()Lcom/ppy/nfclib/CardReaderInnerCallback;", "mPendingIntent", "Landroid/app/PendingIntent;", "getMPendingIntent", "()Landroid/app/PendingIntent;", "mPendingIntent$delegate", "Lkotlin/Lazy;", "disableCardReader", "", "enableCardReader", "nfclib_release"}, k = 1, mv = {1, 5, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class JellyBeanCardReader extends BaseCardReader {
    private final Activity activity;
    private final CardReaderInnerCallback mCardReaderInnerCallback;

    /* JADX INFO: renamed from: mPendingIntent$delegate, reason: from kotlin metadata */
    private final Lazy mPendingIntent;

    @Override // com.ppy.nfclib.reader.BaseCardReader, com.ppy.nfclib.reader.NfcCardReader
    public Activity getActivity() {
        return this.activity;
    }

    @Override // com.ppy.nfclib.reader.BaseCardReader, com.ppy.nfclib.reader.NfcCardReader
    public CardReaderInnerCallback getMCardReaderInnerCallback() {
        return this.mCardReaderInnerCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JellyBeanCardReader(Activity activity, CardReaderInnerCallback cardReaderInnerCallback) {
        super(activity, cardReaderInnerCallback);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.mCardReaderInnerCallback = cardReaderInnerCallback;
        this.mPendingIntent = LazyKt.lazy(new Function0<PendingIntent>() { // from class: com.ppy.nfclib.reader.JellyBeanCardReader$mPendingIntent$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final PendingIntent invoke() {
                return PendingIntent.getActivity(this.this$0.getActivity(), 0, new Intent(this.this$0.getActivity(), this.this$0.getActivity().getClass()).addFlags(536870912), 0);
            }
        });
    }

    private final PendingIntent getMPendingIntent() {
        Object value = this.mPendingIntent.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mPendingIntent>(...)");
        return (PendingIntent) value;
    }

    @Override // com.ppy.nfclib.reader.NfcCardReader
    public void enableCardReader() {
        String[][] strArr = {new String[]{NfcF.class.getName()}, new String[]{IsoDep.class.getName()}, new String[]{NfcA.class.getName()}};
        NfcAdapter mDefaultNfcAdapter = getMDefaultNfcAdapter();
        if (mDefaultNfcAdapter == null) {
            return;
        }
        mDefaultNfcAdapter.enableForegroundDispatch(getActivity(), getMPendingIntent(), null, strArr);
    }

    @Override // com.ppy.nfclib.reader.BaseCardReader, com.ppy.nfclib.reader.NfcCardReader
    public void disableCardReader() {
        super.disableCardReader();
        NfcAdapter mDefaultNfcAdapter = getMDefaultNfcAdapter();
        if (mDefaultNfcAdapter == null) {
            return;
        }
        mDefaultNfcAdapter.disableForegroundDispatch(getActivity());
    }
}

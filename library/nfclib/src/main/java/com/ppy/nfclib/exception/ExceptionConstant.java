package com.ppy.nfclib.exception;

import android.util.SparseArray;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;

/* JADX INFO: compiled from: ExceptionConstant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ppy/nfclib/exception/ExceptionConstant;", "", "()V", "CONNECT_TAG_FAIL", "", "NFC_NOT_ENABLE", "NFC_NOT_EXIT", "mNFCException", "Landroid/util/SparseArray;", "", "getMNFCException$nfclib_release", "()Landroid/util/SparseArray;", "nfclib_release"}, k = 1, mv = {1, 5, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class ExceptionConstant {
    public static final int CONNECT_TAG_FAIL = 2;
    public static final ExceptionConstant INSTANCE = new ExceptionConstant();
    public static final int NFC_NOT_ENABLE = 1;
    public static final int NFC_NOT_EXIT = 0;
    private static final SparseArray<String> mNFCException;

    private ExceptionConstant() {
    }

    static {
        SparseArray<String> sparseArray = new SparseArray<>();
        mNFCException = sparseArray;
        sparseArray.put(0, "this device does not have NFC support");
        sparseArray.put(1, "this device does not have NFC enable");
    }

    public final SparseArray<String> getMNFCException$nfclib_release() {
        return mNFCException;
    }
}

package m0.h.a.b.b.m;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.util.Log;

public abstract class d implements DialogInterface.OnClickListener {
    public void onClick(DialogInterface dialogInterface, int i) {
        try {
            n nVar = (n) this;
            Intent intent = nVar.f;
            if (intent != null) {
                nVar.g.startActivityForResult(intent, nVar.h);
            }
        } catch (ActivityNotFoundException e) {
            Log.e("DialogRedirect", "Failed to start resolution intent", e);
        } finally {
            dialogInterface.dismiss();
        }
    }
}

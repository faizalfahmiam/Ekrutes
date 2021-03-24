package o0.g.a.a.f;

import android.os.AsyncTask;
import com.github.dhaval2404.imagepicker.ImagePickerActivity;
import com.karumi.dexter.R;
import java.io.File;
import java.util.Objects;
import p0.z.c.i;

public final class c extends AsyncTask<File, Void, File> {
    public final /* synthetic */ d a;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public c(d dVar) {
        this.a = dVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object[]] */
    @Override // android.os.AsyncTask
    public File doInBackground(File[] fileArr) {
        int i;
        File[] fileArr2 = fileArr;
        File file = null;
        if (fileArr2 != null) {
            d dVar = this.a;
            int i2 = 0;
            File file2 = fileArr2[0];
            Objects.requireNonNull(dVar);
            File file3 = null;
            int i3 = 0;
            while (true) {
                if (file3 != null) {
                    file3.delete();
                }
                file3 = dVar.e(file2, i2);
                if (file3 == null) {
                    if (i2 > 0) {
                        file = dVar.e(file2, i3);
                    }
                    return file;
                }
                if (dVar.d > 0) {
                    long length = file3.length() - dVar.d;
                    i = (length > ((long) 1048576) ? 3 : length > ((long) 512000) ? 2 : 1) + i2;
                } else {
                    i = i2 + 1;
                }
                if (!dVar.g(file3)) {
                    return file3;
                }
                i3 = i2;
                i2 = i;
            }
        } else {
            i.f("params");
            throw null;
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // android.os.AsyncTask
    public void onPostExecute(File file) {
        File file2;
        File file3 = file;
        super.onPostExecute(file3);
        if (file3 != null) {
            ImagePickerActivity imagePickerActivity = this.a.a;
            if (!(imagePickerActivity.v == null || (file2 = imagePickerActivity.y) == null)) {
                file2.delete();
            }
            File file4 = imagePickerActivity.z;
            if (file4 != null) {
                file4.delete();
            }
            imagePickerActivity.z = null;
            imagePickerActivity.z(file3);
            return;
        }
        this.a.b(R.string.error_failed_to_compress_image);
    }
}

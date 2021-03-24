package m0.h.a.b.f.b;

import android.app.job.JobParameters;
import java.util.Objects;

public final /* synthetic */ class r8 implements Runnable {
    public final p8 f;
    public final w3 g;
    public final JobParameters h;

    public r8(p8 p8Var, w3 w3Var, JobParameters jobParameters) {
        this.f = p8Var;
        this.g = w3Var;
        this.h = jobParameters;
    }

    public final void run() {
        p8 p8Var = this.f;
        w3 w3Var = this.g;
        JobParameters jobParameters = this.h;
        Objects.requireNonNull(p8Var);
        w3Var.n.a("AppMeasurementJobService processed last upload request.");
        p8Var.a.b(jobParameters, false);
    }
}

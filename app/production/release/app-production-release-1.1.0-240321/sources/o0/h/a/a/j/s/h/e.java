package o0.h.a.a.j.s.h;

import android.app.job.JobParameters;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;

public final /* synthetic */ class e implements Runnable {
    public final JobInfoSchedulerService f;
    public final JobParameters g;

    public e(JobInfoSchedulerService jobInfoSchedulerService, JobParameters jobParameters) {
        this.f = jobInfoSchedulerService;
        this.g = jobParameters;
    }

    public void run() {
        JobInfoSchedulerService jobInfoSchedulerService = this.f;
        JobParameters jobParameters = this.g;
        int i = JobInfoSchedulerService.f;
        jobInfoSchedulerService.jobFinished(jobParameters, false);
    }
}

package com.example.examenandroid;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Looper;
import android.os.Handler;
import android.util.Log;
import android.widget.Toast;

public class JobNotificacion extends JobService {
    @Override
    public boolean onStartJob(final JobParameters params) {
        Thread backgroundThread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    // Simula una tarea en segundo plano de 5 segundos
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    Log.e("JobNotificacionStatus", "Hilo interrumpido, hubo error", e);
                }

                // Mostrar un Toast en el hilo principal después de completar la tarea
                Handler handler = new Handler(Looper.getMainLooper());
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(JobNotificacion.this, "Job ejecutado con éxito", Toast.LENGTH_SHORT).show();
                    }
                });

                // Indicar al sistema que el trabajo ha terminado
                jobFinished(params, false);
            }
        });

        //Inicie el hilo con el codigo correcto
        backgroundThread.start();
        return true;
    }

    @Override
    public boolean onStopJob(JobParameters params) {
        return false;
    }
}

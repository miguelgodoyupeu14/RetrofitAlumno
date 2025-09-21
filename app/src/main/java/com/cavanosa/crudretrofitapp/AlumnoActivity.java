package com.cavanosa.crudretrofitapp;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ListView;
import android.widget.Toast;

import com.cavanosa.crudretrofitapp.activities.CreateAlumnoActivity;
import com.cavanosa.crudretrofitapp.adapters.AlumnosAdapter;
import com.cavanosa.crudretrofitapp.interfaces.CRUDInterfaceAlumno;
import com.cavanosa.crudretrofitapp.model.Alumno;
import com.cavanosa.crudretrofitapp.utils.Constants;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class AlumnoActivity extends AppCompatActivity {

    List<Alumno> alumnos;
    CRUDInterfaceAlumno crudInterfaceAlumno;

    ListView listView;
    FloatingActionButton createButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alumno); // tu layout para alumnos
        listView = findViewById(R.id.listView);
        createButton = findViewById(R.id.createButton);
        createButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callCreate();
            }
        });
        getAll();
    }

    private void getAll() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(Constants.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        crudInterfaceAlumno = retrofit.create(CRUDInterfaceAlumno.class);
        Call<List<Alumno>> call = crudInterfaceAlumno.getAll();
        call.enqueue(new Callback<List<Alumno>>() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onResponse(Call<List<Alumno>> call, Response<List<Alumno>> response) {
                if (!response.isSuccessful()) {
                    Toast toast = Toast.makeText(getApplicationContext(), response.message(), Toast.LENGTH_LONG);
                    toast.show();
                    Log.e("Response err: ", response.message());
                    return;
                }
                alumnos = response.body();
                AlumnosAdapter alumnosAdapter = new AlumnosAdapter(alumnos, getApplicationContext());
                listView.setAdapter(alumnosAdapter);
                alumnos.forEach(a -> Log.i("Alumnos: ", a.toString()));
            }

            @Override
            public void onFailure(Call<List<Alumno>> call, Throwable t) {
                Toast toast = Toast.makeText(getApplicationContext(), t.getMessage(), Toast.LENGTH_LONG);
                toast.show();
                Log.e("Throw err: ", t.getMessage());
            }
        });
    }

    private void callCreate() {
        Intent intent = new Intent(getApplicationContext(), CreateAlumnoActivity.class);
        startActivity(intent);
    }
}


package com.cavanosa.crudretrofitapp.activities;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.cavanosa.crudretrofitapp.R;
import com.cavanosa.crudretrofitapp.fragments.DeleteFragment;
import com.cavanosa.crudretrofitapp.interfaces.CRUDInterfaceAlumno;
import com.cavanosa.crudretrofitapp.interfaces.DeleteInteface;
import com.cavanosa.crudretrofitapp.model.Alumno;
import com.cavanosa.crudretrofitapp.AlumnoActivity;
import com.cavanosa.crudretrofitapp.utils.Constants;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
public class DetailAlumnoActivity extends AppCompatActivity implements DeleteInteface {

    TextView idText;
    TextView nombresText;
    TextView apellidosText;
    TextView correoText;
    Button editButton;
    Button deleteButton;

    CRUDInterfaceAlumno alumnoInterface;

    Alumno alumno;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_alumno);

        idText = findViewById(R.id.idText);
        nombresText = findViewById(R.id.nombresText);
        apellidosText = findViewById(R.id.apellidosText);
        correoText = findViewById(R.id.correoText);

        editButton = findViewById(R.id.editButton);
        deleteButton = findViewById(R.id.deleteButton);

        int id = getIntent().getExtras().getInt("id");

        editButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callEdit();
            }
        });

        deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showDeleteDialog(alumno.getId());
            }
        });

        getOne(id);
    }

    private void getOne(int id) {
        alumnoInterface = getCrudInterface();
        Call<Alumno> call = alumnoInterface.getOne(id);
        call.enqueue(new Callback<Alumno>() {
            @Override
            public void onResponse(Call<Alumno> call, Response<Alumno> response) {
                if(!response.isSuccessful()) {
                    Toast.makeText(getApplicationContext(), response.message(), Toast.LENGTH_LONG).show();
                    Log.e("Response err: ", response.message());
                    return;
                }
                alumno = response.body();
                idText.setText(String.valueOf(alumno.getId()));
                nombresText.setText(alumno.getNombres());
                apellidosText.setText(alumno.getApellidos());
                correoText.setText(alumno.getCorreo());
            }

            @Override
            public void onFailure(Call<Alumno> call, Throwable t) {
                Toast.makeText(getApplicationContext(), t.getMessage(), Toast.LENGTH_LONG).show();
                Log.e("Throw err: ", t.getMessage());
            }
        });
    }

    private void callEdit() {
        // Aquí deberías abrir tu EditAlumnoActivity
        Intent intent = new Intent(getApplicationContext(), EditAlumnoActivity.class);
        intent.putExtra("alumno", alumno);
        startActivity(intent);
    }

    @Override
    public void showDeleteDialog(int id) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        DeleteFragment deleteFragment = new DeleteFragment("Delete alumno ", id, this);
        deleteFragment.show(fragmentManager, "Alert");
    }

    @Override
    public void delete(int id) {
        alumnoInterface = getCrudInterface();
        Call<Alumno> call = alumnoInterface.delete(id);
        call.enqueue(new Callback<Alumno>() {
            @Override
            public void onResponse(Call<Alumno> call, Response<Alumno> response) {
                if(!response.isSuccessful()) {
                    Toast.makeText(getApplicationContext(), response.message(), Toast.LENGTH_LONG).show();
                    Log.e("Response err: ", response.message());
                    return;
                }
                alumno = response.body();
                Toast.makeText(getApplicationContext(), alumno.getNombres() + " eliminado!!", Toast.LENGTH_LONG).show();
                callMain();
            }

            @Override
            public void onFailure(Call<Alumno> call, Throwable t) {
                Toast.makeText(getApplicationContext(), t.getMessage(), Toast.LENGTH_LONG).show();
                Log.e("Throw err: ", t.getMessage());
            }
        });
    }

    private CRUDInterfaceAlumno getCrudInterface() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(Constants.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        alumnoInterface = retrofit.create(CRUDInterfaceAlumno.class);
        return alumnoInterface;
    }

    private void callMain() {
        Intent intent = new Intent(getApplicationContext(), AlumnoActivity.class);
        startActivity(intent);
    }
}

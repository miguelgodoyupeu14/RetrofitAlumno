package com.cavanosa.crudretrofitapp.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.cavanosa.crudretrofitapp.AlumnoActivity;
import com.cavanosa.crudretrofitapp.MainActivity;
import com.cavanosa.crudretrofitapp.R;
import com.cavanosa.crudretrofitapp.dto.AlumnoDto;
import com.cavanosa.crudretrofitapp.interfaces.CRUDInterfaceAlumno;
import com.cavanosa.crudretrofitapp.model.Alumno;
import com.cavanosa.crudretrofitapp.utils.Constants;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class CreateAlumnoActivity extends AppCompatActivity {

    EditText nombresText;
    EditText apellidosText;
    EditText correoText;
    Button createButton;

    CRUDInterfaceAlumno alumnoInterface;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_alumno);

        nombresText = findViewById(R.id.nombresText);
        apellidosText = findViewById(R.id.apellidosText);
        correoText = findViewById(R.id.correoText);
        createButton = findViewById(R.id.createButton);

        // validar habilitar botón
        TextWatcher watcher = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                createButton.setEnabled(buttonEnabled());
            }
            @Override public void afterTextChanged(Editable s) {}
        };

        nombresText.addTextChangedListener(watcher);
        apellidosText.addTextChangedListener(watcher);
        correoText.addTextChangedListener(watcher);

        createButton.setEnabled(buttonEnabled());
        createButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlumnoDto dto = new AlumnoDto(
                    nombresText.getText().toString(),
                    apellidosText.getText().toString(),
                    correoText.getText().toString()
                );
                create(dto);
            }
        });
    }

    private void create(AlumnoDto dto) {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(Constants.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        alumnoInterface = retrofit.create(CRUDInterfaceAlumno.class);
        Call<Alumno> call = alumnoInterface.create(dto);

        call.enqueue(new Callback<Alumno>() {
            @Override
            public void onResponse(Call<Alumno> call, Response<Alumno> response) {
                if(!response.isSuccessful()) {
                    Toast toast = Toast.makeText(getApplicationContext(), response.message(), Toast.LENGTH_LONG);
                    toast.show();
                    Log.e("Response err: ", response.message());
                    return;
                }
                Alumno alumno = response.body();
                Toast toast = Toast.makeText(getApplicationContext(),
                        alumno.getNombres() + " creado!!",
                        Toast.LENGTH_LONG);
                toast.show();
                callMain();
            }

            @Override
            public void onFailure(Call<Alumno> call, Throwable t) {
                Toast toast = Toast.makeText(getApplicationContext(), t.getMessage(), Toast.LENGTH_LONG);
                toast.show();
                Log.e("Throw err: ", t.getMessage());
            }
        });
    }

    private void callMain() {
        Intent intent = new Intent(getApplicationContext(), AlumnoActivity.class);
        startActivity(intent);
    }

    private boolean buttonEnabled() {
        return nombresText.getText().toString().trim().length() > 0 &&
                apellidosText.getText().toString().trim().length() > 0 &&
                correoText.getText().toString().trim().length() > 0;
    }
}

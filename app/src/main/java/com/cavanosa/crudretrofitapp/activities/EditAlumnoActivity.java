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

import com.cavanosa.crudretrofitapp.R;
import com.cavanosa.crudretrofitapp.dto.AlumnoDto;
import com.cavanosa.crudretrofitapp.interfaces.CRUDInterfaceAlumno;
import com.cavanosa.crudretrofitapp.model.Alumno;
import com.cavanosa.crudretrofitapp.AlumnoActivity;
import com.cavanosa.crudretrofitapp.utils.Constants;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class EditAlumnoActivity extends AppCompatActivity {

    Alumno alumno;
    EditText nombresText;
    EditText apellidosText;
    EditText correoText;
    Button editButton;

    CRUDInterfaceAlumno alumnoInterface;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_alumno); // tu layout XML para editar alumno

        // Recibir el alumno desde DetailAlumnoActivity
        Intent detailIntent = getIntent();
        alumno = (Alumno) detailIntent.getSerializableExtra("alumno");

        // Referencias UI
        nombresText = findViewById(R.id.nombresText);
        apellidosText = findViewById(R.id.apellidosText);
        correoText = findViewById(R.id.correoText);
        editButton = findViewById(R.id.editButton);

        // Setear valores actuales
        nombresText.setText(alumno.getNombres());
        apellidosText.setText(alumno.getApellidos());
        correoText.setText(alumno.getCorreo());

        // TextWatchers para habilitar botón
        TextWatcher watcher = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                editButton.setEnabled(buttonEnabled());
            }
            @Override public void afterTextChanged(Editable s) {}
        };

        nombresText.addTextChangedListener(watcher);
        apellidosText.addTextChangedListener(watcher);
        correoText.addTextChangedListener(watcher);

        editButton.setEnabled(buttonEnabled());

        editButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlumnoDto dto = new AlumnoDto();
                dto.setNombres(nombresText.getText().toString());
                dto.setApellidos(apellidosText.getText().toString());
                dto.setCorreo(correoText.getText().toString());
                edit(dto);
            }
        });
    }

    private void edit(AlumnoDto dto) {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(Constants.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        alumnoInterface = retrofit.create(CRUDInterfaceAlumno.class);

        // id del alumno
        int id = alumno.getId(); // en tu modelo Alumno que sea int

        Call<Alumno> call = alumnoInterface.edit(id, dto);
        call.enqueue(new Callback<Alumno>() {
            @Override
            public void onResponse(Call<Alumno> call, Response<Alumno> response) {
                if (!response.isSuccessful()) {
                    Toast.makeText(getApplicationContext(), response.message(), Toast.LENGTH_LONG).show();
                    Log.e("Response err: ", response.message());
                    return;
                }
                Alumno alumnoEditado = response.body();
                Toast.makeText(getApplicationContext(), alumnoEditado.getNombres() + " editado!!", Toast.LENGTH_LONG).show();
                callMain();
            }

            @Override
            public void onFailure(Call<Alumno> call, Throwable t) {
                Toast.makeText(getApplicationContext(), t.getMessage(), Toast.LENGTH_LONG).show();
                Log.e("Throw err: ", t.getMessage());
            }
        });
    }

    private void callMain() {
        Intent intent = new Intent(getApplicationContext(), AlumnoActivity.class); // tu activity principal de alumnos
        startActivity(intent);
    }

    private boolean buttonEnabled() {
        return nombresText.getText().toString().trim().length() > 0 &&
                apellidosText.getText().toString().trim().length() > 0 &&
                correoText.getText().toString().trim().length() > 0;
    }
}


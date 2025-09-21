package com.cavanosa.crudretrofitapp.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;

import com.cavanosa.crudretrofitapp.R;
import com.cavanosa.crudretrofitapp.activities.DetailAlumnoActivity;
import com.cavanosa.crudretrofitapp.model.Alumno;

import java.util.List;

public class AlumnosAdapter extends BaseAdapter {

    private List<Alumno> alumnos;
    private Context context;

    public AlumnosAdapter(List<Alumno> alumnos, Context context) {
        this.alumnos = alumnos;
        this.context = context;
    }

    @Override
    public int getCount() {
        return alumnos.size();
    }

    @Override
    public Object getItem(int i) {
        return alumnos.get(i);
    }

    @Override
    public long getItemId(int i) {
        // Si en tu modelo Alumno el id es int, conviértelo a long
        return alumnos.get(i).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.alumno_list, parent, false);
        }

        TextView nombresText = convertView.findViewById(R.id.nombresText);
        TextView apellidosText = convertView.findViewById(R.id.apellidosText);
        Button viewButton = convertView.findViewById(R.id.viewButton);

        Alumno alumno = alumnos.get(position);

        nombresText.setText(alumno.getNombres());
        apellidosText.setText(alumno.getApellidos());

        viewButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                callDetail(alumno.getId());
            }
        });

        return convertView;
    }

    private void callDetail(int id) {
        Intent intent = new Intent(context, DetailAlumnoActivity.class);
        intent.putExtra("id", id);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(intent);
    }
}
